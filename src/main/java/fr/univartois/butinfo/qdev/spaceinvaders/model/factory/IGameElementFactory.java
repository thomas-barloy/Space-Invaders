package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * L'interface IGameElementFactory définit la fabrique (patron <em>Factory</em>)
 * chargée de créer tous les éléments du jeu.
 * <p>
 * Les clients (en particulier {@link SpaceInvadersGame}) n'instancient jamais
 * directement les classes concrètes du modèle : ils passent par cette interface,
 * ce qui centralise la configuration des éléments (sprites, stratégies, états,
 * décorateurs) en un seul endroit.
 * <p>
 * Avant toute création, la fabrique doit avoir reçu le jeu et le fournisseur de
 * {@link Sprite} grâce à {@link #setGame(SpaceInvadersGame)} et
 * {@link #setSpriteStore(ISpriteStore)}.
 *
 * @author Maxence Beauvais
 *
 * @version 0.1.0
 */
public interface IGameElementFactory {

    /**
     * Modifie l'instance de {@link ISpriteStore} fournissant les {@link Sprite}
     * pour les éléments à créer.
     *
     * @param spriteStore L'instance de {@link ISpriteStore} fournissant les
     *        {@link Sprite} pour les éléments à créer.
     */
    void setSpriteStore(ISpriteStore spriteStore);

    /**
     * Modifie le jeu dans lequel les éléments sont créés.
     *
     * @param game Le jeu dans lequel les éléments sont créés.
     */
    void setGame(SpaceInvadersGame game);

    /**
     * Crée un alien, avec ses points de vie, ses stratégies de déplacement et de
     * tir.
     *
     * @param x La position initiale de l'alien en x.
     * @param y La position initiale de l'alien en y.
     *
     * @return L'alien qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createAlien(int x, int y);

    /**
     * Crée le vaisseau du joueur.
     *
     * @param x La position initiale du vaisseau en x.
     * @param y La position initiale du vaisseau en y.
     *
     * @return Le vaisseau qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createShip(int x, int y);

    /**
     * Crée un tir du joueur (qui se déplace vers le haut).
     *
     * @param x La position initiale du tir en x.
     * @param y La position initiale du tir en y.
     *
     * @return Le tir qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createShot(int x, int y);

    /**
     * Crée un tir d'alien (qui se déplace vers le bas).
     *
     * @param x La position initiale du tir en x.
     * @param y La position initiale du tir en y.
     *
     * @return Le tir d'alien qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createAlienShot(int x, int y);

    /**
     * Crée un bonus, dont le type est choisi aléatoirement.
     *
     * @param x La position initiale du bonus en x.
     * @param y La position initiale du bonus en y.
     *
     * @return Le bonus qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createBonus(int x, int y);

    /**
     * Crée un mur de protection, dans son état initial (intact).
     *
     * @param x La position initiale du mur en x.
     * @param y La position initiale du mur en y.
     *
     * @return Le mur qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createWall(int x, int y);

    /**
     * Crée un alien destiné à faire partie d'une escadrille.
     * Son déplacement ne modifie jamais sa vitesse : c'est l'escadrille qui s'en
     * charge.
     *
     * @param x La position initiale de l'alien en x.
     * @param y La position initiale de l'alien en y.
     *
     * @return L'alien qui a été créé.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites n'a pas
     *         été renseigné.
     */
    IAnimated createSquadronAlien(int x, int y);

    /**
     * Donne le nombre de rangées d'aliens de l'escadrille du niveau géré par cette
     * fabrique.
     *
     * @return Le nombre de rangées d'aliens.
     */
    int getSquadronRows();

    /**
     * Donne le nombre de colonnes d'aliens de l'escadrille du niveau géré par cette
     * fabrique.
     *
     * @return Le nombre de colonnes d'aliens.
     */
    int getSquadronColumns();

    /**
     * Donne le délai séparant deux apparitions de bonus dans le niveau géré par
     * cette fabrique.
     *
     * @return Le délai entre deux bonus (en millisecondes).
     */
    long getBonusTemporization();

}