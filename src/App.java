import java.util.Scanner;
import sim.Config;
import sim.World;
import sim.WorldAsFile;
import sim.WorldGUI;
import javax.swing.SwingUtilities;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner input=new Scanner(System.in);
        System.out.println("1. New world");
        System.out.println("2. Load world from CSV");
        World world;
        if (input.nextLine().equals("2")) {
            System.out.println("Enter CSV filename:");
            world=WorldAsFile.load(input.nextLine());
        } else {
            world=new World(Config.SEED);
        }
        System.out.println("1. Terminal");
        System.out.println("2. GUI");

        if (input.nextLine().equals("2")) {
            SwingUtilities.invokeLater(() -> new WorldGUI(world));
            return;
        }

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
        WorldAsFile.save(world,"world.csv");
        System.out.println("World saved to world.csv");
    }
}