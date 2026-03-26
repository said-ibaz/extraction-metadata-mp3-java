package app.interfacegraphique;

/**
 * Classe GUIApp
 * -------------
 * Point d'entrée du mode graphique de l'application.
 *
 * Cette classe a un rôle volontairement minimal :
 * <ul>
 *   <li>initialiser l'interface graphique</li>
 *   <li>ouvrir la fenêtre d'accueil</li>
 * </ul>
 *
 * Toute la logique métier est déléguée aux classes
 * de traitement déjà utilisées par la CLI.
 *
 * Choix pédagogiques :
 * <ul>
 *   <li>séparation claire CLI / GUI</li>
 *   <li>point d'entrée unique pour la GUI</li>
 * </ul>
 */
public class GUIApp {

    /**
     * Lance l'interface graphique de l'application.
     */
    public static void lancerGUI() {
        new FenetreAccueil();
    }
}
