package app.lancement;

import java.nio.file.Path;

import app.donnees.FichierMp3;
import app.donnees.Metadonnees;
import app.donnees.Playlist;
import app.exception.MonException;
import app.export.ExporteurJSON;
import app.export.ExporteurM3U8;
import app.export.ExporteurPlaylist;
import app.export.ExporteurXSPF;
import app.traitement.ConstructeurPlaylist;
import app.traitement.LecteurMetadonnees;

/**
 * Classe ApplicationCLI
 * ---------------------
 * C'est le menu principal en mode texte (Console).
 * Elle lit les arguments (ex: -d, -f, --m3u8) et lance les bonnes actions.
 */
public class ApplicationCLI {

    public static void run(String[] args) {

        if (args.length == 0) {
            afficherErreur("Aucun argument fourni. Utilisez -h pour l’aide.");
            return;
        }

        switch (args[0]) {
            case "-h":
                afficherAide();
                break;
            case "-d":
                analyserDossier(args);
                break;
            case "-f":
                analyserFichier(args);
                break;
            default:
                afficherErreur("Option inconnue : " + args[0]);
                afficherAide();
        }
    }

    private static void afficherAide() {
        System.out.println("===============================================");
        System.out.println("         MP3 MANAGER - MODE CLI");
        System.out.println("===============================================\n");
        System.out.println("UTILISATION :");
        System.out.println("  -h                        Affiche cette aide");
        System.out.println("  -f <fichier.mp3>          Analyse un fichier MP3");
        System.out.println("  -d <dossier> [option] -o <file>   Analyse et exporte\n");
        System.out.println("FORMATS D'EXPORT :");
        System.out.println("  --m3u8     Export M3U8 (VLC)");
        System.out.println("  --xspf     Export XSPF");
        System.out.println("  --json     Export JSON");
    }

    private static void afficherErreur(String message) {
        System.err.println("[ERREUR] " + message);
    }

    private static void analyserDossier(String[] args) {

        if (args.length < 4) {
            afficherErreur("Syntaxe incorrecte. Il manque des options.");
            afficherAide();
            return;
        }

        String dossier = args[1];
        String fichierSortie = null;

        boolean m3u8 = false;
        boolean xspf = false;
        boolean json = false;

        for (int i = 2; i < args.length; i++) {
            switch (args[i]) {
                case "--m3u8": m3u8 = true; break;
                case "--xspf": xspf = true; break;
                case "--json": json = true; break;
                case "-o":
                    if (i + 1 < args.length) {
                        fichierSortie = args[i + 1];
                    }
                    break;
            }
        }

        int nbFormats = 0;
        if (m3u8) nbFormats++;
        if (xspf) nbFormats++;
        if (json) nbFormats++;
        if (nbFormats != 1) {
            afficherErreur("Vous devez choisir exactement UN format d’export.");
            return;
        }

        if (fichierSortie == null) {
            afficherErreur("Option -o <fichier> obligatoire.");
            return;
        }
        // 1. Création de la playlist (Correction du nom de la méthode)
        Playlist playlist = ConstructeurPlaylist.creerDepuisDossier(dossier);

        System.out.println("\n=== Playlist générée ===");
        System.out.println(playlist);

        // 2. Choix de l'exporteur
        ExporteurPlaylist exporter = null;
        if (m3u8) exporter = new ExporteurM3U8();
        if (xspf) exporter = new ExporteurXSPF();
        if (json) exporter = new ExporteurJSON();

        // 3. Export avec gestion de TON exception
        try {
            exporter.exporter(playlist, Path.of(fichierSortie));
            System.out.println("✅ Succès ! Export " + exporter.getFormatName() + " réussi : " + fichierSortie);
            
        } catch (MonException e) { // <--- Ici on attrape MonException
            afficherErreur(e.getMessage());
        }
    }

    // --------------------------------------------------
    // ANALYSE FICHIER MP3
    // --------------------------------------------------

    private static void analyserFichier(String[] args) {

        if (args.length < 2) {
            afficherErreur("Fichier non indiqué.");
            return;
        }

        String chemin = args[1];
        FichierMp3 mp3 = LecteurMetadonnees.lireFichier(chemin);

        if (mp3 == null) {
            afficherErreur("Impossible de lire le fichier.");
            return;
        }

        Metadonnees m = mp3.getMetadata();

        System.out.println("\n=== Métadonnées MP3 ===");
        System.out.println("Titre   : " + m.getTitre());
        System.out.println("Artiste : " + m.getArtiste());
        System.out.println("Album   : " + m.getAlbum());
        System.out.println("Année   : " + m.getAnnee());

        System.out.println("Durée (sec) : " + m.getDuree());
        System.out.println("Durée (mm:ss) : " + m.getDureeMinutesSecondes());

        byte[] cover = m.getCover();
        String estUneImage="oui";
        if(cover==null) {
        	estUneImage="non";
        }
        System.out.println("Cover   : " + estUneImage);
        System.out.println("Fichier : " + mp3.getCheminFichier());
    }
}