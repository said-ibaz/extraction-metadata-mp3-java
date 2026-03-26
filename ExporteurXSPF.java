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
 * Classe ExporteurXSPF
 * --------------------
 * Exporte la playlist au format XML Shareable Playlist Format (XSPF).
 * Cette classe gère l'échappement des caractères spéciaux XML
 * (comme & remplacé par &amp;).
 *
 * @author Said,Seddik
 * @version 1.0
 */
public class ExporteurXSPF implements ExporteurPlaylist {

    /**
     * Crée un fichier .xspf valide.
     * * @param playlist   Données à exporter.
     * @param outputPath Chemin du fichier de sortie.
     * @throws MonException Si l'écriture échoue.
     */
    @Override
    public void exporter(Playlist playlist, Path outputPath) throws MonException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath.toString()))) {

            // En-têtes XML standards
            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<playlist version=\"1\" xmlns=\"http://xspf.org/ns/0/\">\n");
            writer.write("  <title>" + echapperCaracteres(playlist.getNom()) + "</title>\n");
            writer.write("  <trackList>\n");

            Iterator<FichierMp3> it = playlist.getFichiers().iterator();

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

                writer.write("    <track>\n");
                writer.write("      <title>" + echapperCaracteres(titre) + "</title>\n");
                writer.write("      <creator>" + echapperCaracteres(artiste) + "</creator>\n");
                writer.write("      <album>" + echapperCaracteres(album) + "</album>\n");
                if (duree > 0) {
                    writer.write("      <duration>" + (duree * 1000) + "</duration>\n");
                }
                writer.write("      <location>file:///" + chemin + "</location>\n");
                writer.write("    </track>\n");
            }

            writer.write("  </trackList>\n");
            writer.write("</playlist>\n");

        } catch (IOException e) {
            throw new MonException("Erreur export XSPF : " + e.getMessage());
        }
    }

    /**
     * Remplace les caractères interdits en XML par leurs entités.
     * @param le texte que on veut nettoyer.
     * @return Le texte replacer 
     */
    private String echapperCaracteres(String texte) {
        if (texte == null) return "";
        return texte.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
    }

    @Override
    public String getFormatName() { return "XSPF"; }
}