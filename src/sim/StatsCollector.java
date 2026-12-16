package sim;

import model.Animal;
import model.Chicken;
import model.Cow;
import model.Coyote;
import model.Grasshopper;
import model.Grid;
import java.util.List;

public class StatsCollector {
    public int[] counts(Grid grid, List<Animal> animals) {
        int grass=0;
        int grasshoppers=0;
        int chickens=0;
        int cows=0;
        int coyotes=0;
        for (int r=0;r<grid.rows();r++){
            for (int c=0;c<grid.cols();c++){
                if (grid.get(r,c).getGrass().isAlive()){
                    grass++;
                }
            }
        }
        for (Animal animal:animals){
            if (!animal.isAlive()){
                continue;
            }
            if (animal instanceof Grasshopper){
                grasshoppers++;
            }
            if (animal instanceof Chicken){
                chickens++;
            }
            if (animal instanceof Cow){
                cows++;
            }
            if (animal instanceof Coyote){
                coyotes++;
            }
        }
        return new int[]{grass,grasshoppers,chickens,cows,coyotes};
    }
    public String record(int tick, Grid grid, List<Animal> animals) {
        int[] counts=counts(grid,animals);
        return "Tick: "+tick+" | Grass: "+counts[0]+" | Grasshoppers: "+counts[1]+" | Chickens: "+counts[2]+" | Cows: "+counts[3]+" | Coyotes: "+counts[4];
    }
    
}
