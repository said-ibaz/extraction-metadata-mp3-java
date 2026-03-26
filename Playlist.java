package app.donnees;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Classe Playlist
 * ----------------
 * Représente une playlist contenant plusieurs fichiers MP3.
 *
 * Une playlist est définie par :
 *  - un nom
 *  - une liste de Mp3File
 *
 * Cette classe permet :
 *  - d'ajouter / retirer un fichier
 *  - d'accéder à un fichier par son index
 *  - de connaître la taille
 *  - d'obtenir une copie de la liste (sécurité)
 *  - d'afficher la playlist sous forme texte
 *
 * Choix de niveau L2 :
 *  - utilisation de ArrayList
 *  - parcours avec Iterator
 *  - gestion simple des erreurs (exceptions)
 */
public class Playlist {

    // ---------------------------
    //        ATTRIBUTS
    // ---------------------------

    /** Nom de la playlist */
    private String nom;

    /** Liste des fichiers MP3 contenus dans la playlist */
    private ArrayList<FichierMp3> fichiers;


    // ---------------------------
    //      CONSTRUCTEUR
    // ---------------------------

    /**
     * Crée une playlist vide avec un nom.
     *
     * @param nom nom de la playlist
     */
    public Playlist(String nom) {
        this.nom = nom;
        this.fichiers = new ArrayList<FichierMp3>();
    }


    // ---------------------------
    //       MÉTHODES CRUD
    // ---------------------------

    /**
     * Ajoute un fichier MP3 à la playlist.
     *
     * @param file fichier MP3 à ajouter
     * @throws IllegalArgumentException si file est null
     */
    public void add(FichierMp3 file) {
        if (file == null) {
            throw new IllegalArgumentException("Impossible d'ajouter un Mp3File null dans la playlist.");
        }
        fichiers.add(file);
    }

    /**
     * Retire un fichier MP3 de la playlist (si présent).
     *
     * @param file fichier MP3 à retirer
     * @return true si le fichier a été retiré, false sinon
     */
    public boolean remove(FichierMp3 file) {
        return fichiers.remove(file);
    }

    /**
     * Retourne le fichier à l'index donné.
     *
     * @param index position dans la playlist (0...size-1)
     * @return le fichier MP3
     * @throws IndexOutOfBoundsException si l'index est invalide
     */
    public FichierMp3 get(int index) {
        if (index < 0 || index >= fichiers.size()) {
            throw new IndexOutOfBoundsException(
                    "Index invalide : " + index + ". Taille playlist = " + fichiers.size()
            );
        }
        return fichiers.get(index);
    }

    /**
     * Retourne le nombre total de fichiers MP3 dans la playlist.
     *
     * @return nombre de fichiers
     */
    public int size() {
        return fichiers.size();
    }


    // ---------------------------
    //   SÉCURITÉ : COPIE LISTE
    // ---------------------------

    /**
     * Retourne une COPIE de la liste interne.
     * Cela évite qu'un autre code modifie directement la liste de la playlist.
     *
     * @return une nouvelle ArrayList contenant les mêmes éléments
     */
    public ArrayList<FichierMp3> getFichiers() {
        ArrayList<FichierMp3> copie = new ArrayList<FichierMp3>();
        for (int i = 0; i < fichiers.size(); i++) {
            copie.add(fichiers.get(i));
        }

        return copie;
    }


    // ---------------------------
    //       GETTER / SETTER NOM
    // ---------------------------

    /**
     * @return le nom de la playlist
     */
    public String getNom() {
        return nom;
    }

    /**
     * Modifie le nom de la playlist.
     *
     * @param nom nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Représentation textuelle de la playlist.
     * Utilise un StringBuilder pour être efficace.
     *
     * @return texte lisible de la playlist
     */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Playlist : ").append(nom).append("\n");

        // Parcours avec Iterator (notion L2)
        Iterator<FichierMp3> it = fichiers.iterator();

        while (it.hasNext()) {
            FichierMp3 mp3 = it.next();

            // Sécurité : en théorie on ne met plus de null, mais on protège quand même
            if (mp3 == null) {
                sb.append(" - (élément null)\n");
                continue;
            }

            if (mp3.getMetadata() != null) {
                sb.append(" - ")
                  .append(mp3.getMetadata().getTitre())
                  .append(" (")
                  .append(mp3.getCheminFichier())
                  .append(")\n");
            } else {
                sb.append(" - ")
                  .append(mp3.getCheminFichier())
                  .append("\n");
            }
        }

        return sb.toString();
    }
}
