package model;

import java.util.Random;
import sim.Config;

public class Cow extends Animal {
    public Cow(int row, int col, boolean male) {
        super(row,col,male,Config.COW_INITIAL_ENERGY);
    }
    @Override
    public char symbol() {
        return Config.COW_SYMBOL;
    }
    @Override
    public int lifespan() {
        return Config.COW_LIFESPAN;
    }
    @Override
    public int maturityAge() {
        return Config.COW_MATURITY_AGE;
    }
    @Override
    public int breedingCooldown() {
        return Config.COW_BREEDING_COOLDOWN;
    }
    @Override
    protected double baseEnergyCost() {
        return Config.COW_ENERGY_COST;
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
        return new Cow(row,col,random.nextBoolean());
    }
}
