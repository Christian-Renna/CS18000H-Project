package sim;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.Animal;
import model.Cell;
import model.Chicken;
import model.Cow;
import model.Coyote;
import model.Grasshopper;
import model.Grid;

public class World {
    private final Random random;
    private final Grid grid;
    private final List<Animal> animals;
    private final StatsCollector stats;
    private int tick;

    public World(long seed){
        random=new Random(seed);
        grid=new Grid(Config.ROWS,Config.COLS,random);
        animals=new ArrayList<>();
        stats=new StatsCollector();
        tick=0;
        initializeAnimals();
    }
    public World(long seed, String[][] map){
        random=new Random(seed);
        grid=new Grid(map);
        animals=new ArrayList<>();
        stats=new StatsCollector();
        tick=0;
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                addAnimalBySymbol(r,c,map[r][c].charAt(1));
            }
        }
    }
    public Grid getGrid() {
        return grid;
    }
    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }
    public int getTick() {
        return tick;
    }
    public int[] getCounts() {
        return stats.counts(grid,animals);
    }
    public String populationCounts() {
        return stats.record(tick,grid,animals);
    }
    private void shufflePositions(List<int[]> positions) {
        for (int i=positions.size()-1;i>0;i--) {
            int j=random.nextInt(i+1);
            int[] temp=positions.get(i);
            positions.set(i,positions.get(j));
            positions.set(j,temp);
        }
    }
    private void shuffleAnimals(List<Animal> order) {
        for (int i=order.size()-1;i>0;i--) {
            int j=random.nextInt(i+1);
            Animal temp=order.get(i);
            order.set(i,order.get(j));
            order.set(j,temp);
        }
    }
    private void initializeAnimals() {
        List<int[]> positions=new ArrayList<>();
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                positions.add(new int[]{r,c});
            }
        }
        shufflePositions(positions);
        int total=Config.INITIAL_GRASSHOPPERS+Config.INITIAL_CHICKENS+
                Config.INITIAL_COWS+Config.INITIAL_COYOTES;
        if (total>positions.size()) {
            throw new IllegalArgumentException("Too many starting animals");
        }
        int index=0;
        for (int i=0;i<Config.INITIAL_GRASSHOPPERS;i++) {
            int[] pos=positions.get(index++);
            addAnimal(new Grasshopper(pos[0],pos[1],random.nextBoolean()));
        }
        for (int i=0;i<Config.INITIAL_CHICKENS;i++) {
            int[] pos=positions.get(index++);
            addAnimal(new Chicken(pos[0],pos[1],random.nextBoolean()));
        }
        for (int i=0;i<Config.INITIAL_COWS;i++) {
            int[] pos=positions.get(index++);
            addAnimal(new Cow(pos[0],pos[1],random.nextBoolean()));
        }
        for (int i=0;i<Config.INITIAL_COYOTES;i++) {
            int[] pos=positions.get(index++);
            addAnimal(new Coyote(pos[0],pos[1],random.nextBoolean()));
        }
    }
    private void addAnimal(Animal animal) {
        grid.get(animal.getRow(),animal.getCol()).setAnimal(animal);
        animals.add(animal);
    }
    private void addAnimalBySymbol(int row, int col, char symbol) {
        if (symbol=='e') {
            return;
        }
        boolean male=random.nextBoolean();
        if (symbol==Config.GRASSHOPPER_SYMBOL) {
            addAnimal(new Grasshopper(row,col,male));
        } else if (symbol==Config.CHICKEN_SYMBOL) {
            addAnimal(new Chicken(row,col,male));
        } else if (symbol==Config.COW_SYMBOL) {
            addAnimal(new Cow(row,col,male));
        } else if (symbol==Config.COYOTE_SYMBOL) {
            addAnimal(new Coyote(row,col,male));
        }
    }
    public void setCell(int row, int col, char symbol, boolean grassAlive) {
        Cell cell=grid.get(row,col);
        if (!cell.isEmpty()) {
            Animal old=cell.getAnimal();
            removeAnimal(old);
            animals.remove(old);
        }
        cell.getGrass().setAlive(grassAlive);
        addAnimalBySymbol(row,col,symbol);
    }
    private void removeAnimal(Animal animal) {
        animal.kill();
        Cell cell=grid.get(animal.getRow(),animal.getCol());
        if (cell.getAnimal()==animal) {
            cell.setAnimal(null);
        }
    }
    private List<int[]> emptyNeighbors(int row, int col) {
        List<int[]> empty=new ArrayList<>();
        for (int[] pos:grid.neighbors4(row,col)) {
            if (grid.get(pos[0],pos[1]).isEmpty()) {
                empty.add(pos);
            }
        }
        return empty;
    }
    private void move(Animal animal) {
        List<int[]> choices=emptyNeighbors(animal.getRow(),animal.getCol());
        if (choices.isEmpty()) {
            return;
        }
        int[] pos=choices.get(random.nextInt(choices.size()));
        grid.get(animal.getRow(),animal.getCol()).setAnimal(null);
        animal.setPosition(pos[0],pos[1]);
        grid.get(animal.getRow(),animal.getCol()).setAnimal(animal);
    }
    private void eat(Animal animal) {
        Cell cell=grid.get(animal.getRow(),animal.getCol());
        if (animal.eatsGrass() && cell.getGrass().isAlive()) {
            if (random.nextDouble()<Config.GRASS_EAT_CHANCE) {
                cell.getGrass().eat();
                animal.addEnergy(Config.GRASS_ENERGY);
            }
        }
        List<Animal> prey=new ArrayList<>();
        for (int[] pos:grid.neighbors4(animal.getRow(),animal.getCol())) {
            Animal other=grid.get(pos[0],pos[1]).getAnimal();
            if (other!=null && other.isAlive() && animal.canEat(other)) {
                prey.add(other);
            }
        }
        if (prey.isEmpty()) {
            return;
        }
        if (random.nextDouble()<Config.PREDATION_CHANCE) {
            Animal victim=prey.get(random.nextInt(prey.size()));
            animal.addEnergy(Config.PREY_ENERGY_FRACTION*victim.getEnergy());
            removeAnimal(victim);
        }
    }
    private void tryBreed(Animal animal, List<Animal> pendingBirths) {
        if (animal.getAge()<animal.maturityAge() || animal.getCooldown()>0) {
            return;
        }
        List<Animal> mates=new ArrayList<>();
        for (int[] pos:grid.neighbors4(animal.getRow(),animal.getCol())) {
            Animal other=grid.get(pos[0],pos[1]).getAnimal();
            if (animal.canBreedWith(other)) {
                mates.add(other);
            }
        }
        if (mates.isEmpty()) {
            return;
        }
        Animal mate=mates.get(random.nextInt(mates.size()));
        if (random.nextDouble()<Config.BIRTH_CHANCE) {
            Animal child=animal.createChild(animal.getRow(),animal.getCol(),random);
            pendingBirths.add(child);
            animal.addEnergy(-Config.BREEDING_ENERGY_COST);
            mate.addEnergy(-Config.BREEDING_ENERGY_COST);
            animal.resetCooldown();
            mate.resetCooldown();
        }
    }
    private void regrowGrass() {
        double[][] scores=new double[grid.rows()][grid.cols()];
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                scores[r][c]=grid.weightedGrassNeighbors(r,c);
            }
        }
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                grid.get(r,c).getGrass().tryRegrow(scores[r][c],random);
            }
        }
    }
    private void placeBirths(List<Animal> pendingBirths) {
        for (Animal child:pendingBirths) {
            List<int[]> positions=emptyNeighbors(child.getRow(),child.getCol());
            if (positions.isEmpty()) {
                continue;
            }
            int[] pos=positions.get(random.nextInt(positions.size()));
            child.setPosition(pos[0],pos[1]);
            addAnimal(child);
        }
    }
    // MAIN LOOP
    public String runTick() {
        regrowGrass();
        List<Animal> turnOrder=new ArrayList<>(animals);
        shuffleAnimals(turnOrder);
        List<Animal> pendingBirths=new ArrayList<>();
        for (Animal animal:turnOrder) {
            if (!animal.isAlive()) {
                continue;
            }
            move(animal);
            eat(animal);
            animal.ageOneTick();
            if (!animal.isAlive()) {
                removeAnimal(animal);
                continue;
            }
            tryBreed(animal,pendingBirths);
        }
        placeBirths(pendingBirths);
        for (int i=animals.size()-1;i>=0;i--) {
            if (!animals.get(i).isAlive()) {
                animals.remove(i);
            }
        }
        tick++;
        return populationCounts();
    }
    @Override
    public String toString() {
        StringBuilder output=new StringBuilder();
        output.append("Tick ").append(tick).append('\n');
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                Cell cell=grid.get(r,c);
                if (cell.getGrass().isAlive()) {
                    output.append("{");
                } else {
                    output.append("[");
                }
                if (cell.getAnimal()!=null) {
                    output.append(cell.getAnimal().symbol());
                } else {
                    output.append("e");
                }
                if (cell.getGrass().isAlive()) {
                    output.append("}");
                } else {
                    output.append("]");
                }
                output.append(" ");
            }
            output.append("\n");
        }
        return output.toString();
    }
}