package fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;

import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;

public class SquadronMovementStrategy implements IMovementStrategy {

    @Override
    public boolean computeStep(VaisseauAlien alien, long delta) {
        SpaceInvadersGame game = alien.getGame();

        // On utilise xProperty()/yProperty() car getX()/getY() tronquent en int,
        // ce qui annulerait les petits déplacements (ex. 15 px/s * 16 ms).
        double newX = alien.xProperty().get() + alien.getHorizontalSpeed() * delta / 1000;
        double newY = alien.yProperty().get() + alien.getVerticalSpeed() * delta / 1000;

        if (newX < game.getLeftLimit()
                || newX + alien.getWidth() > game.getRightLimit()) {
            return false; // bloqué : c'est l'escadrille qui réagira
        }

        alien.setX(newX);
        alien.setY(newY);

        if (newY + alien.getHeight() >= game.getBottomLimit()) {
            game.alienReachedPlanet();
        }
        return true;
    }
}