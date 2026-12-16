package model;

import java.util.Random;
import sim.Config;

public class Chicken extends Animal {
    public Chicken(int row, int col, boolean male){
        super(row, col, male, Config.CHICKEN_INITIAL_ENERGY);
    }
    @Override
    public char symbol() {
        return Config.CHICKEN_SYMBOL;
    }
    @Override
    public int lifespan() {
        return Config.CHICKEN_LIFESPAN;
    }
    @Override
    public int maturityAge() {
        return Config.CHICKEN_MATURITY_AGE;
    }
    @Override
    public int breedingCooldown() {
        return Config.CHICKEN_BREEDING_COOLDOWN;
    }
    @Override
    protected double baseEnergyCost() {
        return Config.CHICKEN_ENERGY_COST;
    }
    @Override
    public boolean eatsGrass() {
        return true;
    }
    @Override
    public boolean canEat(Animal other) {
        return other instanceof Grasshopper;
    }
    @Override
    public Animal createChild(int row, int col, Random random) {
        return new Chicken(row,col,random.nextBoolean());
    }
}
