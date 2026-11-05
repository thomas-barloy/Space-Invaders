package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public interface IShootStrategy {
    void tryToShoot(VaisseauAlien alien, long delta);
}