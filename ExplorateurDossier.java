package app.traitement;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Classe FolderExplorer
 * ----------------------
 * Cette classe permet d'explorer un dossier et tous ses sous-dossiers
 * afin de retrouver les fichiers MP3.
 *
 * Un fichier est retenu seulement si :
 *  - son extension est .mp3
 *  - son type MIME est audio/mpeg
 */
public class ExplorateurDossier {

    /**
     * Explore un dossier (et ses sous-dossiers) et renvoie
     * la liste des chemins absolus des fichiers MP3 valides.
     *
     * @param cheminDossier chemin du dossier à explorer
     * @return liste des chemins des fichiers MP3
     */
    public static ArrayList<String> explorer(String cheminDossier) {

        ArrayList<String> mp3Files = new ArrayList<String>();
        File dossier = new File(cheminDossier);

        if (!dossier.exists() || !dossier.isDirectory()) {
            System.out.println("Erreur : dossier inexistant ou invalide.");
            return mp3Files;
        }

        explorerRecursif(dossier, mp3Files);
        return mp3Files;
    }

    /**
     * Méthode récursive d'exploration.
     *
     * @param fichier  fichier ou dossier courant
     * @param resultat liste des chemins MP3 valides
     */
    private static void explorerRecursif(File fichier, ArrayList<String> resultat) {

        // CAS 1 : dossier
        if (fichier.isDirectory()) {

            File[] sousFichiers = fichier.listFiles();

            if (sousFichiers != null) {

                ArrayList<File> liste = new ArrayList<File>();
                for (int i = 0; i < sousFichiers.length; i++) {
                    liste.add(sousFichiers[i]);
                }

                Iterator<File> it = liste.iterator();
                while (it.hasNext()) {
                    explorerRecursif(it.next(), resultat);
                }
            }
        }

        // CAS 2 : fichier simple
        else {
            String nom = fichier.getName().toLowerCase();

            // 1) Vérification de l'extension
            if (nom.endsWith(".mp3")) {

                try {
                    // 2) Vérification du type MIME
                    Path path = fichier.toPath();
                    String mimeType = Files.probeContentType(path);

                    if (mimeType != null && mimeType.equals("audio/mpeg")) {
                        resultat.add(fichier.getAbsolutePath());
                    }

                } catch (Exception e) {
                    // En cas d'erreur, on ignore le fichier
                    System.out.println(
                        "Impossible de déterminer le type MIME : "
                        + fichier.getAbsolutePath()
                    );
                }
            }
        }
    }
}
