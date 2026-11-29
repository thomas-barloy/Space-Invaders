package fr.univartois.butinfo.qdev.spaceinvaders.model;

import java.util.Random;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.BonusInvulnerabilite;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.BonusVie;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Tir;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.decorator.LifeDecorator;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.MurIntact;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

public class AnimatedFactory implements IAnimatedFactory {

    private static final int ALIEN_LIFE = 3;

    private final Random random = new Random();

    private ISpriteStore spriteStore;
    private SpaceInvadersGame game;

    public AnimatedFactory(){
        this.spriteStore = null;
        this.game = null;
    }

    @Override
    public void setSpriteStore(ISpriteStore spriteStore){
        this.spriteStore = spriteStore;
    }

    @Override
    public void setGame(SpaceInvadersGame game) {
        this.game = game;
    }

    @Override
    public IAnimated createAlien(int x, int y) {
        IShootStrategy tirAleatoire = new RandomCompositeShootStrategy(
                3000,
                new BasicShootStrategy(),
                new RandomShootStrategy()
        );

        IShootStrategy tirMoitieEcran = new ScreenHalfCompositeShootStrategy(
                game.getWidth(),
                new BasicShootStrategy(),
                new SmartShootStrategy()
        );

        IShootStrategy strategieChoisie = random.nextBoolean() ? tirAleatoire : tirMoitieEcran;

        var alien = new VaisseauAlien(game, x, y, spriteStore.getSprite("alien"),
                new RandomCompositeMovementStrategy(new BasicMovementStrategy(),
                        new SmartMovementStrategy(), new RandomMovementStrategy()),
                new RandomShootStrategy());
        // L'alien est décoré pour avoir des points de vie : il meurt quand ils tombent à 0.
        return new LifeDecorator(alien, ALIEN_LIFE, () -> game.alienIsDead(alien));
    }

    @Override
    public IAnimated createShip(int x, int y) {
        var ship = new VaisseauJoueur(game, x, y, spriteStore.getSprite("ship"),
                spriteStore.getSprite("ship-invulnerable"));
        // La vie du joueur est la propriété du jeu (affichée dans la vue).
        return new LifeDecorator(ship, game.lifeProperty(), game::playerIsDead);
    }

    @Override
    public IAnimated createShot(int x, int y){
        // Tir du joueur (va vers le haut)
        Tir shot = new Tir(game, x, y, spriteStore.getSprite("shot"), false);
        shot.setVerticalSpeed(-300);
        return shot;
    }

    @Override
    public IAnimated createAlienShot(int x, int y) {
        // Tir de l'alien (va vers le bas)
        Tir shot = new Tir(game, x, y, spriteStore.getSprite("alien-shot"), true);
        shot.setVerticalSpeed(300);
        return shot;
    }

    @Override
    public IAnimated createBonus(int x, int y) {
        if (random.nextBoolean()) {
            return new BonusVie(game, x, y, spriteStore.getSprite("bonus-life"));
        }
        return new BonusInvulnerabilite(game, x, y, spriteStore.getSprite("bonus-shield"));
    }

    @Override
    public IAnimated createWall(int x, int y) {
        return new Mur(game, x, y, new MurIntact(spriteStore));
    }

    @Override
    public IAnimated createSquadronAlien(int x, int y) {
        IAnimated alien = new VaisseauAlien(game, x, y, spriteStore.getSprite("alien"),
                new SquadronMovementStrategy(), new RandomShootStrategy());
        return new LifeDecorator(alien, ALIEN_LIFE, () -> game.alienIsDead(alien));
    }
}
