# *Space-Invaders* en JavaFX

Chef de projet : Maxence Beauvais

## Description

Ce projet fournit une implémentation de base du jeu *Space-Invaders* en
*JavaFX*.
Pour pouvoir développer votre propre implémentation de ce projet, vous devez
en créer une **bifurcation** en cliquant sur le bouton `Fork` en haut à droite
de cette page.

Lorsque ce sera fait, vous pourrez inviter les membres de votre groupe en tant
que *Developer* pour vous permettre de travailler ensemble sur ce projet.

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

class SpriteStore implements ISpriteStore {
    - spriteCache : Map<String, Sprite>

    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

' -------------------- '
' Gestion de la partie '
' -------------------- '

class SpaceInvadersGame {
    + {static} SHIP_SPEED : double
    + {static} SHOT_TEMPORIZATION : long
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - factory : IAnimatedFactory
    - ship : IAnimated
    - lastShot : long
    - nbRemainingAliens : int
    - running : boolean
    - life : IntegerProperty
    - score : IntegerProperty
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - controller : ISpaceInvadersController

    + SpaceInvadersGame(width : int, height : int, spriteStore : ISpriteStore, factory : IAnimatedFactory)
    + setController(controller : ISpaceInvadersController) : void
    + getWidth() : int
    + getLeftLimit() : int
    + getRightLimit() : int
    + getHeight() : int
    + getTopLimit() : int
    + getBottomLimit() : int
    + prepare() : void
    + start() : void
    - createAnimated() : void
    - initStatistics() : void
    - spawnAnimated(animated : IAnimated): void
    + moveLeft() : void
    + moveRight() : void
    + stopMoving() : void
    + fireShot() : void
    + getNbRemainingAliens() : int
    + alienIsDead(alien : IAnimated) : void
    + reducePlayerLife() : void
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
    + {abstract} setRotate(double rotate) : void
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
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface IAnimatedFactory {
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} createAlien(x : int, y : int) : IAnimated
    + {abstract} createShip(x : int, y : int) : IAnimated
    + {abstract} createShot(x : int, y : int) : IAnimated
    + {abstract} createAlienShot(x : int, y : int) : IAnimated
}

class AnimatedFactory implements IAnimatedFactory {
    - spriteStore : ISpriteStore
    - game : SpaceInvadersGame
    
    # AnimatedFactory()
    + setSpriteStore(spriteStore : ISpriteStore) : void
    + setGame(game : SpaceInvadersGame) : void
    + createAlien(x : int, y : int) : IAnimated
    + createShip(x : int, y : int) : IAnimated
    + createShot(x : int, y : int) : IAnimated
    + createAlienShot(x : int, y : int) : IAnimated
}

interface ISpaceInvadersController {
    + {abstract} setGame(game : SpaceInvadersGame) : void
    + {abstract} setSpriteStore(spriteStore : ISpriteStore) : void
    + {abstract} prepare(map : GameMap) : void
    + {abstract} bindScore(scoreProperty : IntegerExpression) : void
    + {abstract} bindLife(lifeProperty : IntegerExpression) : void
    + {abstract} addAnimated(movable : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation {
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - previousTimestamp : long

    + GameAnimation(movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start(): void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

SpaceInvadersGame o-- "1" ISpriteStore
SpaceInvadersGame *-- "1" IAnimatedFactory
SpaceInvadersGame o-- "*" IAnimated
SpaceInvadersGame *-- "1" GameAnimation
SpaceInvadersGame *-- "1" ISpaceInvadersController

IAnimatedFactory o-- "1" ISpriteStore
IAnimatedFactory *-- "1" SpaceInvadersGame
IAnimatedFactory --> IAnimated : << crée >>

GameAnimation o-- "*" IAnimated

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

abstract class AbstractAnimated implements IAnimated {
    # game : SpaceInvadersGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # rotated : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
    + getWidth() : int
    + getHeight() : int
    + setX(xPosition : double) : void
    + getX() : int
    + xProperty() : DoubleProperty
    + setY(yPosition : double) : void
    + getY() : int
    + yProperty() : DoubleProperty
    + setRotate(double rotate) : void
    + getRotate() : double
    + rotateProperty() : DoubleProperty
    + setHorizontalSpeed(speed : double) : void
    + getHorizontalSpeed() : double
    + setVerticalSpeed(speed : double) : void
    + getVerticalSpeed() : double
    + setSprite(sprite : Sprite) : void
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + imageProperty() : ObjectProperty<Image>
    + setDestroyed(destroyed : boolean) : void
    + isDestroyed() : boolean
    + destroyedProperty() : BooleanProperty
    + onCreation() : void
    + onSpawn() : void
    + onStep(delta : long) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onDespawn() : void
    + onDestruction() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

AbstractAnimated o-- "1" SpaceInvadersGame
AbstractAnimated o-- "1" Sprite

' ----------------------'
' Gestion des vaisseaux '
' ----------------------'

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

class VaisseauJoueur extends AbstractAnimated  {
    
    + VaisseauJoueur (game : SpaceInvadersGame, xPosition : double, yPosition : double, sprite : Sprite)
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

AnimatedFactory ..> VaisseauAlien : << crée >>
AnimatedFactory ..> VaisseauJoueur : << crée >>
AnimatedFactory ..> Tir : << crée >>

' ------------------------------------------------- '
' Stratégies de déplacement et de tir des aliens (TP4) '
' ------------------------------------------------- '

interface IMovementStrategy {
    + {abstract} computeStep(alien : VaisseauAlien, delta : long) : boolean
}

class BasicMovementStrategy implements IMovementStrategy {
    + computeStep(alien : VaisseauAlien, delta : long) : boolean
}

class SmartMovementStrategy implements IMovementStrategy {
    + computeStep(alien : VaisseauAlien, delta : long) : boolean
}

class RandomMovementStrategy implements IMovementStrategy {
    - random : Random
    + computeStep(alien : VaisseauAlien, delta : long) : boolean
}

interface IShootStrategy {
    + {abstract} tryToShoot(alien : VaisseauAlien, delta : long) : void
}

class BasicShootStrategy implements IShootStrategy {
    + tryToShoot(alien : VaisseauAlien, delta : long) : void
}

class RandomShootStrategy implements IShootStrategy {
    - random : Random
    + tryToShoot(alien : VaisseauAlien, delta : long) : void
}

class SmartShootStrategy implements IShootStrategy {
    - {static} TOLERANCE : int
    - {static} COOLDOWN : long
    - sinceLastShot : long
    + tryToShoot(alien : VaisseauAlien, delta : long) : void
}

abstract class AbstractCompositeMovementStrategy implements IMovementStrategy {
    # strategies : List<IMovementStrategy>
    + computeStep(alien : VaisseauAlien, delta : long) : boolean
    # {abstract} selectStrategy(alien : VaisseauAlien) : IMovementStrategy
    # afterStep(alien : VaisseauAlien, moved : boolean) : void
}

class RandomCompositeMovementStrategy extends AbstractCompositeMovementStrategy {
    - random : Random
    - current : int
}

class HalfScreenCompositeMovementStrategy extends AbstractCompositeMovementStrategy
class RemainingAliensCompositeMovementStrategy extends AbstractCompositeMovementStrategy {
    - threshold : int
}

AbstractCompositeMovementStrategy o-- "1..*" IMovementStrategy

VaisseauAlien o-- "1" IMovementStrategy
VaisseauAlien o-- "1" IShootStrategy
IMovementStrategy ..> VaisseauAlien : << déplace >>
IShootStrategy ..> VaisseauAlien : << fait tirer >>

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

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
    + prepare(map : GameMap) : void
    - createBackground(map : GameMap) : void
    + bindScore(scoreProperty : IntegerExpression) : void
    + bindLife(lifeProperty : IntegerExpression) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}

SpaceInvadersController *-- "1" SpaceInvadersGame
SpaceInvadersController o-- "1" ISpriteStore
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
| ------------------------------------------ |-------------------|------------|------------------------------------|
| Variantes de déplacement pour les aliens   | Stratégie         | Oui        | Lucas Vanstraceele, Kévin Dubreucq |
| Variantes de tir pour les aliens           | Stratégie                  | Oui        | Maxence Beauvais, Thomas Barloy    |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Gestion des points de vie des aliens       |                        |            |                                               |
| Gestion des points de vie du joueur        |                        |            |                                               |
| Gestion de l'invulnérabilité               |                        |            |                                               |
| Implémentation de la vulnérabilité         |                        |            |                                               |
| Implémentation de l'invulnérabilité        |                        |            |                                               |
| Gestion des bonus                          |                        |            |                                               |
| Implémentation du bonus de vie             |                        |            |                                               |
| Implémentation du bonus d'invulnérabilité  |                        |            |                                               |
| Gestion des murs de protection             |                        |            |                                               |
| Implémentation des dégradations des murs   |                        |            |                                               |

### Jalon n°4 - TP n°6

| Fonctionnalité                                         | Patron de Conception ? | Terminée ? | Auteur(s)          |
| ------------------------------------------------------ | ---------------------- | ---------- |--------------------|
| Définition d'un seul `SpriteStore`                     | Singleton              | Oui        | Maxence Beauvais   |
| Définition d'une seule instance quand c'est possible   |                        |            |                    |
| Implémentation du déplacement des aliens en escadrille |                        |            |                    |
| Implémentation du changement de déplacement des aliens | Composite              | Oui        | Lucas Vanstraceele |
| Implémentation du changement de tir des aliens         |                        |            |                    |
| Implémentation des différents niveau du jeu            |                        |            |                    |

### Jalon n°5 - TP n°7

| Fonctionnalité                             | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------- | --------------------------------------------- |
| Correction des avertissements              |            |                                               |
| Correction des défauts sur *SonarQube*     |            |                                               |
| Rangement des classes en paquetages        |            |                                               |
| Modularisation du projet                   |            |                                               |
