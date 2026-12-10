/**
 * Le module du jeu Space-Invaders.
 */
module fr.univartois.butinfo.qdev.spaceinvaders {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires fr.univartois.dpprocessor;

    exports fr.univartois.butinfo.qdev.spaceinvaders.controller;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model.animated;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model.decorator;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model.factory;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model.state;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model.strategy;
    exports fr.univartois.butinfo.qdev.spaceinvaders.model;
    exports fr.univartois.butinfo.qdev.spaceinvaders.view;
    exports fr.univartois.butinfo.qdev.spaceinvaders;

    opens fr.univartois.butinfo.qdev.spaceinvaders.controller to javafx.fxml;
}
