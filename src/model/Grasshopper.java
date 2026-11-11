package model;

import java.util.Random;
import sim.Config;

public class Grasshopper extends Animal {
    
    public Grasshopper(int row, int col, boolean male) {
        super(row,col,male,Config.GRASSHOPPER_INITIAL_ENERGY);
    }
    @Override
    public char symbol() {
        return Config.GRASSHOPPER_SYMBOL;
    }
    @Override
    public int lifespan() {
        return Config.GRASSHOPPER_LIFESPAN;
    }
    @Override
    public int maturityAge() {
        return Config.GRASSHOPPER_MATURITY_AGE;
    }
    @Override
    public int breedingCooldown() {
        return Config.GRASSHOPPER_BREEDING_COOLDOWN;
    }
    @Override
    protected double baseEnergyCost() {
        return Config.GRASSHOPPER_ENERGY_COST;
    }
    @Override
    public boolean eatsGrass() {
        return true;
    }
    @Override
    public boolean canEat(Animal other) {
        return false;
    }
    @Override
    public Animal createChild(int row, int col, Random random) {
        return new Grasshopper(row,col,random.nextBoolean());
    }
}
