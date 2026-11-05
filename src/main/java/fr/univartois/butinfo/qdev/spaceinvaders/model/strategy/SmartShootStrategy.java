package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Stratégie d'attaque intelligente des aliens
 */
public class SmartShootStrategy implements IShootStrategy {

    /**
     * Tire un projectile de l'alien lorsqu'il est aligné verticalement avec le joueur
     * @param alien L'alien qui tire
     * @param delta le temps écoulé depuis le dernier déplacement
     */
    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        if (alien.getX() - alien.getGame().getPlayerX() == 0) {
            alien.getGame().alienFireShot(alien.getX() + alien.getWidth() / 2, alien.getY() + alien.getHeight());
        }
    }
}