package sim;

public class Config {
    public static final int ROWS=16;
    public static final int COLS=16;
    public static final long SEED=18000L;
    public static final int DEFAULT_TICKS=40;
    public static final int PRINT_INTERVAL=1;

    public static final int INITIAL_GRASSHOPPERS=15;
    public static final int INITIAL_CHICKENS=6;
    public static final int INITIAL_COWS=4;
    public static final int INITIAL_COYOTES=3;

    public static final double INITIAL_GRASS_COVERAGE=0.75;
    public static final double GRASS_REGROW_RATE=0.2;
    public static final double SIDE_GRASS_WEIGHT=1.0;
    public static final double CORNER_GRASS_WEIGHT=0.5;
    public static final double MAX_GRASS_NEIGHBOR_SCORE=4*SIDE_GRASS_WEIGHT+4*CORNER_GRASS_WEIGHT;
    public static final double GRASS_ENERGY=16.0;

    public static final double GRASS_EAT_CHANCE=0.90;
    public static final double PREDATION_CHANCE=0.90;
    public static final double PREY_ENERGY_FRACTION=0.10;
    public static final double BIRTH_CHANCE=0.90;
    public static final double BREEDING_ENERGY_COST=10.0;
    public static final double AGE_ENERGY_SCALE=100.0;

    public static final double GRASSHOPPER_INITIAL_ENERGY=35.0;
    public static final double GRASSHOPPER_ENERGY_COST=1.10;
    public static final int GRASSHOPPER_LIFESPAN=40;
    public static final int GRASSHOPPER_MATURITY_AGE=3;
    public static final int GRASSHOPPER_BREEDING_COOLDOWN=4;

    public static final double CHICKEN_INITIAL_ENERGY=52.0;
    public static final double CHICKEN_ENERGY_COST=1.25;
    public static final int CHICKEN_LIFESPAN=100;
    public static final int CHICKEN_MATURITY_AGE=5;
    public static final int CHICKEN_BREEDING_COOLDOWN=7;

    public static final double COW_INITIAL_ENERGY=62.0;
    public static final double COW_ENERGY_COST=1.25;
    public static final int COW_LIFESPAN=150;
    public static final int COW_MATURITY_AGE=8;
    public static final int COW_BREEDING_COOLDOWN=10;

    public static final double COYOTE_INITIAL_ENERGY=65.0;
    public static final double COYOTE_ENERGY_COST=0.80;
    public static final int COYOTE_LIFESPAN=125;
    public static final int COYOTE_MATURITY_AGE=7;
    public static final int COYOTE_BREEDING_COOLDOWN=12;

    public static final String CSV_FILENAME="populations.csv";
    public static final char GRASSHOPPER_SYMBOL='h';
    public static final char CHICKEN_SYMBOL='K';
    public static final char COW_SYMBOL='W';
    public static final char COYOTE_SYMBOL='Y';
}
