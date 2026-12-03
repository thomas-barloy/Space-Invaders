package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

import java.util.ArrayList;
import java.util.List;

public class AlienUnit extends AbstractAnimated {

    private final List<IAnimated> aliens = new ArrayList<>();
    private IAnimated lastHitAlien;
    private long descentTimeLeft = 0;

    public AlienUnit(SpaceInvadersGame game, double x, double y, Sprite sprite) {
        super(game, x, y, sprite);
    }

    public void addAlien(IAnimated alien) {
        alien.setVerticalSpeed(0);
        aliens.add(alien);
    }

    @Override
    public boolean onStep(long timeDelta) {
        aliens.removeIf(IAnimated::isDestroyed);

        if (aliens.isEmpty()) {
            game.removeAnimated(this);
            return false;
        }

        boolean blocked = false;
        boolean anyMoved = false;
        for (IAnimated alien : aliens) {
            if (alien.onStep(timeDelta)) {
                anyMoved = true;
            } else {
                blocked = true;
            }
        }

        if (blocked) {
            descentTimeLeft = 400;
            for (IAnimated alien : aliens) {
                alien.setHorizontalSpeed(-alien.getHorizontalSpeed() * 1.02);
                alien.setVerticalSpeed(60);
            }
        } else if (descentTimeLeft > 0) {
            descentTimeLeft -= timeDelta;
            if (descentTimeLeft <= 0) {
                for (IAnimated alien : aliens) {
                    alien.setVerticalSpeed(0);
                }
            }
        }
        return anyMoved;
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        lastHitAlien = null;
        for (IAnimated alien : aliens) {
            if (alien.isCollidingWith(other)) {
                lastHitAlien = alien;
                return true;
            }
        }
        return false;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (lastHitAlien != null) {
            other.onCollisionWith(lastHitAlien);
        }
    }

    @Override
    public void onDespawn() {
        new ArrayList<>(aliens).forEach(IAnimated::onDespawn);
    }

    @Override
    public void onDestruction() {
        setDestroyed(true);
        new ArrayList<>(aliens).forEach(IAnimated::onDestruction);
    }

    @Override public boolean isAlien()    { return false; }
    @Override public boolean isTir()      { return false; }
    @Override public boolean isVaisseau() { return false; }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}