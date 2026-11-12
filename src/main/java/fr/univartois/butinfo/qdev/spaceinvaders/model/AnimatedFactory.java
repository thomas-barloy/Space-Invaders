package fr.univartois.butinfo.qdev.spaceinvaders.model;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Tir;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;
import fr.univartois.butinfo.qdev.spaceinvaders.model.decorator.LifeDecorator;
import fr.univartois.butinfo.qdev.spaceinvaders.model.strategy.*;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;

public class AnimatedFactory implements IAnimatedFactory {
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
        var alien = new VaisseauAlien(game, x, y, spriteStore.getSprite("alien"),
                new SmartMovementStrategy(), new RandomShootStrategy());
        return new LifeDecorator(alien, 3, () -> game.alienIsDead(alien));
    }

    @Override
    public IAnimated createShip(int x, int y) {
        var ship = new VaisseauJoueur(game, x, y, spriteStore.getSprite("ship"),
                spriteStore.getSprite("ship-invulnerable"));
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

}
