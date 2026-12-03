package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;

/**
 * L'état {@link EtatVulnerable} : un tir blesse le joueur, qui devient alors
 * temporairement invulnérable (et change d'apparence).
 */
public class EtatVulnerable implements IEtatVaisseau {

    /**
     * La durée (en ms) de l'invulnérabilité qui suit un tir reçu.
     */
    private static final long DUREE_INVULNERABILITE = 2000;

    @Override
    public boolean isVulnerable() {
        return true;
    }

    @Override
    public void onHit(VaisseauJoueur vaisseau) {
        vaisseau.devenirInvulnerable(DUREE_INVULNERABILITE);
    }

    @Override
    public void onStep(VaisseauJoueur vaisseau, long delta) {
        // Rien à faire tant que le vaisseau est vulnérable.
    }

}
