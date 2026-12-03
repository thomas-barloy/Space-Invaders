package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.IEtatMur;

/**
 * Un mur de protection, qui se dégrade à chaque tir d'alien reçu.
 */
public class Mur extends AbstractAnimated {

    /**
     * L'état courant (degré de dégradation) du mur.
     */
    private IEtatMur etat;

    public Mur(SpaceInvadersGame game, double xPosition, double yPosition, IEtatMur etatInitial) {
        super(game, xPosition, yPosition, etatInitial.getSprite());
        this.etat = etatInitial;
    }

    /**
     * Change l'état du mur et met à jour son apparence.
     *
     * @param etat Le nouvel état.
     */
    public void setEtat(IEtatMur etat) {
        this.etat = etat;
        setSprite(etat.getSprite());
    }

    /**
     * Retire le mur du jeu.
     */
    public void detruire() {
        game.removeAnimated(this);
    }

    @Override
    public void onHit() {
        etat.onHit(this);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other.isAlien() && !isDestroyed()) {
            // Un alien qui heurte le mur le détruit instantanément.
            detruire();
        }
    }

    @Override
    public boolean isMur() {
        return true;
    }

    @Override
    public boolean isAlien() {
        return false;
    }

    @Override
    public boolean isTir() {
        return false;
    }

    @Override
    public boolean isVaisseau() {
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
