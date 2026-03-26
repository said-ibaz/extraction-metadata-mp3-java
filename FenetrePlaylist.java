package app.interfacegraphique;

import javax.swing.*;
import java.awt.*;
import java.io.File;

import app.donnees.FichierMp3;
import app.donnees.Metadonnees;
import app.donnees.Playlist;
import app.export.ExporteurJSON;
import app.export.ExporteurM3U8;
import app.export.ExporteurXSPF;
import app.export.ExporteurPlaylist;

/**
 * Classe FenetrePlaylist
 * ---------------------
 * Fenêtre principale de gestion d'une playlist MP3.
 *
 * Cette fenêtre permet :
 * <ul>
 *   <li>d'afficher la liste des fichiers MP3</li>
 *   <li>d'afficher les métadonnées du fichier sélectionné</li>
 *   <li>d'exporter la playlist dans différents formats</li>
 * </ul>
 *
 * Elle réutilise exactement les mêmes classes métier
 * que le mode CLI (ConstructeurPlaylist, Exporteurs).
 *
 * Choix pédagogiques (niveau L2) :
 * <ul>
 *   <li>séparation claire des responsabilités</li>
 *   <li>utilisation de JList</li>
 *   <li>polymorphisme pour l'export</li>
 * </ul>
 */
public class FenetrePlaylist extends FenetreBase {

    private Playlist playlist;

    private JList<FichierMp3> listeMp3;
    private DefaultListModel<FichierMp3> modeleListe;

    private JLabel lblTitre;
    private JLabel lblArtiste;
    private JLabel lblAlbum;
    private JLabel lblAnnee;
    private JLabel lblDuree;

    /**
     * Constructeur de la fenêtre playlist.
     *
     * @param playlist playlist à afficher
     */
    public FenetrePlaylist(Playlist playlist) {
        super("MP3 Manager - Playlist", 900, 500);

        this.playlist = playlist;

        initUI();

        setVisible(true);
    }

    /**
     * Initialise l'interface graphique.
     */
    private void initUI() {

        // =====================
        // LISTE MP3 (GAUCHE)
        // =====================
        modeleListe = new DefaultListModel<>();
        for (FichierMp3 mp3 : playlist.getFichiers()) {
            modeleListe.addElement(mp3);
        }

        listeMp3 = new JList<>(modeleListe);
        listeMp3.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listeMp3.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                afficherMetadonnees(listeMp3.getSelectedValue());
            }
        });

        JScrollPane scrollListe = new JScrollPane(listeMp3);
        scrollListe.setBorder(
                BorderFactory.createTitledBorder("Fichiers MP3")
        );

        // =====================
        // MÉTADONNÉES (DROITE)
        // =====================
        JPanel panelMeta = new JPanel(new GridLayout(5, 2, 5, 5));
        panelMeta.setBorder(
                BorderFactory.createTitledBorder("Métadonnées")
        );

        lblTitre = new JLabel("-");
        lblArtiste = new JLabel("-");
        lblAlbum = new JLabel("-");
        lblAnnee = new JLabel("-");
        lblDuree = new JLabel("-");

        panelMeta.add(new JLabel("Titre :"));
        panelMeta.add(lblTitre);

        panelMeta.add(new JLabel("Artiste :"));
        panelMeta.add(lblArtiste);

        panelMeta.add(new JLabel("Album :"));
        panelMeta.add(lblAlbum);

        panelMeta.add(new JLabel("Année :"));
        panelMeta.add(lblAnnee);

        panelMeta.add(new JLabel("Durée :"));
        panelMeta.add(lblDuree);

        // =====================
        // SPLIT CENTRAL
        // =====================
        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                scrollListe,
                panelMeta
        );
        split.setDividerLocation(350);

        add(split, BorderLayout.CENTER);

        // =====================
        // BOUTONS EXPORT (BAS)
        // =====================
        JPanel panelBoutons = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 10)
        );

        JButton btnM3U8 = new JButton("Exporter M3U8");
        JButton btnXSPF = new JButton("Exporter XSPF");
        JButton btnJSON = new JButton("Exporter JSON");

        btnM3U8.addActionListener(e ->
                exporter(new ExporteurM3U8(), "m3u8")
        );
        btnXSPF.addActionListener(e ->
                exporter(new ExporteurXSPF(), "xspf")
        );
        btnJSON.addActionListener(e ->
                exporter(new ExporteurJSON(), "json")
        );

        panelBoutons.add(btnM3U8);
        panelBoutons.add(btnXSPF);
        panelBoutons.add(btnJSON);

        add(panelBoutons, BorderLayout.SOUTH);
    }

    /**
     * Affiche les métadonnées du fichier sélectionné.
     *
     * @param mp3 fichier MP3 sélectionné
     */
    private void afficherMetadonnees(FichierMp3 mp3) {

        if (mp3 == null || mp3.getMetadata() == null) {
            lblTitre.setText("-");
            lblArtiste.setText("-");
            lblAlbum.setText("-");
            lblAnnee.setText("-");
            lblDuree.setText("-");
            return;
        }

        Metadonnees m = mp3.getMetadata();

        lblTitre.setText(m.getTitre());
        lblArtiste.setText(m.getArtiste());
        lblAlbum.setText(m.getAlbum());
        lblAnnee.setText(m.getAnnee());
        lblDuree.setText(m.getDureeMinutesSecondes());
    }

    /**
     * Exporte la playlist à l'aide de l'exporteur fourni.
     *
     * @param exporteur exporteur à utiliser
     * @param extension extension du fichier
     */
    private void exporter(ExporteurPlaylist exporteur, String extension) {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Exporter la playlist");

        int result = chooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) return;

        File fichier = chooser.getSelectedFile();

        try {
            exporteur.exporter(playlist, fichier.toPath());

            JOptionPane.showMessageDialog(
                    this,
                    "Export " + exporteur.getFormatName() + " réussi",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'export : " + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
