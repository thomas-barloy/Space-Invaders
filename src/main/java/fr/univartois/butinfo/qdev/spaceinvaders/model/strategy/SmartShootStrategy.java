package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

/**
 * Stratégie d'attaque intelligente des aliens.
 * Un alien tire lorsqu'il est (à peu près) aligné avec le joueur, au plus une fois par seconde.
 * Chaque alien doit avoir sa propre instance de cette stratégie.
 */
public class SmartShootStrategy implements IShootStrategy {

    /** La tolérance sur l'alignement horizontal (en pixels). */
    private static final int TOLERANCE = 10;

    /** Le délai minimal entre deux tirs (en millisecondes). */
    private static final long COOLDOWN = 1000;

    private long sinceLastShot = COOLDOWN;

    /**
     * Tire un projectile de l'alien lorsqu'il est aligné verticalement avec le joueur.
     *
     * @param alien L'alien qui tire
     * @param delta le temps écoulé depuis le dernier déplacement
     */
    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        sinceLastShot += delta;
        boolean aligned = Math.abs(alien.getX() - alien.getGame().getPlayerX()) <= TOLERANCE;
        if (aligned && sinceLastShot >= COOLDOWN) {
            sinceLastShot = 0;
            alien.getGame().alienFireShot(alien.getX() + alien.getWidth() / 2, alien.getY() + alien.getHeight());
        }
    }
}
