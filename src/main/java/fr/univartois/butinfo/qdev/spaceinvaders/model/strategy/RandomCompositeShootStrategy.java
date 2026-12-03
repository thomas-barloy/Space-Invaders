package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class RandomCompositeShootStrategy implements IShootStrategy {

    private final List<IShootStrategy> strategies = new ArrayList<>();
    private final Random random = new Random();
    private IShootStrategy currentStrategy;

    private final long delayMillis;
    private long elapsedTime = 0;

    public RandomCompositeShootStrategy(long delayMillis, IShootStrategy... initialStrategies) {
        this.delayMillis = delayMillis;
        for (IShootStrategy strategy : initialStrategies) {
            addStrategy(strategy);
        }
    }

    public void addStrategy(IShootStrategy strategy) {
        strategies.add(strategy);
        if (currentStrategy == null) {
            currentStrategy = strategy;
        }
    }

    @Override
    public void tryToShoot(VaisseauAlien alien, long delta) {
        if (strategies.isEmpty()) {
            return;
        }

        elapsedTime += delta;
        if (elapsedTime >= delayMillis) {
            currentStrategy = strategies.get(random.nextInt(strategies.size()));
            elapsedTime = 0;
        }

        currentStrategy.tryToShoot(alien, delta);
    }
}
