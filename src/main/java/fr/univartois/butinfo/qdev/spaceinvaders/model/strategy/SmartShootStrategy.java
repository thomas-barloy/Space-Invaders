package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class SmartShootStrategy implements IShootStrategy {

    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        // Tire si l'alien est aligné verticalement avec le joueur
        if (alien.getX() - alien.getGame().getPlayerX() == 0) {
            alien.getGame().alienFireShot(alien.getX() + alien.getWidth() / 2, alien.getY() + alien.getHeight());
        }
    }
}