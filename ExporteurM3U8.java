package app.export;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Iterator;

import app.exception.MonException;
import app.donnees.Metadonnees;
import app.donnees.FichierMp3;
import app.donnees.Playlist;

/**
 * Classe ExporteurM3U8
 * --------------------
 * Responsable de l'exportation d'une playlist au format M3U8.
 * Ce format est un standard simple (texte) supporté par la majorité
 * des lecteurs (VLC, Windows Media Player, etc.).
 * @author Said, TonBinome
 * @version 1.0
 */
public class ExporteurM3U8 implements ExporteurPlaylist {

    /**
     * Exporte la playlist donnée vers un fichier .m3u8.
     * * Cette méthode parcourt tous les fichiers de la playlist et écrit :
     * 1. L'en-tête #EXTM3U
     * 2. Pour chaque titre : les métadonnées (#EXTINF) puis le chemin du fichier.
     * * @param playlist   L'objet Playlist contenant les fichiers à exporter.
     * @param outputPath Le chemin complet où le fichier doit être créé (objet Path).
     * @throws MonException Si une erreur d'écriture survient (disque plein, droits d'accès...).
     */
    @Override
    public void exporter(Playlist playlist, Path outputPath) throws MonException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath.toString()))) {
            
            // En-tête obligatoire
            writer.write("#EXTM3U\n");
            
            Iterator<FichierMp3> it = playlist.getFichiers().iterator();

            while (it.hasNext()) {
                FichierMp3 mp3 = it.next();
                Metadonnees meta = mp3.getMetadata();
                
                String titre = "Inconnu";
                String artiste ="Inconnu";
                int duree =-1;
                
                if(meta!=null) {
                	titre = meta.getTitre();
                    artiste = meta.getArtiste();
                    duree = meta.getDuree();
                }
                

                // Format : #EXTINF:durée,Artiste - Titre
                writer.write("#EXTINF:" + duree + "," + artiste + " - " + titre + "\n");
                
                // Remplacement des slashs pour compatibilité Windows/Linux
                String chemin = mp3.getCheminFichier().replace("\\", "/");
                writer.write(chemin + "\n");
            }

        } catch (IOException e) {
            throw new MonException("Erreur export M3U8 : " + e.getMessage());
        }
    }

    /**
     * Retourne le nom du format géré.
     * @return La chaîne "M3U8".
     */
    @Override
    public String getFormatName() { return "M3U8"; }
}