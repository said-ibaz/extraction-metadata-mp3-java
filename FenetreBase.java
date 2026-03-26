package app.interfacegraphique;

import javax.swing.JFrame;
import java.awt.BorderLayout;

/**
 * Classe FenetreBase
 * ------------------
 * Classe abstraite servant de base à toutes les fenêtres
 * de l'interface graphique de l'application.
 *
 * Cette classe factorise les comportements communs :
 * <ul>
 *   <li>Titre de la fenêtre</li>
 *   <li>Taille par défaut</li>
 *   <li>Centrage à l'écran</li>
 *   <li>Comportement de fermeture</li>
 *   <li>Layout principal</li>
 * </ul>
 *
 * Toutes les autres fenêtres graphiques (accueil, playlist, etc.)
 * doivent hériter de cette classe.
 *
 * Choix pédagogique :
 * <ul>
 *   <li>Utilisation de l'héritage (niveau L2)</li>
 *   <li>Meilleure lisibilité et maintenance du code</li>
 * </ul>
 */
public abstract class FenetreBase extends JFrame {

    /**
     * Constructeur de base pour toutes les fenêtres.
     *
     * @param titre  titre de la fenêtre
     * @param largeur largeur de la fenêtre
     * @param hauteur hauteur de la fenêtre
     */
    protected FenetreBase(String titre, int largeur, int hauteur) {

        super(titre);

        setSize(largeur, hauteur);
        setLocationRelativeTo(null); // centrage écran
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
    }

    /**
     * Rend la fenêtre visible.
     * Cette méthode est volontairement séparée
     * pour garder un code plus lisible.
     */
    protected void afficher() {
        setVisible(true);
    }
}
