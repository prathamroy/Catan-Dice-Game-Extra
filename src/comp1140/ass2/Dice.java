package comp1140.ass2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class Dice {
    private int numOfDice;
    private Random r;

    Dice(int seed, int numOfDice){
        this.numOfDice = numOfDice;
        r = new Random();
    }

    /**
     * Roll and return dice results for resources.
     * @return
     */
    public String rollResources(){
        Map<Character, Integer> resources = new LinkedHashMap<>(){{
            put('b', 0);
            put('g', 0);
            put('l', 0);
            put('m', 0);
            put('o', 0);
            put('w', 0);
        }};
        for(int i = 0; i < numOfDice; i++){
            int resource = roll(6);
            resources.put((Character) resources.keySet().toArray()[resource], resources.get(resources.keySet().toArray()[resource])+1);
        }
        StringBuilder sb = new StringBuilder();
        for(char c : resources.keySet()){
            for(int i = 0; i < resources.get(c); i++){
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     *
     * @param bound
     * @return a random number up to given bound
     */
    public int roll(int bound){
        return r.nextInt(bound);
    }

    /**
     * Set the number of dice to roll with.
     * @param numDice
     */
    public void setNumDice(int numDice) {
        numOfDice = numDice;
    }
}
