package fitmate.ui.charts;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.awt.*;

public class MacroChart {

    public static ChartPanel createMacroChart() {

        // Dummy weekly data (replace with DAO later)
        XYSeries calories = new XYSeries("Calories");
        XYSeries protein = new XYSeries("Protein");
        XYSeries carbs = new XYSeries("Carbs");
        XYSeries fats = new XYSeries("Fats");

        for (int i = 1; i <= 7; i++) {
            calories.add(i, 1800 + (Math.random() * 400));
            protein.add(i, 120 + (Math.random() * 40));
            carbs.add(i, 200 + (Math.random() * 60));
            fats.add(i, 50 + (Math.random() * 20));
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(calories);
        dataset.addSeries(protein);
        dataset.addSeries(carbs);
        dataset.addSeries(fats);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "",
                "Day",
                "Value",
                dataset
        );

        XYPlot plot = chart.getXYPlot();

        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setDrawSeriesLineAsPath(true);
        renderer.setDefaultShapesVisible(false);

        renderer.setSeriesPaint(0, new Color(255, 153, 0)); // Calories
        renderer.setSeriesPaint(1, new Color(0, 210, 118)); // Protein
        renderer.setSeriesPaint(2, new Color(0, 150, 255)); // Carbs
        renderer.setSeriesPaint(3, new Color(255, 120, 60)); // Fats

        renderer.setSeriesStroke(0, new BasicStroke(3f));
        renderer.setSeriesStroke(1, new BasicStroke(3f));
        renderer.setSeriesStroke(2, new BasicStroke(3f));
        renderer.setSeriesStroke(3, new BasicStroke(3f));

        plot.setRenderer(renderer);

        ChartThemeUtil.applyDarkTheme(chart);

        return new ChartPanel(chart);
    }
}
