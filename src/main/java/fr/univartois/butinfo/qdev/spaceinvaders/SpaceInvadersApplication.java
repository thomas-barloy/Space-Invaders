/*
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.spaceinvaders;

import java.io.IOException;
import java.util.List;

import fr.univartois.butinfo.qdev.spaceinvaders.controller.SpaceInvadersController;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.factory.Level1Factory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.factory.Level2Factory;
import fr.univartois.butinfo.qdev.spaceinvaders.model.factory.Level3Factory;
import fr.univartois.butinfo.qdev.spaceinvaders.view.SpriteStore;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * La classe SpaceInvadersApplication permet de lancer l'implémentation
 * en JavaFX du jeu Space-Invaders.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class SpaceInvadersApplication extends Application {

    /**
     * La largeur (en pixels) de la fenêtre affichant le jeu.
     */
    private static final int GAME_WIDTH = 1080;

    /**
     * La hauteur (en pixels) de la fenêtre affichant le jeu.
     */
    private static final int GAME_HEIGHT = 720;

    /**
     * L'unique instance de {@link SpriteStore} fournissant les sprites du jeu.
     */
    private static final SpriteStore SPRITE_STORE = SpriteStore.getInstance();

    /**
     * Les fabriques des différents niveaux, de plus en plus difficiles.
     */
    private static final List<IGameElementFactory> LEVELS = List.of(
            new Level1Factory(), new Level2Factory(), new Level3Factory());

    /*
     * (non-Javadoc)
     *
     * @see javafx.application.Application#start(javafx.stage.Stage)
     */
    @Override
    public void start(Stage stage) throws IOException {
        // On commence par charger la vue et son contrôleur.
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/space-invaders.fxml"));
        Parent viewContent = fxmlLoader.load();
        SpaceInvadersController controller = fxmlLoader.getController();
        controller.setStage(stage);

        // On crée ensuite le jeu, et on le lie au contrôleur.
        // Le jeu se charge de configurer lui-même les fabriques de niveau.
        var game = SpaceInvadersGame.getInstance(GAME_WIDTH, GAME_HEIGHT, SPRITE_STORE, LEVELS);
        controller.setGame(game);
        game.setController(controller);
        game.prepare();

        // On peut maintenant afficher la scène et la fenêtre.
        var scene = new Scene(viewContent, GAME_WIDTH, GAME_HEIGHT);
        stage.setScene(scene);
        stage.setTitle("Space Invaders");
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Exécute l'application JavaFX du jeu Space-Invaders.
     *
     * @see #launch(String...)
     */
    static void main() {
        launch();
    }

}