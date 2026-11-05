package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class BasicShootStrategy implements IShootStrategy {
    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        // Pas de tir dans cette stratégie de base
    }
}