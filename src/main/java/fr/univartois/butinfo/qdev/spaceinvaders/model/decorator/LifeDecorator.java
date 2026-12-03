package fr.univartois.butinfo.qdev.spaceinvaders.model.decorator;

import fr.univartois.butinfo.qdev.spaceinvaders.model.IAnimated;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * Le décorateur {@link LifeDecorator} ajoute des points de vie à un objet animé
 * (alien ou vaisseau du joueur).
 * Chaque coup reçu retire un point de vie, et l'objet « meurt » (réaction
 * fournie à la construction) lorsque les points de vie atteignent 0.
 */
public class LifeDecorator extends AbstractAnimatedDecorator {

    /**
     * Les points de vie de l'objet.
     */
    private final IntegerProperty life;

    /**
     * La réaction à exécuter lorsque les points de vie atteignent 0.
     */
    private final Runnable onDeath;

    /**
     * Crée un décorateur avec ses propres points de vie (cas des aliens).
     *
     * @param decorated L'objet à décorer.
     * @param initialLife Le nombre initial de points de vie.
     * @param onDeath Ce qui doit se passer quand l'objet n'a plus de vie.
     */
    public LifeDecorator(IAnimated decorated, int initialLife, Runnable onDeath) {
        this(decorated, new SimpleIntegerProperty(initialLife), onDeath);
    }

    /**
     * Crée un décorateur qui partage des points de vie existants (cas du joueur,
     * dont la vie est affichée par la vue).
     *
     * @param decorated L'objet à décorer.
     * @param life La propriété contenant les points de vie.
     * @param onDeath Ce qui doit se passer quand l'objet n'a plus de vie.
     */
    public LifeDecorator(IAnimated decorated, IntegerProperty life, Runnable onDeath) {
        super(decorated);
        this.life = life;
        this.onDeath = onDeath;
    }

    /**
     * Donne la propriété contenant les points de vie.
     *
     * @return Les points de vie.
     */
    public IntegerProperty lifeProperty() {
        return life;
    }

    @Override
    public void onHit() {
        if (!decorated.isVulnerable()) {
            // Le coup n'a aucun effet (par exemple, le joueur est invulnérable).
            return;
        }

        life.set(life.get() - 1);

        // Le coup est transmis à l'objet décoré (le vaisseau devient invulnérable...).
        decorated.onHit();

        if (life.get() <= 0) {
            onDeath.run();
        }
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
