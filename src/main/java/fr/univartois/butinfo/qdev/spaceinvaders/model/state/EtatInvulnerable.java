package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;

/**
 * L'état {@link EtatInvulnerable} : les tirs n'ont aucun effet.
 * Le temps est mesuré via {@code onStep()} (pas de {@code Timer}).
 */
public class EtatInvulnerable implements IEtatVaisseau {

    /**
     * La durée totale (en ms) de l'invulnérabilité.
     */
    private final long duree;

    /**
     * Le temps écoulé (en ms) depuis le début de l'invulnérabilité.
     */
    private long ecoule = 0;

    /**
     * Crée une nouvelle instance de EtatInvulnerable.
     *
     * @param duree La durée de l'invulnérabilité, en ms.
     */
    public EtatInvulnerable(long duree) {
        this.duree = duree;
    }

    @Override
    public boolean isVulnerable() {
        return false;
    }

    @Override
    public void onHit(VaisseauJoueur vaisseau) {
        // Le vaisseau est invulnérable : il ne se passe rien.
    }

    @Override
    public void onStep(VaisseauJoueur vaisseau, long delta) {
        ecoule += delta;
        if (ecoule >= duree) {
            vaisseau.devenirVulnerable();
        }
    }

}
