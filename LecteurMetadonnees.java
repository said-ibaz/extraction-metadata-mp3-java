package app.traitement;

import com.mpatric.mp3agic.ID3v2;
import com.mpatric.mp3agic.ID3v1;

import app.donnees.Metadonnees;
import app.donnees.FichierMp3;

/**
 * Classe LecteurMetadonnees
 * -------------------------
 * Cette classe est responsable de l'extraction des informations (tags)
 * contenues dans les fichiers MP3.
 * <p>
 * Elle utilise la librairie externe <b>mp3agic</b> pour décoder le format binaire.
 * Elle gère la compatibilité entre :
 * <ul>
 * <li><b>ID3v2</b> : Tags modernes (Supportent les images et les textes longs).</li>
 * <li><b>ID3v1</b> : Anciens tags (Textes courts, pas d'image).</li>
 * </ul>
 * </p>
 *
 * @author Said, TonBinome
 * @version 1.0
 */
public class LecteurMetadonnees {

    /**
     * Lit un fichier MP3 sur le disque et construit un objet contenant ses infos.
     * <p>
     * La méthode applique la stratégie suivante :
     * 1. Elle récupère la durée technique du fichier.
     * 2. Elle cherche d'abord les tags <b>ID3v2</b> (prioritaires).
     * 3. Si absents, elle cherche les tags <b>ID3v1</b> (roue de secours).
     * 4. Si une info manque, elle met "Inconnu" par défaut.
     * </p>
     *
     * @param cheminFichier Le chemin absolu du fichier MP3 à analyser.
     * @return Un objet {@link FichierMp3} complet, ou {@code null} si le fichier est illisible.
     */
    public static FichierMp3 lireFichier(String cheminFichier) {

        try {
            // 1. Lecture du fichier via la librairie (Nom complet utilisé pour la clarté)
            com.mpatric.mp3agic.Mp3File mp3Lib =
                    new com.mpatric.mp3agic.Mp3File(cheminFichier);

            // 2. Initialisation des valeurs par défaut
            String titre   = "Inconnu";
            String artiste = "Inconnu";
            String album   = "Inconnu";
            String annee   = "Inconnue";
            byte[] cover   = null;

            int duree = (int) mp3Lib.getLengthInSeconds();

            // 3. Stratégie 1 : Recherche des Tags ID3v2 (Modernes)
            if (mp3Lib.hasId3v2Tag()) {

                ID3v2 tag = mp3Lib.getId3v2Tag();

                // On utilise .isBlank() pour éviter les titres vides ou avec juste des espaces
                if (tag.getTitle() != null && !tag.getTitle().isBlank()) {
                    titre = tag.getTitle();
                }
                if (tag.getArtist() != null && !tag.getArtist().isBlank()) {
                    artiste = tag.getArtist();
                }
                if (tag.getAlbum() != null && !tag.getAlbum().isBlank()) {
                    album = tag.getAlbum();
                }
                if (tag.getYear() != null && !tag.getYear().isBlank()) {
                    annee = tag.getYear();
                }
                
                // L'image n'est disponible que dans la version v2
                cover = tag.getAlbumImage();
            }
            // 4. Stratégie 2 : Recherche des Tags ID3v1 (Anciens)
            else if (mp3Lib.hasId3v1Tag()) {
                
                ID3v1 tag = mp3Lib.getId3v1Tag();

                if (tag.getTitle() != null && !tag.getTitle().isBlank()) {
                    titre = tag.getTitle();
                }
                if (tag.getArtist() != null && !tag.getArtist().isBlank()) {
                    artiste = tag.getArtist();
                }
                if (tag.getAlbum() != null && !tag.getAlbum().isBlank()) {
                    album = tag.getAlbum();
                }
                if (tag.getYear() != null && !tag.getYear().isBlank()) {
                    annee = tag.getYear();
                }
                // Note : Le format ID3v1 ne supporte pas les images (cover reste null)
            }

            // 5. Assemblage final
            Metadonnees metadata = new Metadonnees(titre,artiste,album,annee,duree,cover);

            return new FichierMp3(cheminFichier, metadata);

        } catch (Exception e) {
            // En cas d'erreur (fichier corrompu), on log l'erreur et on renvoie null
            System.err.println("Erreur lecture MP3 : " + cheminFichier);
            return null;
        }
    }
}