package comp1140.ass2.gui;

import javafx.scene.image.Image;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Loader {
    Image knightImage;
    Loader(){
        try {
            loadKnight();
        }catch (FileNotFoundException e){
            System.out.println(e);
        }
    }

    void loadKnight() throws FileNotFoundException {
        FileInputStream knightInput = new FileInputStream("../../../assets/knight.png");
        knightImage = new Image(knightInput);
    }

    Image getKnight(){
        return knightImage;
    }


}
