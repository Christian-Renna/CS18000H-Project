package model;

import java.util.Random;
import sim.Config;

public class Coyote extends Animal {
    public Coyote(int row, int col, boolean male) {
        super(row,col,male,Config.COYOTE_INITIAL_ENERGY);
    }
    @Override
    public char symbol() {
        return Config.COYOTE_SYMBOL;
    }
    @Override
    public int lifespan() {
        return Config.COYOTE_LIFESPAN;
    }
    @Override
    public int maturityAge() {
        return Config.COYOTE_MATURITY_AGE;
    }
    @Override
    public int breedingCooldown() {
        return Config.COYOTE_BREEDING_COOLDOWN;
    }
    @Override
    protected double baseEnergyCost() {
        return Config.COYOTE_ENERGY_COST;
    }
    @Override
    public boolean eatsGrass() {
        return false;
    }
    @Override
    public boolean canEat(Animal other) {
        return other instanceof Chicken || other instanceof Cow;
    }
    @Override
    public Animal createChild(int row, int col, Random random) {
        return new Coyote(row,col,random.nextBoolean());
    }
}
