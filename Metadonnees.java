package app.donnees;

/**
 * Classe Metadonnees
 * ----------------
 * Cette classe représente les métadonnées d'un fichier audio MP3.
 *
 * Elle contient :
 *  - le titre
 *  - l'artiste
 *  - l'album
 *  - l'année d'édition
 *  - la durée (stockée en secondes)
 *  - la jaquette (cover)
 *
 * La durée est stockée en secondes, mais des méthodes utilitaires
 * permettent de l'afficher au format h:m:s ou m:s.
 */
public class Metadonnees {

    // ---------------------------
    //       ATTRIBUTS
    // ---------------------------

    private String titre;
    private String artiste;
    private String album;
    private String annee;
    private int duree;       
    private byte[] cover;  


    // ---------------------------
    //     CONSTRUCTEURS
    // ---------------------------

    public Metadonnees(String titre, String artiste, String album,
                    int annee, int duree) {
        this(titre, artiste, album, annee, duree, null);
    }

    public Metadonnees(String titre, String artiste, String album,
                    String annee, int duree, byte[] cover) {
        this.titre   = titre;
        this.artiste = artiste;
        this.album   = album;
        this.annee   = annee;
        this.duree   = duree;
        this.cover   = cover;
    }


    // ---------------------------
    //     GETTERS / SETTERS
    // ---------------------------

    public String getTitre() {
        return titre;
    }

    public String getArtiste() {
        return artiste;
    }

    public String getAlbum() {
        return album;
    }

    public String getAnnee() {
        return annee;
    }

    /**
     * @return la durée brute en secondes
     */
    public int getDuree() {
        return duree;
    }

    public byte[] getCover() {
        return cover;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }


    // ---------------------------
    //     MÉTHODES UTILITAIRES
    // ---------------------------

    /**
     * @return la durée au format mm:ss (ex : 03:45)
     */
    public String getDureeMinutesSecondes() {
        int minutes = duree / 60;
        int secondes = duree % 60;

        return String.format("%02d:%02d", minutes, secondes);
    }

    /**
     * @return la durée au format hh:mm:ss (ex : 01:12:30)
     */
    public String getDureeHeuresMinutesSecondes() {
        int heures = duree / 3600;
        int minutes = (duree % 3600) / 60;
        int secondes = duree % 60;

        return String.format("%02d:%02d:%02d", heures, minutes, secondes);
    }


    // ---------------------------
    //     AFFICHAGE
    // ---------------------------

    /**
     * Affichage lisible des métadonnées.
     * La durée est affichée au format hh:mm:ss.
     */
    @Override
    public String toString() {
    	String estUneImage="oui";
    	if(this.cover==null) {
    		estUneImage="non";
    	}
        return "Titre : " + titre +
               ", Artiste : " + artiste +
               ", Album : " + album +
               ", Année : " + annee +
               ", Durée : " + getDureeHeuresMinutesSecondes() +
               "cover :  "+estUneImage;
    }
}
