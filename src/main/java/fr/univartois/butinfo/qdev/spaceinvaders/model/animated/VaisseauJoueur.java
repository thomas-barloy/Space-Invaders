package fr.univartois.butinfo.qdev.spaceinvaders.model.animated;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import fr.univartois.butinfo.qdev.spaceinvaders.model.SpaceInvadersGame;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.EtatInvulnerable;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.EtatVulnerable;
import fr.univartois.butinfo.qdev.spaceinvaders.model.state.IEtatVaisseau;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * Le vaisseau du joueur, qui alterne entre vulnérabilité et invulnérabilité
 * (patron <em>État</em>).
 */
public class VaisseauJoueur extends AbstractAnimated {

    /**
     * L'apparence normale du vaisseau.
     */
    private final Sprite spriteNormal;

    /**
     * L'apparence du vaisseau lorsqu'il est invulnérable.
     */
    private final Sprite spriteInvulnerable;

    /**
     * L'état courant du vaisseau.
     */
    private IEtatVaisseau etat = new EtatVulnerable();

    public VaisseauJoueur(SpaceInvadersGame game, double xPosition, double yPosition,
            Sprite sprite, Sprite spriteInvulnerable) {
        super(game, xPosition, yPosition, sprite);
        this.spriteNormal = sprite;
        this.spriteInvulnerable = spriteInvulnerable;
    }

    /**
     * Rend le vaisseau invulnérable pour la durée donnée (écrase l'éventuelle
     * invulnérabilité en cours).
     *
     * @param duree La durée, en ms.
     */
    public void devenirInvulnerable(long duree) {
        etat = new EtatInvulnerable(duree);
        setSprite(spriteInvulnerable);
    }

    /**
     * Rend le vaisseau vulnérable, avec son apparence d'origine.
     */
    public void devenirVulnerable() {
        etat = new EtatVulnerable();
        setSprite(spriteNormal);
    }

    @Override
    public boolean isVulnerable() {
        return etat.isVulnerable();
    }

    @Override
    public void onHit() {
        etat.onHit(this);
    }

    @Override
    public boolean onStep(long delta) {
        boolean moved = super.onStep(delta);
        etat.onStep(this, delta);
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Les collisions sont gérées par les tirs et par les bonus.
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
        return true;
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
