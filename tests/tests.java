import model.*;
import sim.*;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class tests {
    @Test
    public void testGrass() {
        Grass grass=new Grass(true);
        assertTrue(grass.isAlive());
        grass.eat();
        assertFalse(grass.isAlive());
    }

    @Test
    public void testGrassRegrow() {
        Grass grass=new Grass(false);
        assertFalse(grass.tryRegrow(0,new Random(1)));
        assertFalse(grass.isAlive());
        assertTrue(grass.tryRegrow(6,new Random(4096)));
        assertTrue(grass.isAlive());
    }

    @Test
    public void testCell() {
        Cell cell=new Cell(true);
        Chicken chicken=new Chicken(0,0,true);
        assertTrue(cell.isEmpty());
        cell.setAnimal(chicken);
        assertEquals(chicken,cell.getAnimal());
        cell.setAnimal(null);
        assertTrue(cell.isEmpty());
    }

    @Test
    public void testGrid() {
        Grid grid=new Grid(3,3,new Random(1));
        assertTrue(grid.inBounds(2,2));
        assertFalse(grid.inBounds(-1,0));
        assertFalse(grid.inBounds(3,3));
        assertEquals(4,grid.neighbors4(1,1).size());
        assertEquals(2,grid.neighbors4(0,0).size());
    }

    @Test
    public void testEating() {
        Animal chicken=new Chicken(0,0,true);
        Animal cow=new Cow(0,1,true);
        Animal coyote=new Coyote(1,0,true);
        Animal grasshopper=new Grasshopper(1,1,true);
        assertTrue(chicken.canEat(grasshopper));
        assertFalse(cow.canEat(grasshopper));
        assertTrue(coyote.canEat(cow));
        assertTrue(coyote.canEat(chicken));
        assertFalse(coyote.eatsGrass());
    }

    @Test
    public void testEnergyAndAge() {
        Animal cow=new Cow(0,0,true);
        double energy=cow.getEnergy();
        double cost=cow.energyCost();
        cow.ageOneTick();
        assertEquals(1,cow.getAge());
        assertEquals(energy-cost,cow.getEnergy(),0.0001);
        assertTrue(cow.energyCost()>cost);
    }

    @Test
    public void testStarvation() {
        Animal cow=new Cow(0,0,true);
        cow.addEnergy(-cow.getEnergy());
        cow.ageOneTick();
        assertFalse(cow.isAlive());
    }

    @Test
    public void testBreeding() {
        Animal male=new Chicken(0,0,true);
        Animal female=new Chicken(0,1,false);
        assertFalse(male.canBreedWith(female));
        for (int i=0;i<male.maturityAge();i++) {
            male.ageOneTick();
            female.ageOneTick();
        }
        assertTrue(male.canBreedWith(female));
        male.resetCooldown();
        assertFalse(male.canBreedWith(female));
    }

    @Test
    public void testWorldTick() {
        World world=new World(Config.SEED);
        assertEquals(0,world.getTick());
        world.runTick();
        assertEquals(1,world.getTick());
        for (Animal animal:world.getAnimals()) {
            assertTrue(world.getGrid().inBounds(animal.getRow(),animal.getCol()));
            assertEquals(animal,world.getGrid().get(animal.getRow(),animal.getCol()).getAnimal());
        }
    }

    @Test
    public void testSameSeed() {
        World first=new World(Config.SEED);
        World second=new World(Config.SEED);
        for (int i=0;i<20;i++) {
            assertEquals(first.runTick(),second.runTick());
            assertEquals(first.toString(),second.toString());
        }
    }

    @Test
    public void testBreedingNeedsEnergy() {
        Animal male=new Chicken(0,0,true);
        Animal female=new Chicken(0,1,false);
        for (int i=0;i<male.maturityAge();i++) {
            male.ageOneTick();
            female.ageOneTick();
        }
        assertTrue(male.canBreedWith(female));
        female.addEnergy(Config.BREEDING_ENERGY_COST-female.getEnergy());
        assertFalse(male.canBreedWith(female));
        assertFalse(female.canBreedWith(male));
    }

    @Test
    public void testBreedingCostsEnergy() {
        String[][] map={{"[K]","[K]"}};
        long seed=0;
        World world=new World(seed,map);
        while (world.getAnimals().get(0).isMale()==world.getAnimals().get(1).isMale()) {
            seed++;
            world=new World(seed,map);
        }
        Animal first=world.getAnimals().get(0);
        Animal second=world.getAnimals().get(1);
        Animal reference=new Chicken(0,0,true);
        while (first.getCooldown()==0 && first.isAlive()) {
            world.runTick();
            reference.ageOneTick();
        }
        assertTrue(first.isAlive());
        assertEquals(reference.getEnergy()-Config.BREEDING_ENERGY_COST,first.getEnergy(),0.0001);
        assertEquals(reference.getEnergy()-Config.BREEDING_ENERGY_COST,second.getEnergy(),0.0001);
    }

    @Test
    public void testCounts() {
        World world=new World(Config.SEED,new String[][]{{"{h}","[K]","{W}"},{"[Y]","{h}","[e]"}});
        assertArrayEquals(new int[]{3,2,1,1,1},world.getCounts());
        assertEquals("Tick: 0 | Grass: 3 | Grasshoppers: 2 | Chickens: 1 | Cows: 1 | Coyotes: 1",world.populationCounts());
        world.setCell(1,2,Config.COW_SYMBOL,true);
        assertArrayEquals(new int[]{4,2,1,2,1},world.getCounts());
    }

    @Test
    public void testSetCell() {
        World world=new World(Config.SEED,new String[][]{{"[e]","{W}"}});
        Animal cow=world.getAnimals().get(0);
        world.setCell(0,0,Config.CHICKEN_SYMBOL,true);
        assertTrue(world.getGrid().get(0,0).getAnimal() instanceof Chicken);
        assertTrue(world.getGrid().get(0,0).getGrass().isAlive());
        world.setCell(0,1,Config.COYOTE_SYMBOL,false);
        assertFalse(cow.isAlive());
        assertFalse(world.getAnimals().contains(cow));
        assertTrue(world.getGrid().get(0,1).getAnimal() instanceof Coyote);
        assertFalse(world.getGrid().get(0,1).getGrass().isAlive());
        world.setCell(0,1,'e',false);
        assertTrue(world.getGrid().get(0,1).isEmpty());
        assertEquals(1,world.getAnimals().size());
    }
}
