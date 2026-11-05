package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public interface IMovementStrategy {
    boolean computeStep(VaisseauAlien alien, long delta);
}
