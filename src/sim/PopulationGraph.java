package sim;
import java.awt.Color;
import javax.swing.JFrame;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

public class PopulationGraph extends JFrame {
    private XYSeries[] lines;

    public PopulationGraph() {
        setTitle("Population Graph");
        String[] names={"Grass","Grasshoppers","Chickens","Cows","Coyotes"};
        Color[] colors={Color.GREEN,Color.BLUE,Color.ORANGE,Color.BLACK,Color.RED};
        XYSeriesCollection data=new XYSeriesCollection();
        JFreeChart chart=ChartFactory.createXYLineChart("Populations","Tick","Count",data);
        chart.getXYPlot().setBackgroundPaint(Color.WHITE);
        lines=new XYSeries[names.length];
        for (int i=0;i<names.length;i++) {
            lines[i]=new XYSeries(names[i]);
            data.addSeries(lines[i]);
            chart.getXYPlot().getRenderer().setSeriesPaint(i,colors[i]);
        }
        add(new ChartPanel(chart));
        pack();
    }
    public void addCounts(int tick, int[] counts) {
        for (int i=0;i<lines.length;i++) {
            lines[i].addOrUpdate(tick,counts[i]);
        }
    }
}
