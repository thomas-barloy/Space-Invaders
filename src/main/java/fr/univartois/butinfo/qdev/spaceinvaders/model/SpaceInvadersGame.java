/*
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2026 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.qdev.spaceinvaders.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.AlienUnit;
import fr.univartois.butinfo.qdev.spaceinvaders.model.animated.VaisseauAlien;
import fr.univartois.butinfo.qdev.spaceinvaders.view.ISpriteStore;
import fr.univartois.butinfo.qdev.spaceinvaders.view.Sprite;
import javafx.animation.AnimationTimer;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * La classe SpaceInvadersGame permet de gérer une partie du jeu Space-Invaders.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class SpaceInvadersGame {

    /**
     * La vitesse du vaisseau du joueur lorsqu'il se déplace (en pixels/s).
     */
    private static final double SHIP_SPEED = 150;

    /**
     * La temporisation contraignant le temps entre deux tirs successifs (en
     * millisecondes).
     */
    private static final long SHOT_TEMPORIZATION = 500;

    /**
     * La temporisation contraignant le délai entre deux apparitions de bonus.
     */
    private static final long BONUS_TEMPORIZATION = 20000;

    /**
     * La largeur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     */
    private final int width;

    /**
     * La hauteur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     */
    private final int height;

    /**
     * L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du jeu.
     */
    private final ISpriteStore spriteStore;

    /**
     * L'instance de {@link IAnimatedFactory} permettant de créer les objets du jeu.
     */
    private IAnimatedFactory factory;

    /**
     * Le vaisseau du joueur.
     */
    private IAnimated ship;

    /**
     * Le délai depuis la dernière apparition d'un bonus.
     * Lorsque ce délai atteint 20 secondes, un nouveau bonus peut apparaître.
     */
    private long lastBonusDrop = 0;

    /**
     * Le timestamp du dernier tir.
     * Il permet de s'assurer que le joueur ne tire pas trop souvent.
     */
    private long lastShot = 0;

    /**
     * Le nombre d'aliens encore vivants.
     */
    private int nbRemainingAliens;

    /**
     * Le nombre de vies restantes pour le joueur.
     */
    private final IntegerProperty life = new SimpleIntegerProperty();

    /**
     * Le score du joueur (en nombre d'aliens éliminés).
     */
    private final IntegerProperty score = new SimpleIntegerProperty();

    /**
     * La liste des objets mobiles du jeu.
     */
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();

    /**
     * La liste des objets animés du jeu.
     */
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();

    /**
     * L'animation du jeu, qui permet aux différents objets de se déplacer.
     */
    private final AnimationTimer animation = new GameAnimation(this, movingObjects, animatedObjects);

    /**
     * Le contrôleur du jeu.
     */
    private ISpaceInvadersController controller;

    /**
     * Indique si une partie est en cours.
     */
    private final Random random = new Random();

    private boolean running;

    /**
     * Crée une nouvelle instance de SpaceInvadersGame.
     *
     * @param width La largeur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param height La hauteur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param spriteStore L'instance de {@link ISpriteStore} permettant de créer les
     *        {@link Sprite} du jeu.
     * @param factory L'instance de {@link IAnimatedFactory} permettant de créer les
     *        objets du jeu.
     */
    public SpaceInvadersGame(int width, int height, ISpriteStore spriteStore,
            IAnimatedFactory factory) {
        this.width = width;
        this.height = height;
        this.spriteStore = spriteStore;
        this.factory = factory;
    }

    /**
     * Associe à cette partie de Space-Invaders le contrôleur gérant l'affichage du jeu.
     *
     * @param controller Le contrôleur de l'application.
     */
    public void setController(ISpaceInvadersController controller) {
        this.controller = controller;
    }

    /**
     * Donne la largeur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     *
     * @return La largeur du jeu.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Donne la limite à gauche pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite à gauche pour la position des objets mobiles du jeu.
     */
    public int getLeftLimit() {
        return 10;
    }

    /**
     * Donne la limite à droite pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite à droite pour la position des objets mobiles du jeu.
     */
    public int getRightLimit() {
        return width - 10;
    }

    /**
     * Donne la hauteur sur laquelle les objets du jeu peuvent se déplacer (en pixels).
     *
     * @return La hauteur du jeu.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Donne la limite en haut pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite en haut pour la position des objets mobiles du jeu.
     */
    public int getTopLimit() {
        return 10;
    }

    /**
     * Donne la limite en bas pour la position des objets mobiles du jeu (mesurée en
     * pixels).
     *
     * @return La limite en bas pour la position des objets mobiles du jeu.
     */
    public int getBottomLimit() {
        return height - 100;
    }

    /**
     * Prépare une partie de Space-Invaders sur le contrôleur de l'application.
     */
    public void prepare() {
        factory.setSpriteStore(spriteStore);
        factory.setGame(this);

        controller.setSpriteStore(spriteStore);
        controller.prepare();
        controller.bindScore(score);
        controller.bindLife(life);
    }

    /**
     * Démarre cette partie de Space-Invaders.
     * Cette méthode permet également de redémarrer une nouvelle partie.
     */
    public void start() {
        initStatistics();
        createAnimated();
        running = true;
        animation.start();
    }

    /**
     * Crée les différents objets animés présents au début de la partie.
     */
    private void createAnimated() {
        // On commence par enlever tous les objets animés encore présents.
        clearAnimated();
        // Le vaisseau du joueur et les aliens sont créés via la fabrique.
        ship = factory.createShip(getRightLimit() / 2, getBottomLimit());
        addMoving(ship);
        createWalls();
        createSquadron();
    }

    private void createSquadron() {
        int rows = 3;
        int columns = 6;
        int spacing = spriteStore.getSpriteSize() + 20;
        int startX = getRightLimit() / 2 - (columns * spacing) / 2;

        List<IAnimated> aliens = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                IAnimated alien = factory.createSquadronAlien(
                        startX + c * spacing, getTopLimit() + r * spacing);
                aliens.add(alien);

                // Ajout au contrôleur uniquement (affichage), pas à animatedObjects.
                controller.addAnimated(alien);
                alien.onSpawn();
                nbRemainingAliens++;
            }
        }

        // L'escadrille réutilise le sprite du premier alien (AbstractAnimated en exige un).
        AlienUnit unit = new AlienUnit(this, 0, 0, aliens.get(0).getSprite());
        aliens.forEach(unit::addAlien);

        // Seule l'escadrille est enregistrée dans les listes du jeu.
        movingObjects.add(unit);
        animatedObjects.add(unit);
    }

    /**
     * Initialise les statistiques de cette partie.
     */
    private void createWalls() {
        int nbGroups = 4;
        int blocksPerGroup = 3;
        int blockSize = spriteStore.getSpriteSize();
        int spacing = getRightLimit() / nbGroups;
        int y = getBottomLimit() - 70;
        for (int g = 0; g < nbGroups; g++) {
            int startX = g * spacing + (spacing - blocksPerGroup * blockSize) / 2;
            for (int b = 0; b < blocksPerGroup; b++) {
                addAnimated(factory.createWall(startX + b * blockSize, y));
            }
        }
    }

    private void initStatistics() {
        life.set(3);
        score.set(0);
        nbRemainingAliens = 0;
    }

    /**
     * Modifie l'état du jeu après un certain délai.
     *
     * @param timeDelta Le temps écoulé depuis la dernière mise à jour du jeu
     *        (en millisecondes).
     */
    public void onStep(long timeDelta) {
        // On regarde s'il est temps de déposer un bonus.
        lastBonusDrop += timeDelta;
        if (lastBonusDrop >= BONUS_TEMPORIZATION) {
            dropBonus();
            lastBonusDrop = 0;
        }
    }

    /**
     * Fait apparaître aléatoirement un bonus.
     * Cette méthode est appelée régulièrement, avec un délai de
     * {@link #BONUS_TEMPORIZATION} entre chaque appel.
     *
     * @see #onStep(long)
     */
    private void dropBonus() {
        int x = getLeftLimit() + random.nextInt(getRightLimit() - getLeftLimit() - spriteStore.getSpriteSize());
        addMoving(factory.createBonus(x, getTopLimit()));
    }

    /**
     * Déplace le vaisseau du joueur vers la gauche.
     */
    public void moveLeft() {
        ship.setHorizontalSpeed(-SHIP_SPEED);
    }

    /**
     * Déplace le vaisseau du joueur vers la droite.
     */
    public void moveRight() {
        ship.setHorizontalSpeed(SHIP_SPEED);
    }

    /**
     * Arrête le déplacement du vaisseau du joueur.
     */
    public void stopMoving() {
        ship.setHorizontalSpeed(0);
    }

    /**
     * Déclenche un tir depuis le vaisseau du joueur.
     * Cette méthode est sans effet si le délai entre deux tirs n'est pas atteint.
     */
    public void fireShot() {
        // TODO Déclencher un tir, à condition que le délai ait été respecté.
        if(lastShot + SHOT_TEMPORIZATION < System.currentTimeMillis()) {
            lastShot = System.currentTimeMillis();
            addMoving(factory.createShot(ship.getX() + 8, ship.getY() - 30));
        }
    }

    /**
     * Met à jour le score du joueur lorsqu'un alien est tué.
     * Si c'était le dernier, le joueur gagne la partie.
     *
     * @param alien L'alien qui a été tué.
     */
    public void alienIsDead(IAnimated alien) {
        // TODO Mettre à jour l'état du jeu.
        score.set(score.get() + 1);
        nbRemainingAliens -= 1;
        alien.setDestroyed(true);
        removeAnimated(alien);
        if (nbRemainingAliens == 0) {
            endGame("Bravo, vous avez gagné !!");
        }
    }

    /**
     * Donne un point de vie supplémentaire au joueur (bonus de vie).
     */
    public void addPlayerLife() {
        life.set(life.get() + 1);
    }

    /**
     * Donne la propriété contenant les points de vie du joueur.
     *
     * @return Les points de vie du joueur.
     */
    public IntegerProperty lifeProperty() {
        return life;
    }

    /**
     * Termine la partie lorsque le joueur est tué.
     */
    public void playerIsDead() {
        endGame("Vous êtes mort !");
    }

    /**
     * Termine la partie lorsque les aliens atteignent la planète.
     */
    public void alienReachedPlanet() {
        endGame("Les aliens ont atteint la planète !");
    }

    /**
     * Termine la partie en arrêtant l'animation, puis affiche le message de fin.
     * Cette méthode est sans effet si la partie est déjà terminée.
     *
     * @param message Le message à afficher.
     */
    private void endGame(String message) {
        if (!running) {
            return;
        }
        running = false;
        animation.stop();
        stopMoving();
        controller.gameOver(message);
    }

    /**
     * Ajoute un objet mobile dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addMoving(IAnimated object) {
        movingObjects.add(object);
        addAnimated(object);
    }

    /**
     * Ajoute un objet animé dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addAnimated(IAnimated object) {
        animatedObjects.add(object);
        controller.addAnimated(object);
        object.onSpawn();
    }

    /**
     * Supprime un objet animé dans le jeu.
     *
     * @param object L'objet à supprimer.
     */
    public void removeAnimated(IAnimated object) {
        animatedObjects.remove(object);
        movingObjects.remove(object);
        object.onDespawn();
        object.onDestruction();
    }

    /**
     * Supprime tous les objets animés dans le jeu.
     */
    private void clearAnimated() {
        for (var animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    /**
     * Permet de récupérer la position en X du joueur.
     */
    public int getPlayerX() {
        return ship != null ? ship.getX() : 0;
    }

    /**
     * Déclenche un tir ennemi depuis un alien.
     */
    public void alienFireShot(int x, int y) {
        addMoving(factory.createAlienShot(x, y));
    }
}
