package fitmate.ui.charts;

import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.plot.CategoryPlot;

import java.awt.*;

public class ChartThemeUtil {

    private static final Color BACKGROUND = new Color(19, 24, 41);
    private static final Color GRID = new Color(60, 70, 100);

    public static void applyDarkTheme(JFreeChart chart) {

        chart.setBackgroundPaint(BACKGROUND);
        chart.setBorderVisible(false);

        if (chart.getPlot() instanceof XYPlot) {
            XYPlot plot = (XYPlot) chart.getPlot();
            styleXYPlot(plot);
        }

        if (chart.getPlot() instanceof CategoryPlot) {
            CategoryPlot plot = (CategoryPlot) chart.getPlot();
            styleCategoryPlot(plot);
        }
    }

    private static void styleXYPlot(XYPlot plot) {

        plot.setBackgroundPaint(BACKGROUND);
        plot.setOutlineVisible(false);

        plot.setDomainGridlinePaint(GRID);
        plot.setRangeGridlinePaint(GRID);

        plot.getDomainAxis().setTickLabelPaint(Color.WHITE);
        plot.getRangeAxis().setTickLabelPaint(Color.WHITE);

        plot.getDomainAxis().setAxisLineVisible(false);
        plot.getRangeAxis().setAxisLineVisible(false);
    }

    private static void styleCategoryPlot(CategoryPlot plot) {

        plot.setBackgroundPaint(BACKGROUND);
        plot.setOutlineVisible(false);

        plot.setDomainGridlinePaint(GRID);
        plot.setRangeGridlinePaint(GRID);

        plot.getDomainAxis().setTickLabelPaint(Color.WHITE);
        plot.getRangeAxis().setTickLabelPaint(Color.WHITE);

        plot.getDomainAxis().setAxisLineVisible(false);
        plot.getRangeAxis().setAxisLineVisible(false);
    }
}
