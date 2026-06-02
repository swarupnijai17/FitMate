package fitmate.ui.charts;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.*;

public class WorkoutChart {

    public static ChartPanel createWorkoutChart() {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (int i = 1; i <= 4; i++) {
            dataset.addValue(3 + Math.random() * 2, "Workout", "Week " + i);
            dataset.addValue(4 + Math.random() * 2, "Steps", "Week " + i);
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "",
                "Week",
                "Count",
                dataset
        );

        CategoryPlot plot = chart.getCategoryPlot();

        BarRenderer renderer = new BarRenderer();
        renderer.setSeriesPaint(0, new Color(0, 210, 118));
        renderer.setSeriesPaint(1, new Color(0, 150, 255));

        renderer.setShadowVisible(false);
        renderer.setDrawBarOutline(false);
        renderer.setBarPainter(new StandardBarPainter());

        plot.setRenderer(renderer);

        ChartThemeUtil.applyDarkTheme(chart);

        return new ChartPanel(chart);
    }
}
