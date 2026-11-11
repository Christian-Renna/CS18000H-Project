package model;

public class Cell {
    private final Grass grass;
    private Animal animal;
    public Cell(boolean grassAlive){
        grass=new Grass(grassAlive);
        animal=null;
    }
    public Grass getGrass() {
        return grass;
    }
    public Animal getAnimal() {
        return animal;
    }
    public void setAnimal(Animal newAnimal) {
        animal=newAnimal;
    }
    public boolean isEmpty() {
        return animal==null;
    }
}
