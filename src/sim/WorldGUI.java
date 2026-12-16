package sim;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import model.Cell;
import model.Grid;

public class WorldGUI extends JFrame {
    private World world;
    private JLabel[][] cells;
    private JLabel stats;
    private JComboBox<String> animalChoice;
    private JComboBox<String> groundChoice;
    private Timer timer;
    private PopulationGraph graph;

    public WorldGUI(World world) {
        this.world=world;
        setTitle("Ecosystem Grid");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Grid grid=world.getGrid();
        JPanel gridPanel=new JPanel(new GridLayout(grid.rows(),grid.cols(),1,1));
        cells=new JLabel[grid.rows()][grid.cols()];
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                cells[r][c]=new JLabel("",JLabel.CENTER);
                cells[r][c].setOpaque(true);
                cells[r][c].setFont(new Font("SansSerif",Font.BOLD,20));
                cells[r][c].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                int row=r;
                int col=c;
                cells[r][c].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        setSquare(row,col);
                    }
                });
                gridPanel.add(cells[r][c]);
            }
        }
        gridPanel.setPreferredSize(new Dimension(600,600));
        add(gridPanel,BorderLayout.CENTER);

        stats=new JLabel("",JLabel.CENTER);
        add(stats,BorderLayout.NORTH);

        JButton play=new JButton("Play");
        JButton pause=new JButton("Pause");
        JButton step=new JButton("Step");
        JButton save=new JButton("Save CSV");
        JButton showGraph=new JButton("Graph");
        animalChoice=new JComboBox<>(new String[]{"Empty","Grasshopper","Chicken","Cow","Coyote"});
        groundChoice=new JComboBox<>(new String[]{"Grass","Dirt"});
        JPanel buttons=new JPanel();
        buttons.add(play);
        buttons.add(pause);
        buttons.add(step);
        buttons.add(save);
        buttons.add(showGraph);
        buttons.add(new JLabel("Click to place:"));
        buttons.add(animalChoice);
        buttons.add(groundChoice);
        add(buttons,BorderLayout.SOUTH);

        timer=new Timer(300,e -> nextTick());
        play.addActionListener(e -> timer.start());
        pause.addActionListener(e -> timer.stop());
        step.addActionListener(e -> {
            timer.stop();
            nextTick();
        });
        save.addActionListener(e -> {
            timer.stop();
            try {
                WorldAsFile.save(world,"world.csv");
                JOptionPane.showMessageDialog(this,"World saved to world.csv");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,ex.getMessage());
            }
        });

        graph=new PopulationGraph();
        showGraph.addActionListener(e -> graph.setVisible(true));

        updateGrid();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void setSquare(int row, int col) {
        char[] symbols={'e',Config.GRASSHOPPER_SYMBOL,Config.CHICKEN_SYMBOL,Config.COW_SYMBOL,Config.COYOTE_SYMBOL};
        char symbol=symbols[animalChoice.getSelectedIndex()];
        boolean grass=groundChoice.getSelectedIndex()==0;
        world.setCell(row,col,symbol,grass);
        updateGrid();
    }
    private void nextTick() {
        world.runTick();
        updateGrid();
    }
    private void updateGrid() {
        Grid grid=world.getGrid();
        for (int r=0;r<grid.rows();r++) {
            for (int c=0;c<grid.cols();c++) {
                Cell cell=grid.get(r,c);
                if (cell.getGrass().isAlive()) {
                    cells[r][c].setBackground(Color.GREEN);
                } else {
                    cells[r][c].setBackground(new Color(170,120,80));
                }
                if (cell.isEmpty()) {
                    cells[r][c].setText("");
                } else {
                    cells[r][c].setText(""+cell.getAnimal().symbol());
                }
            }
        }
        stats.setText(world.populationCounts());
        graph.addCounts(world.getTick(),world.getCounts());
    }
}