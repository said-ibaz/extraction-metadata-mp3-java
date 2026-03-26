package app.interfacegraphique;

import javax.swing.*;
import java.awt.*;
import java.io.File;

import app.donnees.Playlist;
import app.traitement.ConstructeurPlaylist;

/**
 * Classe FenetreAccueil
 * --------------------
 * Fenêtre d'accueil de l'application graphique.
 *
 * Cette fenêtre permet à l'utilisateur de :
 * <ul>
 *   <li>choisir un dossier contenant des fichiers MP3</li>
 *   <li>lancer l'analyse du dossier</li>
 *   <li>ouvrir la fenêtre principale de gestion de playlist</li>
 * </ul>
 *
 * Cette classe ne contient aucune logique métier :
 * elle délègue entièrement le traitement au
 * {@link ConstructeurPlaylist}, comme la CLI.
 *
 * Choix pédagogiques (niveau L2) :
 * <ul>
 *   <li>responsabilité unique</li>
 *   <li>réutilisation de la logique CLI</li>
 *   <li>héritage de FenetreBase</li>
 * </ul>
 */
public class FenetreAccueil extends FenetreBase {

    /**
     * Constructeur de la fenêtre d'accueil.
     */
    public FenetreAccueil() {
        super("MP3 Manager - Accueil", 400, 200);

        initUI();

        setVisible(true);
    }

    /**
     * Initialise les composants graphiques.
     */
    private void initUI() {

        JPanel panelCentre = new JPanel(new BorderLayout());
        panelCentre.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel label = new JLabel(
                "Sélectionnez un dossier contenant des fichiers MP3",
                SwingConstants.CENTER
        );

        JButton boutonChoisir = new JButton("Choisir un dossier MP3");

        boutonChoisir.addActionListener(e -> choisirDossier());

        panelCentre.add(label, BorderLayout.CENTER);
        panelCentre.add(boutonChoisir, BorderLayout.SOUTH);

        add(panelCentre, BorderLayout.CENTER);
    }

    /**
     * Ouvre un sélecteur de dossier et lance la création
     * de la playlist si un dossier est choisi.
     */
    private void choisirDossier() {

        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int resultat = chooser.showOpenDialog(this);

        if (resultat == JFileChooser.APPROVE_OPTION) {
            File dossier = chooser.getSelectedFile();

            // Appel EXACTEMENT identique à la CLI
            Playlist playlist = ConstructeurPlaylist.creerDepuisDossier(dossier.getAbsolutePath()
            );

            // Ouverture de la fenêtre playlist
            new FenetrePlaylist(playlist);

            // Fermeture de la fenêtre d'accueil
            dispose();
        }
    }
}
