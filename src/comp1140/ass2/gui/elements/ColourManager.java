package comp1140.ass2.gui.elements;

import javafx.scene.paint.Paint;

public class ColourManager {
    final static Paint whiteColour = Paint.valueOf("WHITE");
    final static Paint wColour = Paint.valueOf("BLUE");
    final static Paint xColour = Paint.valueOf("RED");

    static Paint colourFromName(Character name){
        if(name == 'W'){
            return wColour;
        }else if(name == 'X'){
            return xColour;
        }
        return whiteColour;
    }
}
