package fitmate.ui.charts;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.*;

public class WaterChart {

    public static ChartPanel createWaterChart() {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        String[] days = {"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};

        for (String day : days) {
            dataset.addValue(6 + Math.random() * 3, "Water", day);
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "",
                "Day",
                "Glasses",
                dataset
        );

        CategoryPlot plot = chart.getCategoryPlot();

        BarRenderer renderer = new BarRenderer();
        renderer.setSeriesPaint(0, new Color(0, 180, 255));
        renderer.setShadowVisible(false);
        renderer.setDrawBarOutline(false);
        renderer.setBarPainter(new StandardBarPainter());

        plot.setRenderer(renderer);

        ChartThemeUtil.applyDarkTheme(chart);

        return new ChartPanel(chart);
    }
}
