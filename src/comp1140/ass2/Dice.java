package comp1140.ass2;

import java.util.*;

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
//        Map<Character, Integer> resources = new LinkedHashMap<>(){{
//            put('b', 0);
//            put('g', 0);
//            put('l', 0);
//            put('m', 0);
//            put('o', 0);
//            put('w', 0);
//        }};
        int[] resources = new int[]{0,0,0,0,0,0};
        for(int i = 0; i < numOfDice; i++){
            int resource = roll(6);
            resources[resource] += 1;
//            resources.put((Character) resources.keySet().toArray()[resource], resources.get(resources.keySet().toArray()[resource])+1);
        }

        Map<Character, Integer> output = new LinkedHashMap<>(){{
            put('b', resources[0]);
            put('g', resources[1]);
            put('l', resources[2]);
            put('m', resources[3]);
            put('o', resources[4]);
            put('w', resources[5]);
        }};

        StringBuilder sb = new StringBuilder();
        for(char c : output.keySet()){
            for(int i = 0; i < output.get(c); i++){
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
