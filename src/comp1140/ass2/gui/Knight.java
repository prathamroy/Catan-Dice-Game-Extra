package comp1140.ass2.gui;

import javafx.scene.Group;
import javafx.scene.image.ImageView;


public class Knight extends Group {
    private final int id;

    private final boolean isBuilt;

    private final Character type;

    Knight(int id, boolean isBuilt, Character type){
        Loader l = new Loader();
        this.id = id;
        this.isBuilt = isBuilt;
        this.type = type;

        ImageView v = new ImageView(l.getKnight());
    }
}
