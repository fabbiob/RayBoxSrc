package it.RayBoxData.Utils;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.SystemColor;

import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 * A simple demonstration application showing how to create a dual axis chart based on data
 * from two {@link CategoryDataset} instances.
 *
 */
public class dualAxisChart extends JPanel {
	private JFreeChart chart = null;
	private DefaultCategoryDataset dataset = new DefaultCategoryDataset();
	private ChartPanel chartPanel;

    /**
     * Creates a new demo instance.
     *
     * @param title  the frame title.
     */
    public dualAxisChart( String chartTitle ) {
		setForeground(SystemColor.activeCaption);
		setPreferredSize( new Dimension(426, 428) );
		setBackground( Color.LIGHT_GRAY );
		setLayout(new java.awt.BorderLayout());
		
        // create the chart...
        chart = ChartFactory.createBarChart(
        	chartTitle,        
            "Tempi",              
            "Secondi/Minuti",                 
            dataset,                 
            PlotOrientation.VERTICAL,
            true,                    
            true,                     
            false                     
        );

        chart.setBackgroundPaint( Color.white );
        
        chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 270));
        add(chartPanel,BorderLayout.CENTER);
		validate();

    }
    
    /**
     * Creates a sample dataset.
     *
     * @return  The dataset.
     */
    public void addToDataset( float val, String serie, String category) {
    	
    	dataset.addValue(val, serie, category);

    }

}