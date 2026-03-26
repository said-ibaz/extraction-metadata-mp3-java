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
 * Classe ExporteurJSON
 * Exporte une playlist au format JSON sans utiliser de framework externe.
 * Le fichier généré respecte la syntaxe JSON stricte
 * @author Said,Seddik
 * @version 1.0
 */
public class ExporteurJSON implements ExporteurPlaylist {

    /**
     * Génère un fichier .json contenant les informations de la playlist.
     * * La méthode gère manuellement l'ajout des virgules entre les éléments
     * du tableau "pistes" pour éviter une erreur de syntaxe sur le dernier élément.
     *
     * @param playlist   La playlist à sauvegarder.
     * @param chemain Le fichier de destination.
     * @throws MonException En cas de problème d'écriture (IOException).
     */
    @Override
    public void exporter(Playlist playlist, Path chemain) throws MonException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(chemain.toString()))) {

            writer.write("{\n");
            writer.write("  \"titre\": \"" + playlist.getNom() + "\",\n");
            writer.write("  \"pistes\": [\n");

            Iterator<FichierMp3> it = playlist.getFichiers().iterator();
            int index = 0;
            int total = playlist.size();

            while (it.hasNext()) {
                FichierMp3 mp3 = it.next();
                Metadonnees meta = mp3.getMetadata();

                String titre = "Inconnu";
                String artiste = "Inconnu";
                String album = "Inconnu";
                int duree = -1;

                if (meta != null) {
                    titre = meta.getTitre();
                    artiste = meta.getArtiste();
                    album = meta.getAlbum();
                    duree = meta.getDuree();
                }

                String chemin = mp3.getCheminFichier().replace("\\", "/");

                writer.write("    {\n");
                writer.write("      \"titre\": \"" + titre + "\",\n");
                writer.write("      \"artiste\": \"" + artiste + "\",\n");
                writer.write("      \"album\": \"" + album + "\",\n");
                writer.write("      \"duree\": " + duree + ",\n");
                writer.write("      \"chemin\": \"file:///" + chemin + "\"\n");
                writer.write("    }");

                if (index < total - 1) {
                    writer.write(",");
                }
                writer.write("\n");
                index++;
            }

            writer.write("  ]\n");
            writer.write("}\n");

        } catch (IOException e) {
            throw new MonException("Erreur export JSON : " + e.getMessage());
        }
    }

    @Override
    public String getFormatName() { return "JSON"; }
}