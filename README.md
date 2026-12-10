# *Space-Invaders* en JavaFX

Chef de projet : Maxence Beauvais

Membres de l'équipe : Maxence Beauvais, Thomas Barloy, Kévin Dubreucq,
Lucas Vanstraceele

## Description

Ce projet est une implémentation du jeu *Space-Invaders* en *JavaFX*, réalisée
dans le cadre de la ressource R3.04 (Qualité de développement) du BUT
Informatique.
Il met en œuvre plusieurs patrons de conception (*Stratégie*, *Composite*,
*Décorateur*, *État*, *Patron de méthode*, *Singleton*, *Fabrique abstraite*).

Le jeu propose trois niveaux de difficulté croissante, une escadrille d'aliens
qui se déplace en bloc, des murs de protection qui se dégradent, des points de
vie pour le joueur et les aliens, ainsi que des bonus (vie supplémentaire et
invulnérabilité temporaire).

### Commandes

| Touche            | Action                 |
| ----------------- | ---------------------- |
| N'importe laquelle | Démarrer la partie    |
| `←` / `→`         | Déplacer le vaisseau   |
| `Espace`          | Tirer                  |

## Compilation et exécution

Le projet utilise *Gradle* (Java 25, JavaFX 25) et est organisé en module Java
(`fr.univartois.butinfo.qdev.spaceinvaders`).

```bash
# Lancer le jeu
./gradlew run

# Générer une image d'exécution autonome (dans build/image)
./gradlew jlink

# Générer un installateur pour le système courant (dans build/jpackage)
./gradlew jpackage
```

Sous Windows, remplacez `./gradlew` par `gradlew.bat`.

## Organisation des paquetages

| Paquetage                                         | Contenu                                                      |
| ------------------------------------------------- | ------------------------------------------------------------ |
| `fr.univartois.butinfo.qdev.spaceinvaders`        | Point d'entrée de l'application (`SpaceInvadersApplication`) |
| `...spaceinvaders.controller`                     | Contrôleur JavaFX                                            |
| `...spaceinvaders.view`                           | Gestion des sprites                                          |
| `...spaceinvaders.model`                          | Logique de la partie et interfaces principales               |
| `...spaceinvaders.model.animated`                 | Éléments animés (vaisseaux, tirs, murs, bonus, escadrille)   |
| `...spaceinvaders.model.decorator`                | Décorateurs des éléments animés (points de vie)              |
| `...spaceinvaders.model.factory`                  | Fabriques des différents niveaux                             |
| `...spaceinvaders.model.state`                    | États du vaisseau du joueur et des murs                      |
| `...spaceinvaders.model.strategy`                 | Stratégies de déplacement et de tir des aliens               |

## Consignes

Vous pouvez retrouver ci-dessous les liens vers les sujets de TP vous guidant
dans le développement de votre projet :

- [Lancement du projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP03)
- [Des patrons de conception dans *Space-Invaders* (1)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP04)
- [Des patrons de conception dans *Space-Invaders* (2)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP05)
- [Des patrons de conception dans *Space-Invaders* (3)](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP06)
- [Bonnes pratiques de la POO dans le projet *Space-Invaders*](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/tp/TP07)

## Diagramme de classes

```plantuml
hide empty members

' --------------------------------------- '
' Gestion des images du jeu (les sprites) '
' --------------------------------------- '

package view {

abstract class Sprite {
    - imageProperty : ObjectBinding<Image>

    # Sprite(imageProperty : ObjectBinding<Image>)
    + getWidth() : int
    + getHeight() : int
    + imageProperty() : ObjectBinding<Image>
    + {abstract} destroy() : void
}

class StaticSprite extends Sprite {
    - StaticSprite(imageProperty : ObjectBinding<Image>)
    + {static} newInstance(image : Image) : Sprite
    + destroy() : void
}

class AnimatedSprite extends Sprite {
    - timeline : Timeline

    - AnimatedSprite(imageProperty : ObjectBinding<Image>, timeline : Timeline)
    + {static} newInstance(images : ObservableList<Image>, frameRate : int) : Sprite
    + destroy() : void
}

interface ISpriteStore {
    + {static} DEFAULT_SPRITE_SIZE : int
    + {static} DEFAULT_FRAME_RATE : int

    + {abstract} getSprite(identifier : String) : Sprite
    + getSprite(identifiers : String[]) : Sprite
    + getSprite(frameRate : int, identifiers : String[]) : Sprite
    + getSprite(identifiers : List<String>) : Sprite
    + {abstract} getSprite(frameRate : int, identifiers : List<String>) : Sprite
    + getSpriteSize() : int
}

class SpriteStore <<Singleton>> implements ISpriteStore {
    - {static} INSTANCE : SpriteStore
    - spriteCache : Map<String, Sprite>

    - SpriteStore()
    + {static} getInstance() : SpriteStore
    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

}

' -------------------- '
' Gestion de la partie '
' -------------------- '

package model {

class SpaceInvadersGame <<Singleton>> {
    - {static} INSTANCE : SpaceInvadersGame
    - {static} SHIP_SPEED : double
    - {static} SHOT_TEMPORIZATION : long
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - levels : List<IGameElementFactory>
    - currentLevel : int
    - factory : IGameElementFactory
    - nextLevelPending : boolean
    - ship : IAnimated
    - lastBonusDrop : long
    - lastShot : long
    - nbRemainingAliens : int
    - life : IntegerProperty
    - score : IntegerProperty
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - controller : ISpaceInvadersController
    - random : Random
    - running : boolean

    - SpaceInvadersGame(width : int, height : int, spriteStore : ISpriteStore, levels : List<IGameElementFactory>)
    + {static} getInstance(width : int, height : int, spriteStore : ISpriteStore, levels : List<IGameElementFactory>) : SpaceInvadersGame
    + setController(controller : ISpaceInvadersController) : void
    + getWidth() : int
    + getLeftLimit() : int
    + getRightLimit() : int
    + getHeight() : int
    + getTopLimit() : int
    + getBottomLimit() : int
    + getNbRemainingAliens() : int
    + prepare() : void
    + start() : void
    - createAnimated() : void
    - createSquadron() : void
    - createWalls() : void
    - initStatistics() : void
    + onStep(timeDelta : long) : void
    - dropBonus() : void
    + moveLeft() : void
    + moveRight() : void
    + stopMoving() : void
    + fireShot() : void
    + alienIsDead(alien : IAnimated) : void
    + addPlayerLife() : void
    + lifeProperty() : IntegerProperty
    + playerIsDead() : void
    + alienReachedPlanet() : void
    - endGame(message : String) : void
    + getPlayerX() : int
    + alienFireShot(x : int, y : int) : void
    + addMoving(object : IAnimated) : void
    + addAnimated(object : IAnimated) : void
    + removeAnimated(object : IAnimated) : void
    - clearAnimated() : void
}

interface IAnimated {
    + {abstract} getWidth() : int
    + {abstract} getHeight() : int
    + {abstract} setX(xPosition : double) : void
    + {abstract} getX() : int
    + {abstract} xProperty() : DoubleProperty
    + {abstract} setY(yPosition : double) : void
    + {abstract} getY() : int
    + {abstract} yProperty() : DoubleProperty
    + {abstract} setRotate(rotate : double) : void
    + {abstract} getRotate() : double
    + {abstract} rotateProperty() : DoubleProperty
    + {abstract} setHorizontalSpeed(speed : double) : void
    + {abstract} getHorizontalSpeed() : double
    + {abstract} setVerticalSpeed(speed : double) : void
    + {abstract} getVerticalSpeed() : double
    + {abstract} setSprite(sprite : Sprite) : void
    + {abstract} getSprite() : Sprite
    + {abstract} spriteProperty() : ObjectProperty<Sprite>
    + {abstract} imageProperty() : ObjectProperty<Image>
    + {abstract} setDestroyed(destroyed : boolean) : void
    + {abstract} isDestroyed() : boolean
    + {abstract} destroyedProperty() : BooleanProperty
    + {abstract} onCreation() : void
    + {abstract} onSpawn() : void
    + {abstract} onStep(timeDelta : long) : boolean
    + {abstract} isCollidingWith(other : IAnimated) : boolean
    + {abstract} onCollisionWith(other : IAnimated) : void
    + {abstract} isAlien() : boolean
    + {abstract} isTir() : boolean
    + {abstract} isVaisseau() : boolean
    + {abstract} isMur() : boolean
    + {abstract} isVulnerable() : boolean
    + {abstract} onHit() : void
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface ISpaceInvadersController {
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} prepare() : void
    + {abstract} bindScore(scoreProperty : IntegerProperty) : void
    + {abstract} bindLife(lifeProperty : IntegerProperty) : void
    + {abstract} addAnimated(animated : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation extends AnimationTimer {
    - game : SpaceInvadersGame
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - previousTimestamp : long

    + GameAnimation(game : SpaceInvadersGame, movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start() : void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

interface IAnimatedFactory {
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} createAlien(x : int, y : int) : IAnimated
    + {abstract} createShip(x : int, y : int) : IAnimated
    + {abstract} createShot(x : int, y : int) : IAnimated
    + {abstract} createAlienShot(x : int, y : int) : IAnimated
    + {abstract} createBonus(x : int, y : int) : IAnimated
    + {abstract} createWall(x : int, y : int) : IAnimated
    + {abstract} createSquadronAlien(x : int, y : int) : IAnimated
}

class AnimatedFactory implements IAnimatedFactory {
    - {static} ALIEN_LIFE : int
    - random : Random
    - spriteStore : ISpriteStore
    - game : SpaceInvadersGame

    + AnimatedFactory()
}

}

SpaceInvadersGame o-- "1" ISpriteStore
SpaceInvadersGame o-- "1..*" IGameElementFactory : levels
SpaceInvadersGame o-- "*" IAnimated
SpaceInvadersGame *-- "1" GameAnimation
SpaceInvadersGame o-- "1" ISpaceInvadersController

GameAnimation o-- "1" SpaceInvadersGame
GameAnimation o-- "*" IAnimated

' --------------------------------------------- '
' Fabriques des niveaux (Fabrique abstraite)    '
' --------------------------------------------- '

package model.factory {

interface IGameElementFactory {
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} createAlien(x : int, y : int) : IAnimated
    + {abstract} createShip(x : int, y : int) : IAnimated
    + {abstract} createShot(x : int, y : int) : IAnimated
    + {abstract} createAlienShot(x : int, y : int) : IAnimated
    + {abstract} createBonus(x : int, y : int) : IAnimated
    + {abstract} createWall(x : int, y : int) : IAnimated
    + {abstract} createSquadronAlien(x : int, y : int) : IAnimated
    + {abstract} getSquadronRows() : int
    + {abstract} getSquadronColumns() : int
    + {abstract} getBonusTemporization() : long
}

abstract class AbstractGameElementFactory implements IGameElementFactory {
    - random : Random
    - spriteStore : ISpriteStore
    - game : SpaceInvadersGame

    # AbstractGameElementFactory()
    # AbstractGameElementFactory(random : Random)
    # {abstract} createMovementStrategy() : IMovementStrategy
    # {abstract} createShootStrategy() : IShootStrategy
    # {abstract} getAlienLife() : int
    # getLifeBonusProbability() : double
    + setSpriteStore(spriteStore : ISpriteStore) : void
    + setGame(game : SpaceInvadersGame) : void
    + createAlien(x : int, y : int) : IAnimated
    + createSquadronAlien(x : int, y : int) : IAnimated
    + createShip(x : int, y : int) : IAnimated
    + createShot(x : int, y : int) : IAnimated
    + createAlienShot(x : int, y : int) : IAnimated
    + createBonus(x : int, y : int) : IAnimated
    + createWall(x : int, y : int) : IAnimated
    # getGame() : SpaceInvadersGame
    - buildAlien(x : int, y : int, movementStrategy : IMovementStrategy) : IAnimated
    - sprite(name : String) : Sprite
    - checkReady() : void
}

class Level1Factory extends AbstractGameElementFactory {
    ' Escadrille 2x4, aliens à 1 PV,
    ' déplacement et tir basiques
}

class Level2Factory extends AbstractGameElementFactory {
    ' Escadrille 3x5, aliens à 2 PV,
    ' composites "moitié d'écran" et "tir aléatoire"
}

class Level3Factory extends AbstractGameElementFactory {
    ' Escadrille 3x6, aliens à 3 PV,
    ' composites "aliens restants" et "moitié d'écran"
}

}

IGameElementFactory o-- "1" ISpriteStore
IGameElementFactory o-- "1" SpaceInvadersGame
IGameElementFactory ..> IAnimated : << crée >>

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

package model.animated {

abstract class AbstractAnimated implements IAnimated {
    # game : SpaceInvadersGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # rotate : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onStep(delta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + isMur() : boolean
    + isVulnerable() : boolean
    + onHit() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

class VaisseauAlien extends AbstractAnimated {
    - movementStrategy : IMovementStrategy
    - shootStrategy : IShootStrategy

    + VaisseauAlien(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + VaisseauAlien(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite, movementStrategy : IMovementStrategy, shootStrategy : IShootStrategy)
    + getGame() : SpaceInvadersGame
    + onStep(delta : long) : boolean
    + onCollisionWith(other : IAnimated) : void
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

class VaisseauJoueur extends AbstractAnimated {
    - spriteNormal : Sprite
    - spriteInvulnerable : Sprite
    - etat : IEtatVaisseau

    + VaisseauJoueur(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite, spriteInvulnerable : Sprite)
    + devenirInvulnerable(duree : long) : void
    + devenirVulnerable() : void
    + isVulnerable() : boolean
    + onHit() : void
    + onStep(delta : long) : boolean
    + onCollisionWith(other : IAnimated) : void
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

class Tir extends AbstractAnimated {
    - {static} VITESSE_VERTICAL_TIR : int
    - fromAlien : boolean

    + Tir(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite, fromAlien : boolean)
    + isFromAlien() : boolean
    + onStep(delta : long) : boolean
    + onCollisionWith(other : IAnimated) : void
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

class Mur extends AbstractAnimated {
    - etat : IEtatMur

    + Mur(game : SpaceInvadersGame, xPosition : double, yPosition : double, etatInitial : IEtatMur)
    + setEtat(etat : IEtatMur) : void
    + detruire() : void
    + onHit() : void
    + onCollisionWith(other : IAnimated) : void
    + isMur() : boolean
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

class AlienUnit extends AbstractAnimated {
    - aliens : List<IAnimated>
    - lastHitAlien : IAnimated
    - descentTimeLeft : long

    + AlienUnit(game : SpaceInvadersGame, x : double, y : double, sprite : Sprite)
    + addAlien(alien : IAnimated) : void
    + onStep(timeDelta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onCollisionWith(other : IAnimated) : void
    + onDespawn() : void
    + onDestruction() : void
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

abstract class AbstractBonus extends AbstractAnimated {
    - {static} VITESSE_CHUTE : double

    # AbstractBonus(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    # {abstract} apply(vaisseau : IAnimated) : void
    + onStep(delta : long) : boolean
    + onCollisionWith(other : IAnimated) : void
    + isAlien() : boolean
    + isTir() : boolean
    + isVaisseau() : boolean
}

class BonusVie extends AbstractBonus {
    + BonusVie(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    # apply(vaisseau : IAnimated) : void
}

class BonusInvulnerabilite extends AbstractBonus {
    - {static} DUREE : long

    + BonusInvulnerabilite(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    # apply(vaisseau : IAnimated) : void
}

}

AbstractAnimated o-- "1" SpaceInvadersGame
AbstractAnimated o-- "1" Sprite
AlienUnit o-- "*" IAnimated : aliens

AbstractGameElementFactory ..> VaisseauAlien : << crée >>
AbstractGameElementFactory ..> VaisseauJoueur : << crée >>
AbstractGameElementFactory ..> Tir : << crée >>
AbstractGameElementFactory ..> Mur : << crée >>
AbstractGameElementFactory ..> BonusVie : << crée >>
AbstractGameElementFactory ..> BonusInvulnerabilite : << crée >>
AbstractGameElementFactory ..> LifeDecorator : << crée >>

' ------------------------------------- '
' Points de vie (Décorateur)            '
' ------------------------------------- '

package model.decorator {

abstract class AbstractAnimatedDecorator implements IAnimated {
    # decorated : IAnimated

    # AbstractAnimatedDecorator(decorated : IAnimated)
    + onHit() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

class LifeDecorator extends AbstractAnimatedDecorator {
    - life : IntegerProperty
    - onDeath : Runnable

    + LifeDecorator(decorated : IAnimated, initialLife : int, onDeath : Runnable)
    + LifeDecorator(decorated : IAnimated, life : IntegerProperty, onDeath : Runnable)
    + lifeProperty() : IntegerProperty
    + onHit() : void
}

}

AbstractAnimatedDecorator o-- "1" IAnimated : decorated

' ------------------------------------------ '
' États du vaisseau et des murs (État)       '
' ------------------------------------------ '

package model.state {

interface IEtatVaisseau {
    + {abstract} isVulnerable() : boolean
    + {abstract} onHit(vaisseau : VaisseauJoueur) : void
    + {abstract} onStep(vaisseau : VaisseauJoueur, delta : long) : void
}

class EtatVulnerable implements IEtatVaisseau {
    - {static} DUREE_INVULNERABILITE : long
}

class EtatInvulnerable implements IEtatVaisseau {
    - duree : long
    - ecoule : long

    + EtatInvulnerable(duree : long)
}

interface IEtatMur {
    + {abstract} getSprite() : Sprite
    + {abstract} onHit(mur : Mur) : void
}

class MurIntact implements IEtatMur {
    - spriteStore : ISpriteStore
    + MurIntact(spriteStore : ISpriteStore)
}

class MurFissure implements IEtatMur {
    - spriteStore : ISpriteStore
    + MurFissure(spriteStore : ISpriteStore)
}

class MurDelabre implements IEtatMur {
    - spriteStore : ISpriteStore
    + MurDelabre(spriteStore : ISpriteStore)
}

MurIntact ..> MurFissure : << devient >>
MurFissure ..> MurDelabre : << devient >>

}

VaisseauJoueur o-- "1" IEtatVaisseau
Mur o-- "1" IEtatMur

' ---------------------------------------------- '
' Stratégies de déplacement et de tir des aliens '
' ---------------------------------------------- '

package model.strategy {

interface IMovementStrategy {
    + {abstract} computeStep(alien : VaisseauAlien, delta : long) : boolean
}

class BasicMovementStrategy implements IMovementStrategy
class SmartMovementStrategy implements IMovementStrategy
class RandomMovementStrategy implements IMovementStrategy {
    - random : Random
}
class SquadronMovementStrategy implements IMovementStrategy

abstract class AbstractCompositeMovementStrategy implements IMovementStrategy {
    # strategies : List<IMovementStrategy>

    # AbstractCompositeMovementStrategy(strategies : IMovementStrategy...)
    + computeStep(alien : VaisseauAlien, delta : long) : boolean
    # {abstract} selectStrategy(alien : VaisseauAlien) : IMovementStrategy
    # afterStep(alien : VaisseauAlien, moved : boolean) : void
}

class RandomCompositeMovementStrategy extends AbstractCompositeMovementStrategy {
    - random : Random
    - current : int
}

class HalfScreenCompositeMovementStrategy extends AbstractCompositeMovementStrategy {
    + HalfScreenCompositeMovementStrategy(left : IMovementStrategy, right : IMovementStrategy)
}

class RemainingAliensCompositeMovementStrategy extends AbstractCompositeMovementStrategy {
    - threshold : int
    + RemainingAliensCompositeMovementStrategy(threshold : int, many : IMovementStrategy, few : IMovementStrategy)
}

interface IShootStrategy {
    + {abstract} tryToShoot(alien : VaisseauAlien, delta : long) : void
}

class BasicShootStrategy implements IShootStrategy
class RandomShootStrategy implements IShootStrategy {
    - random : Random
}
class SmartShootStrategy implements IShootStrategy {
    - {static} TOLERANCE : int
    - {static} COOLDOWN : long
    - sinceLastShot : long
}

class ShootStrategy implements IShootStrategy {
    - strategies : List<IShootStrategy>
    - currentStrategy : IShootStrategy
    - previousHorizontalSpeed : double

    + ShootStrategy(strategies : List<IShootStrategy>)
    - pickRandomStrategy() : IShootStrategy
}

class RandomCompositeShootStrategy implements IShootStrategy {
    - strategies : List<IShootStrategy>
    - random : Random
    - currentStrategy : IShootStrategy
    - delayMillis : long
    - elapsedTime : long

    + RandomCompositeShootStrategy(delayMillis : long, initialStrategies : IShootStrategy...)
    + addStrategy(strategy : IShootStrategy) : void
}

class ScreenHalfCompositeShootStrategy implements IShootStrategy {
    - leftHalfStrategy : IShootStrategy
    - rightHalfStrategy : IShootStrategy

    + ScreenHalfCompositeShootStrategy(leftHalfStrategy : IShootStrategy, rightHalfStrategy : IShootStrategy)
}

AbstractCompositeMovementStrategy o-- "1..*" IMovementStrategy
ShootStrategy o-- "1..*" IShootStrategy
RandomCompositeShootStrategy o-- "1..*" IShootStrategy
ScreenHalfCompositeShootStrategy o-- "2" IShootStrategy

}

VaisseauAlien o-- "1" IMovementStrategy
VaisseauAlien o-- "1" IShootStrategy
IMovementStrategy ..> VaisseauAlien : << déplace >>
IShootStrategy ..> VaisseauAlien : << fait tirer >>
AbstractGameElementFactory ..> IMovementStrategy : << crée >>
AbstractGameElementFactory ..> IShootStrategy : << crée >>

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

package controller {

class SpaceInvadersController implements ISpaceInvadersController {
    - game : SpaceInvadersGame
    - spriteStore : ISpriteStore
    - stage : Stage
    - backgroundPane : GridPane
    - animatedPane : Pane
    - message : Label
    - score : Label
    - life : Label
    - started : boolean

    + setGame(game : SpaceInvadersGame) : void
    + setStage(stage : Stage) : void
    - addKeyListeners() : void
    + setSpriteStore(spriteStore : ISpriteStore) : void
    + prepare() : void
    - createBackground() : void
    + bindScore(scoreProperty : IntegerProperty) : void
    + bindLife(lifeProperty : IntegerProperty) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}

}

SpaceInvadersController o-- "1" SpaceInvadersGame
SpaceInvadersController o-- "1" ISpriteStore

' ------------------------ '
' Point d'entrée           '
' ------------------------ '

class SpaceInvadersApplication extends Application {
    - {static} GAME_WIDTH : int
    - {static} GAME_HEIGHT : int
    - {static} SPRITE_STORE : SpriteStore
    - {static} LEVELS : List<IGameElementFactory>

    + start(stage : Stage) : void
}

SpaceInvadersApplication ..> SpaceInvadersGame : << crée >>
SpaceInvadersApplication ..> SpaceInvadersController : << configure >>
SpaceInvadersApplication ..> Level1Factory : << crée >>
SpaceInvadersApplication ..> Level2Factory : << crée >>
SpaceInvadersApplication ..> Level3Factory : << crée >>
```

## Tâches réalisées

### Jalon n°1 - TP n°3

| Fonctionnalité                             | Terminée ? | Auteur(s)                         |
| ------------------------------------------ |------------|-----------------------------------|
| Représentation d'un tir                    | Oui        | Kevin Dubreucq                    |
| Représentation du vaisseau du joueur       | Oui        | Maxence Beauvais                  |
| Représentation d'un vaisseau alien         | Oui        | Thomas Barloy                     |
| Gestion des collisions spécifiques         | Oui        | Kevin Dubreucq                    |
| Création des différents éléments du jeu    | Oui        | Lucas Vanstraceele                |
| Intégration des vaisseaux dans la partie   | Oui        | Maxence Beauvais                  |
| Gestion du tir allié                       | Oui        | Lucas Vanstraceele                |
| Gestion de la fin de partie                | Oui        | Lucas Vanstraceele, Thomas Barloy |

### Jalon n°2 - TP n°4

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                          |
| ------------------------------------------ |------------------------|------------|------------------------------------|
| Variantes de déplacement pour les aliens   | Stratégie              | Oui        | Lucas Vanstraceele, Kévin Dubreucq |
| Variantes de tir pour les aliens           | Stratégie              | Oui        | Maxence Beauvais, Thomas Barloy    |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Gestion des points de vie des aliens       | Décorateur             | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Gestion des points de vie du joueur        | Décorateur             | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Gestion de l'invulnérabilité               | État                   | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Implémentation de la vulnérabilité         | État                   | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Implémentation de l'invulnérabilité        | État                   | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Gestion des bonus                          | Patron de méthode      | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Implémentation du bonus de vie             | Patron de méthode      | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Implémentation du bonus d'invulnérabilité  | Patron de méthode      | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Gestion des murs de protection             | État                   | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |
| Implémentation des dégradations des murs   | État                   | Oui        | Maxence Beauvais, Thomas Barloy, Kévin Dubreucq, Lucas Vanstraceele |

### Jalon n°4 - TP n°6

| Fonctionnalité                                         | Patron de Conception ? | Terminée ? | Auteur(s)          |
| ------------------------------------------------------ |------------------------|------------|--------------------|
| Définition d'un seul `SpriteStore`                     | Singleton              | Oui        | Maxence Beauvais   |
| Définition d'une seule instance quand c'est possible   | Singleton              | Oui        | Maxence Beauvais   |
| Implémentation du déplacement des aliens en escadrille | Composite              | Oui        | Thomas Barloy      |
| Implémentation du changement de déplacement des aliens | Composite              | Oui        | Lucas Vanstraceele |
| Implémentation du changement de tir des aliens         | Composite              | Oui        | Kévin Dubreucq     |
| Implémentation des différents niveaux du jeu           | Fabrique abstraite     | Oui        | Maxence Beauvais   |

### Jalon n°5 - TP n°7

| Fonctionnalité                             | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------- | --------------------------------------------- |
| Correction des avertissements              | Oui        | Thomas Barloy                                 |
| Correction des défauts sur *SonarQube*     | Oui        | Thomas Barloy                                 |
| Rangement des classes en paquetages        | Oui        |                                               |
| Modularisation du projet                   | Oui        | Lucas Vanstraceele                            |
