package fr.univartois.butinfo.qdev.spaceinvaders.model.factory;

import java.util.Objects;
import java.util.Random;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.BonusInvulnerabilite;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.BonusVie;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Tir;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.decorator.LifeDecorator;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.MurIntact;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.IShootStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.SquadronMovementStrategy;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * La classe AbstractGameElementFactory fournit le code commun à toutes les
 * fabriques de niveau (patron <em>Abstract Factory</em>).
 * <p>
 * Elle crée les éléments de la même manière quel que soit le niveau, et délègue
 * aux sous-classes (patron <em>Template Method</em>) tout ce qui fait varier la
 * difficulté : stratégies des aliens, points de vie, nombre d'aliens et rythme
 * d'apparition des bonus.
 * <p>
 * Les stratégies ayant un état propre (délai de tir, variante courante...), les
 * méthodes {@link #createMovementStrategy()} et {@link #createShootStrategy()}
 * doivent renvoyer une <strong>nouvelle instance</strong> à chaque appel : chaque
 * alien a ses propres stratégies.
 *
 * @author Maxence Beauvais
 *
 * @version 0.2.0
 */
public abstract class AbstractGameElementFactory implements IGameElementFactory {

    /**
     * La vitesse verticale d'un tir du joueur (négative : vers le haut), en pixels/s.
     */
    private static final double PLAYER_SHOT_SPEED = -300;

    /**
     * La vitesse verticale d'un tir d'alien (positive : vers le bas), en pixels/s.
     */
    private static final double ALIEN_SHOT_SPEED = 300;

    /**
     * La probabilité par défaut qu'un bonus soit un bonus de vie.
     */
    private static final double DEFAULT_LIFE_BONUS_PROBABILITY = 0.5;

    /**
     * Le nom du sprite d'un alien.
     */
    private static final String SPRITE_ALIEN = "alien";

    /**
     * Le nom du sprite du vaisseau du joueur.
     */
    private static final String SPRITE_SHIP = "ship";

    /**
     * Le nom du sprite du vaisseau du joueur lorsqu'il est invulnérable.
     */
    private static final String SPRITE_SHIP_INVULNERABLE = "ship-invulnerable";

    /**
     * Le nom du sprite d'un tir du joueur.
     */
    private static final String SPRITE_SHOT = "shot";

    /**
     * Le nom du sprite d'un tir d'alien.
     */
    private static final String SPRITE_ALIEN_SHOT = "alien-shot";

    /**
     * Le nom du sprite du bonus de vie.
     */
    private static final String SPRITE_BONUS_LIFE = "bonus-life";

    /**
     * Le nom du sprite du bonus d'invulnérabilité.
     */
    private static final String SPRITE_BONUS_SHIELD = "bonus-shield";

    /**
     * Le générateur utilisé pour choisir le type d'un bonus.
     */
    private final Random random;

    /**
     * Le fournisseur des {@link Sprite} des éléments créés.
     */
    private ISpriteStore spriteStore;

    /**
     * Le jeu dans lequel les éléments sont créés.
     */
    private SpaceInvadersGame game;

    /**
     * Crée une nouvelle instance de AbstractGameElementFactory.
     */
    protected AbstractGameElementFactory() {
        this(new Random());
    }

    /**
     * Crée une nouvelle instance de AbstractGameElementFactory.
     * Ce constructeur permet notamment de fournir un générateur déterministe lors
     * des tests.
     *
     * @param random Le générateur utilisé pour choisir le type d'un bonus.
     */
    protected AbstractGameElementFactory(Random random) {
        this.random = Objects.requireNonNull(random);
    }

    /**
     * Crée la stratégie de déplacement d'un nouvel alien de ce niveau.
     *
     * @return Une nouvelle instance de stratégie de déplacement.
     */
    protected abstract IMovementStrategy createMovementStrategy();

    /**
     * Crée la stratégie de tir d'un nouvel alien de ce niveau.
     *
     * @return Une nouvelle instance de stratégie de tir.
     */
    protected abstract IShootStrategy createShootStrategy();

    /**
     * Donne le nombre de points de vie d'un alien de ce niveau.
     *
     * @return Les points de vie d'un alien.
     */
    protected abstract int getAlienLife();

    /**
     * Donne la probabilité qu'un bonus qui apparaît soit un bonus de vie (sinon, il
     * s'agit d'un bonus d'invulnérabilité).
     * Par défaut, les deux types de bonus sont équiprobables.
     *
     * @return Une probabilité comprise entre 0 et 1.
     */
    protected double getLifeBonusProbability() {
        return DEFAULT_LIFE_BONUS_PROBABILITY;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * setSpriteStore(fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore)
     */
    @Override
    public void setSpriteStore(ISpriteStore spriteStore) {
        this.spriteStore = spriteStore;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * setGame(fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame)
     */
    @Override
    public void setGame(SpaceInvadersGame game) {
        this.game = game;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createAlien(int, int)
     */
    @Override
    public IAnimated createAlien(int x, int y) {
        return buildAlien(x, y, createMovementStrategy());
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createSquadronAlien(int, int)
     */
    @Override
    public IAnimated createSquadronAlien(int x, int y) {
        // Dans une escadrille, c'est l'escadrille qui gère la vitesse des aliens.
        return buildAlien(x, y, new SquadronMovementStrategy());
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createShip(int, int)
     */
    @Override
    public IAnimated createShip(int x, int y) {
        checkReady();
        var ship = new VaisseauJoueur(game, x, y, sprite(SPRITE_SHIP),
                sprite(SPRITE_SHIP_INVULNERABLE));

        // La vie du joueur est la propriété du jeu (affichée dans la vue).
        return new LifeDecorator(ship, game.lifeProperty(), game::playerIsDead);
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createShot(int, int)
     */
    @Override
    public IAnimated createShot(int x, int y) {
        checkReady();
        var shot = new Tir(game, x, y, sprite(SPRITE_SHOT), false);
        shot.setVerticalSpeed(PLAYER_SHOT_SPEED);
        return shot;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createAlienShot(int, int)
     */
    @Override
    public IAnimated createAlienShot(int x, int y) {
        checkReady();
        var shot = new Tir(game, x, y, sprite(SPRITE_ALIEN_SHOT), true);
        shot.setVerticalSpeed(ALIEN_SHOT_SPEED);
        return shot;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createBonus(int, int)
     */
    @Override
    public IAnimated createBonus(int x, int y) {
        checkReady();
        if (random.nextDouble() < getLifeBonusProbability()) {
            return new BonusVie(game, x, y, sprite(SPRITE_BONUS_LIFE));
        }
        return new BonusInvulnerabilite(game, x, y, sprite(SPRITE_BONUS_SHIELD));
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory#
     * createWall(int, int)
     */
    @Override
    public IAnimated createWall(int x, int y) {
        checkReady();
        return new Mur(game, x, y, new MurIntact(spriteStore));
    }

    /**
     * Donne le jeu dans lequel cette fabrique crée les éléments.
     * Les sous-classes peuvent en avoir besoin pour configurer leurs stratégies
     * (par exemple, avec la largeur de l'écran).
     *
     * @return Le jeu.
     *
     * @throws IllegalStateException Si le jeu n'a pas été renseigné.
     */
    protected final SpaceInvadersGame getGame() {
        checkReady();
        return game;
    }

    /**
     * Crée un alien avec la stratégie de déplacement donnée, la stratégie de tir et
     * la vie propres au niveau.
     *
     * @param x La position initiale de l'alien en x.
     * @param y La position initiale de l'alien en y.
     * @param movementStrategy La stratégie de déplacement de l'alien.
     *
     * @return L'alien créé, décoré pour avoir des points de vie.
     */
    private IAnimated buildAlien(int x, int y, IMovementStrategy movementStrategy) {
        checkReady();
        var alien = new VaisseauAlien(game, x, y, sprite(SPRITE_ALIEN),
                movementStrategy, createShootStrategy());

        // L'alien est décoré pour avoir des points de vie : il meurt quand ils tombent à 0.
        return new LifeDecorator(alien, getAlienLife(), () -> game.alienIsDead(alien));
    }

    /**
     * Récupère le sprite portant le nom donné auprès du fournisseur de sprites.
     *
     * @param name Le nom du sprite à récupérer.
     *
     * @return Le sprite correspondant.
     */
    private Sprite sprite(String name) {
        return spriteStore.getSprite(name);
    }

    /**
     * Vérifie que la fabrique est prête à créer des éléments, c'est-à-dire que le
     * jeu et le fournisseur de sprites lui ont bien été donnés.
     *
     * @throws IllegalStateException Si le jeu ou le fournisseur de sprites manque.
     */
    private void checkReady() {
        if ((game == null) || (spriteStore == null)) {
            throw new IllegalStateException(
                    "Le jeu et le fournisseur de sprites doivent être renseignés "
                            + "avant de créer des éléments.");
        }
    }

}