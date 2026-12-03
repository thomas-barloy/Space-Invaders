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
import fr.univartois.butinfo.qdev.spaceinvaders.model.factory.IGameElementFactory;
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
     * L'unique instance de cette classe.
     */
    private static SpaceInvadersGame INSTANCE;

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
     * Les fabriques de niveau, dans l'ordre dans lequel les niveaux sont joués.
     */
    private final List<IGameElementFactory> levels;

    /**
     * L'indice (à partir de 0) du niveau en cours.
     */
    private int currentLevel;

    /**
     * L'instance de {@link IGameElementFactory} du niveau en cours, qui permet de
     * créer les objets du jeu.
     */
    private IGameElementFactory factory;

    /**
     * Indique si le niveau en cours est terminé et qu'il faut passer au suivant dès
     * la prochaine mise à jour du jeu.
     */
    private boolean nextLevelPending;

    /**
     * Le vaisseau du joueur.
     */
    private IAnimated ship;

    /**
     * Le délai depuis la dernière apparition d'un bonus.
     * Lorsque ce délai atteint celui du niveau en cours, un nouveau bonus peut
     * apparaître.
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
     * Le générateur utilisé pour choisir la position des bonus.
     */
    private final Random random = new Random();

    /**
     * Indique si une partie est en cours.
     */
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
     * @param levels Les fabriques de niveau, dans l'ordre dans lequel les niveaux
     *        sont joués.
     *
     * @throws IllegalArgumentException S'il n'y a aucun niveau.
     */
    private SpaceInvadersGame(int width, int height, ISpriteStore spriteStore,
                              List<IGameElementFactory> levels) {
        if (levels.isEmpty()) {
            throw new IllegalArgumentException("Au moins un niveau est nécessaire");
        }
        this.width = width;
        this.height = height;
        this.spriteStore = spriteStore;
        this.levels = List.copyOf(levels);
        this.factory = this.levels.get(0);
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
     * Donne le nombre d'aliens encore vivants.
     *
     * @return Le nombre d'aliens restants.
     */
    public int getNbRemainingAliens() {
        return nbRemainingAliens;
    }

    /**
     * Prépare une partie de Space-Invaders sur le contrôleur de l'application.
     */
    public void prepare() {
        // Toutes les fabriques de niveau ont besoin du jeu et du fournisseur de sprites.
        for (var level : levels) {
            level.setSpriteStore(spriteStore);
            level.setGame(this);
        }

        controller.setSpriteStore(spriteStore);
        controller.prepare();
        controller.bindScore(score);
        controller.bindLife(life);
    }

    /**
     * Démarre cette partie de Space-Invaders, au premier niveau.
     * Cette méthode permet également de redémarrer une nouvelle partie.
     */
    public void start() {
        currentLevel = 0;
        nextLevelPending = false;
        initStatistics();
        createAnimated();
        running = true;
        animation.start();
    }

    /**
     * Crée les différents objets animés présents au début du niveau en cours.
     */
    private void createAnimated() {
        // Le niveau en cours détermine la fabrique à utiliser.
        factory = levels.get(currentLevel);
        nbRemainingAliens = 0;
        lastBonusDrop = 0;

        // On commence par enlever tous les objets animés encore présents.
        clearAnimated();

        // Le vaisseau du joueur et les aliens sont créés via la fabrique.
        ship = factory.createShip(getRightLimit() / 2, getBottomLimit());
        addMoving(ship);
        createWalls();
        createSquadron();
    }

    private void createSquadron() {
        int rows = factory.getSquadronRows();
        int columns = factory.getSquadronColumns();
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
     * Crée les murs de protection du niveau en cours.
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

    /**
     * Initialise les statistiques de cette partie.
     */
    private void initStatistics() {
        life.set(3);
        score.set(0);
    }

    /**
     * Modifie l'état du jeu après un certain délai.
     *
     * @param timeDelta Le temps écoulé depuis la dernière mise à jour du jeu
     *        (en millisecondes).
     */
    public void onStep(long timeDelta) {
        // Si le niveau est terminé, on passe au suivant.
        if (nextLevelPending) {
            nextLevelPending = false;
            currentLevel++;
            createAnimated();
        }

        // On regarde s'il est temps de déposer un bonus.
        lastBonusDrop += timeDelta;
        if (lastBonusDrop >= factory.getBonusTemporization()) {
            dropBonus();
            lastBonusDrop = 0;
        }
    }

    /**
     * Fait apparaître aléatoirement un bonus.
     * Cette méthode est appelée régulièrement, avec le délai du niveau en cours
     * entre chaque appel.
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
        if (lastShot + SHOT_TEMPORIZATION < System.currentTimeMillis()) {
            lastShot = System.currentTimeMillis();
            addMoving(factory.createShot(ship.getX() + 8, ship.getY() - 30));
        }
    }

    /**
     * Met à jour le score du joueur lorsqu'un alien est tué.
     * Si c'était le dernier, le joueur passe au niveau suivant, ou gagne la partie
     * s'il s'agissait du dernier niveau.
     *
     * @param alien L'alien qui a été tué.
     */
    public void alienIsDead(IAnimated alien) {
        score.set(score.get() + 1);
        nbRemainingAliens -= 1;
        alien.setDestroyed(true);
        removeAnimated(alien);
        if (nbRemainingAliens == 0) {
            if (currentLevel + 1 < levels.size()) {
                nextLevelPending = true;

            } else {
                endGame("Bravo, vous avez gagné !!");
            }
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
     *
     * @return La position en x du vaisseau du joueur (0 s'il n'existe pas encore).
     */
    public int getPlayerX() {
        return ship != null ? ship.getX() : 0;
    }

    /**
     * Déclenche un tir ennemi depuis un alien.
     *
     * @param x La position initiale du tir en x.
     * @param y La position initiale du tir en y.
     */
    public void alienFireShot(int x, int y) {
        addMoving(factory.createAlienShot(x, y));
    }

    /**
     * Donne l'unique instance de SpaceInvadersGame, en la créant si nécessaire.
     *
     * @param width La largeur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param height La hauteur sur laquelle les objets du jeu peuvent se déplacer
     *        (en pixels).
     * @param spriteStore L'instance de {@link ISpriteStore} permettant de créer les
     *        {@link Sprite} du jeu.
     * @param levels Les fabriques de niveau, dans l'ordre dans lequel les niveaux
     *        sont joués.
     *
     * @return L'unique instance de SpaceInvadersGame.
     */
    public static SpaceInvadersGame getInstance(int width, int height,
                                                ISpriteStore spriteStore, List<IGameElementFactory> levels) {
        if (INSTANCE == null) {
            INSTANCE = new SpaceInvadersGame(width, height, spriteStore, levels);
        }
        return INSTANCE;
    }

}