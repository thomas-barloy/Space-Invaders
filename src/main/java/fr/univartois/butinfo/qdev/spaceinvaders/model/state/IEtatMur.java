package fr.univartois.butinfo.qdev.spaceinvaders.model.state;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.Mur;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;

/**
 * L'interface {@link IEtatMur} décrit les étapes de dégradation d'un mur
 * (patron <em>État</em>).
 */
public interface IEtatMur {

    /**
     * Donne l'apparence du mur dans cet état.
     *
     * @return Le sprite à afficher.
     */
    Sprite getSprite();

    /**
     * Réagit à un coup reçu par le mur (il se dégrade un peu plus).
     *
     * @param mur Le mur qui reçoit le coup.
     */
    void onHit(Mur mur);

}
