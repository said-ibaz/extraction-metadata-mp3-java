package app.traitement;

import java.util.ArrayList;
import java.util.Iterator;
import app.donnees.FichierMp3;
import app.donnees.Playlist;

/**
 * Classe ConstructeurPlaylist
 * ---------------------------
 * Agit comme un "Builder"
 * 1. La recherche des fichiers (via ExplorateurDossier)
 * 2. La lecture des tags (via LecteurMetadonnees)
 * 3. La création de l'objet Playlist final.
 *
 * @author Said, sedddik
 * @version 1.0
 */
public class ConstructeurPlaylist {

    /**
     * Crée une Playlist complète à partir d'un chemin sur le disque.
     * * @param cheminDossier Le dossier contenant les musiques.
     * @return Un objet Playlist contenant tous les FichierMp3 valides trouvés.
     */
    public static Playlist creerDepuisDossier(String cheminDossier) {
        
        // Création du conteneur
        Playlist playlist = new Playlist("Playlist de " + cheminDossier);

        // Appel de l'explorateur pour récupérer la liste des chemins (String)
        ArrayList<String> chemins = ExplorateurDossier.explorer(cheminDossier);

        // Parcours des chemins trouvés
        Iterator<String> it = chemins.iterator();
        while (it.hasNext()) {
            String chemin = it.next();

            // Appel du lecteur pour transformer le chemin en objet MP3 avec infos
            FichierMp3 mp3 = LecteurMetadonnees.lireFichier(chemin);

            // Si le fichier est valide, on l'ajoute
            if (mp3 != null) {
                playlist.add(mp3);
            }
        }

        return playlist;
    }
}