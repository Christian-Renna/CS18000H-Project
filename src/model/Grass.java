package model;

import java.util.Random;
import sim.Config;

public class Grass {
    private boolean alive;
    public Grass(boolean alive){
        this.alive=alive;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setAlive(boolean newAlive) {
        alive=newAlive;
    }
    public void eat() {
        alive=false;
    }
    public boolean tryRegrow(double weightedNeighbors, Random random) {
        if (alive) {
            return false;
        }
        double probability=Config.GRASS_REGROW_RATE*weightedNeighbors/Config.MAX_GRASS_NEIGHBOR_SCORE;
        if (random.nextDouble()<probability) {
            alive=true;
            return true;
        }
        return false;
    }
}
