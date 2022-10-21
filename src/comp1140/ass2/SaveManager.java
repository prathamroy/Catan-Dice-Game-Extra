package comp1140.ass2;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class SaveManager {
    final static String fileLocation = "save.fob";
    final static File f = new File(fileLocation);

    public static String loadSave(){

        try {
            List<String> strings = Files.readAllLines(f.toPath());
            if(strings.isEmpty()){
                return "W00WXW00X00";
            }
            return strings.get(0);
        } catch (IOException e) {
            return "W00WXW00X00";
        }
    }

    public static void save(GameState g) {
        if (f.exists()) {
            f.delete();
        }
        try{
            f.createNewFile();
            Files.writeString(f.toPath(), g.toString());
        }catch (IOException e){
            System.out.println("Error Saving");
        }
    }

}
