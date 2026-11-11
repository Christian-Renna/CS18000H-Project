import sim.Config;
import sim.World;

public class App {
    public static void main(String[] args) throws Exception {
        World world=new World(Config.SEED);

        System.out.println("Ecosystem Grid Simulation");
        System.out.println(Config.GRASSHOPPER_SYMBOL+"=Grasshopper "+Config.CHICKEN_SYMBOL+"=Chicken "+Config.COW_SYMBOL+"=Cow "+ Config.COYOTE_SYMBOL+"=Coyote "+"{_}"+"=Grass");
        System.out.println(world.populationCounts());
        System.out.println(world);
        for (int i=0;i<Config.DEFAULT_TICKS;i++) {
            System.out.println(world.runTick());

            if (world.getTick()%Config.PRINT_INTERVAL==0) {
                System.out.println(world);
            }
        }
    }
}
