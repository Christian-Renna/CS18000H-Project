package model;

import java.util.Random;
import sim.Config;

public abstract class Animal {
    private int row;
    private int col;
    private int age;
    private int cooldown;
    private double energy;
    private final boolean male;
    private boolean alive;
    protected Animal(int row, int col, boolean male, double initialEnergy){
        this.row=row;
        this.col=col;
        this.male=male;
        this.energy=initialEnergy;
        age=0;
        cooldown=0;
        alive=true;
    }
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public int getAge() {
        return age;
    }
    public int getCooldown() {
        return cooldown;
    }
    public double getEnergy() {
        return energy;
    }
    public boolean isMale() {
        return male;
    }
    public boolean isAlive() {
        return alive;
    }
    public void setPosition(int newRow, int newCol) {
        row=newRow;
        col=newCol;
    }
    public void addEnergy(double amount) {
        energy+=amount;
    }
    public double energyCost(){
        return baseEnergyCost()*(1.0 + age/Config.AGE_ENERGY_SCALE);
    }
    public void ageOneTick() {
        energy-= energyCost();
        age++;
        if (cooldown>0) {
            cooldown--;
        }
        if (energy <=0 || age>lifespan()) {
            kill();
        }
    }
    public void kill() {
        alive=false;
    }
        public boolean canBreedWith(Animal other) {
        if (other == null || other == this) {
            return false;
        }
        if (!alive || !other.alive) {
            return false;
        }
        if (getClass() != other.getClass()) {
            return false;
        }
        if (male == other.male) {
            return false;
        }
        if (age < maturityAge() || other.age < other.maturityAge()) {
            return false;
        }
        if (energy <= Config.BREEDING_ENERGY_COST || other.energy <= Config.BREEDING_ENERGY_COST) {
            return false;
        }
        return cooldown==0 && other.cooldown==0;
    }
    public void resetCooldown() {
        cooldown=breedingCooldown();
    }
    public abstract char symbol();
    public abstract int lifespan();
    public abstract int maturityAge();
    public abstract int breedingCooldown();
    protected abstract double baseEnergyCost();
    public abstract boolean eatsGrass();
    public abstract boolean canEat(Animal other);
    public abstract Animal createChild(int row, int col, Random random);
}
