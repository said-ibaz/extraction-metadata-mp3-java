package app.donnees;

/**
 * Classe FichierMp3
 * ----------------
 * Cette classe représente un fichier MP3 dans l'application.
 *
 * Un objet Mp3File contient :
 *  - le chemin d'accès au fichier MP3 sur le disque
 *  - les métadonnées associées (titre, artiste, album, durée, etc.)
 *
 * Cette classe est une classe métier simple (POJO),
 * utilisée par la playlist, la CLI et les services.
 */
public class FichierMp3 {


    /** Chemin complet du fichier MP3 sur le disque */
    private String cheminFichier;

    /** Métadonnées associées au fichier MP3 */
    private Metadonnees metadata;


    /**
     * Constructeur principal de la classe Mp3File.
     *
     * @param cheminFichier chemin vers le fichier MP3
     * @param metadata      métadonnées du fichier MP3
     */
    public FichierMp3(String cheminFichier, Metadonnees metadata) {
        this.cheminFichier = cheminFichier;
        this.metadata = metadata;
    }


    /**
     * Retourne le chemin du fichier MP3.
     *
     * @return chemin complet du fichier MP3
     */
    public String getCheminFichier() {
        return cheminFichier;
    }

    /**
     * Retourne les métadonnées associées au fichier MP3.
     *
     * @return objet Metadata (peut être null)
     */
    public Metadonnees getMetadata() {
        return metadata;
    }


    // ---------------------------
    //       SETTERS
    // ---------------------------

    /**
     * Modifie le chemin du fichier MP3.
     *
     * @param cheminFichier nouveau chemin du fichier
     */
    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    /**
     * Modifie les métadonnées associées au fichier MP3.
     *
     * @param metadata nouvelles métadonnées
     */
    public void setMetadata(Metadonnees metadata) {
        this.metadata = metadata;
    }


    // ---------------------------
    //     MÉTHODES UTILES
    // ---------------------------

    /**
     * Retourne une représentation texte du fichier MP3.
     * <p>
     * Exemple :
     * <pre>
     * Titre (C:/music/track.mp3)
     * </pre>
     *
     * Si les métadonnées sont absentes, seul le chemin est affiché.
     *
     * @return chaîne de caractères lisible représentant le fichier MP3
     */
    @Override
    public String toString() {

        // Sécurisation : si metadata est null, on affiche uniquement le chemin
        if (metadata == null) {
            return cheminFichier;
        }

        return metadata.getTitre() + " (" + cheminFichier + ")";
    }
}
