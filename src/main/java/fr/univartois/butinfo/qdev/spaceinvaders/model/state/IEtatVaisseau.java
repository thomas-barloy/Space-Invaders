package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauJoueur;

/**
 * L'interface {@link IEtatVaisseau} décrit le comportement du vaisseau du joueur
 * selon qu'il est vulnérable ou invulnérable (patron <em>État</em>).
 */
public interface IEtatVaisseau {

    /**
     * Indique si le vaisseau peut être blessé dans cet état.
     *
     * @return Si le vaisseau est vulnérable.
     */
    boolean isVulnerable();

    /**
     * Réagit à un coup reçu par le vaisseau.
     *
     * @param vaisseau Le vaisseau qui reçoit le coup.
     */
    void onHit(VaisseauJoueur vaisseau);

    /**
     * Met à jour l'état au fil du temps.
     *
     * @param vaisseau Le vaisseau du joueur.
     * @param delta Le temps écoulé (en ms) depuis la dernière mise à jour.
     */
    void onStep(VaisseauJoueur vaisseau, long delta);

}
