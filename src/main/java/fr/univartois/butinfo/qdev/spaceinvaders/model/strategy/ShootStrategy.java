package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

import java.util.List;
import java.util.Random;

public class ShootStrategy implements IShootStrategy {

    /**
     * Générateur de nombres aléatoires pour le choix de la stratégie.
     */
    private static final Random RANDOM = new Random();

    /**
     * Liste des stratégies de tir disponibles.
     */
    private final List<IShootStrategy> strategies;

    /**
     * Stratégie de tir actuellement utilisée par l'alien.
     */
    private IShootStrategy currentStrategy;

    /**
     * Vitesse horizontale mémorisée lors de l'appel précédent pour détecter les demi-tours.
     */
    private double previousHorizontalSpeed;

    public ShootStrategy(List<IShootStrategy> strategies){
        if (strategies == null || strategies.isEmpty()){
            throw new IllegalArgumentException("La liste de strategies ne peut pas etre vide");

        }
        int random = RANDOM.nextInt(strategies.size());
        this.strategies = List.copyOf(strategies);
        this.currentStrategy = strategies.get(random);
        this.previousHorizontalSpeed = 0;


    }

    private IShootStrategy pickRandomStrategy() {
        return strategies.get(RANDOM.nextInt(strategies.size()));
    }

    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        double currentSpeed = alien.getHorizontalSpeed();

        if (previousHorizontalSpeed == 0) {

            previousHorizontalSpeed = currentSpeed;
        } else if (currentSpeed * previousHorizontalSpeed < 0) {

            currentStrategy = pickRandomStrategy();
            previousHorizontalSpeed = currentSpeed;
        }


        currentStrategy.tryToShoot(alien, delta);


}}
