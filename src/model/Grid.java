package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import sim.Config;

public class Grid {
    private final Cell[][] cells;
    public Grid(int rows, int cols, Random random) {
        cells=new Cell[rows][cols];
        for (int r=0;r<rows;r++) {
            for (int c=0;c<cols;c++) {
                boolean grassAlive=random.nextDouble()<Config.INITIAL_GRASS_COVERAGE;
                cells[r][c]=new Cell(grassAlive);
            }
        }
    }
    public Grid(String[][] map) {
        cells=new Cell[map.length][map[0].length];
        for (int r=0;r<rows();r++) {
            for (int c=0;c<cols();c++) {
                cells[r][c]=new Cell(map[r][c].charAt(0)=='{');
            }
        }
    }
    public int rows() {
        return cells.length;
    }
    public int cols() {
        return cells[0].length;
    }
    public boolean inBounds(int row, int col) {
        return row>=0 && row<rows() && col>=0 && col<cols();
    }
    public Cell get(int row, int col) {
        return cells[row][col];
    }
    public List<int[]> neighbors4(int row, int col) {
        List<int[]> neighbors=new ArrayList<>();
        int[][] directions={{-1,0},{1,0},{0,-1},{0,1}};
        for (int[] direction:directions) {
            int newRow=row+direction[0];
            int newCol=col+direction[1];
            if (inBounds(newRow,newCol)) {
                neighbors.add(new int[]{newRow,newCol});
            }
        }
        return neighbors;
    }
    public double weightedGrassNeighbors(int row, int col) {
        double score=0.0;
        for (int dr=-1;dr<=1;dr++) {
            for (int dc=-1;dc<=1;dc++) {
                if (dr==0 && dc==0) {
                    continue;
                }
                int newRow=row+dr;
                int newCol=col+dc;
                if (!inBounds(newRow,newCol)) {
                    continue;
                }
                if (!get(newRow,newCol).getGrass().isAlive()) {
                    continue;
                }
                if (dr==0 || dc==0) {
                    score+=Config.SIDE_GRASS_WEIGHT;
                } else {
                    score+=Config.CORNER_GRASS_WEIGHT;
                }
            }
        }
        return score;
    }
}