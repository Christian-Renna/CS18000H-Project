package sim;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import model.Cell;
import model.Grid;

public class WorldAsFile {
    public static void save(World world, String filename) throws IOException {
        Grid grid=world.getGrid();
        try (PrintWriter writer=new PrintWriter(filename)) {
            writer.println(grid.rows()+","+grid.cols());
            for (int r=0;r<grid.rows();r++) {
                for (int c=0;c<grid.cols();c++) {
                    Cell cell=grid.get(r,c);
                    if (r!=0 || c!=0) {
                        writer.print(",");
                    }
                    if (cell.getGrass().isAlive()) {
                        writer.print("{");
                    } else {
                        writer.print("[");
                    }
                    if (cell.isEmpty()) {
                        writer.print("e");
                    } else {
                        writer.print(cell.getAnimal().symbol());
                    }
                    if (cell.getGrass().isAlive()) {
                        writer.print("}");
                    } else {
                        writer.print("]");
                    }
                }
            }
            writer.println();
            if (writer.checkError()) {
                throw new IOException("Could not write "+filename);
            }
        }
    }
    public static World load(String filename) throws IOException {
        try (Scanner reader=new Scanner(new File(filename))) {
            String[] dimensions=reader.nextLine().split(",");
            if (dimensions.length!=2) {
                throw new IllegalArgumentException("Expected rows,cols");
            }
            int rows=Integer.parseInt(dimensions[0].trim());
            int cols=Integer.parseInt(dimensions[1].trim());
            String[] cells=reader.nextLine().split(",",-1);
            if (rows<=0 || cols<=0 || (long)rows*cols!=cells.length) {
                throw new IllegalArgumentException("Invalid map size");
            }
            String[][] map=new String[rows][cols];
            int index=0;
            for (int r=0;r<rows;r++) {
                for (int c=0;c<cols;c++) {
                    String cell=cells[index++].trim();
                    if (cell.length()!=3) {
                        throw new IllegalArgumentException("Invalid cell: "+cell);
                    }
                    char symbol=cell.charAt(1);
                    boolean grass=(cell.charAt(0)=='{' && cell.charAt(2)=='}');
                    boolean dirt=(cell.charAt(0)=='[' && cell.charAt(2)==']');
                    if ((!grass && !dirt) || (symbol!='e' && symbol!=Config.GRASSHOPPER_SYMBOL && symbol!=Config.CHICKEN_SYMBOL && symbol!=Config.COW_SYMBOL && symbol!=Config.COYOTE_SYMBOL)) {
                        throw new IllegalArgumentException("Invalid cell: "+cell);
                    }
                    map[r][c]=cell;
                }
            }
            return new World(Config.SEED,map);
        }
    }
}