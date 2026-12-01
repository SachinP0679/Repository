import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import javax.swing.*;

import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.JMapViewerTree;
import org.openstreetmap.gui.jmapviewer.*;

public class Driver implements ActionListener
{
	JMapViewer google;
	JFrame tracker;
	JButton start;
	JComboBox dropDown;
	JCheckBox box;
	ArrayList<TripPoint> pringles;
	int deeps = 15;
	
	// Declare class data
	Driver()
	{
    	// Read file and call stop detection

    	
    	// Set up frame, include your name in the title
    	tracker = new JFrame("Sachin Prabhu");
    	tracker.setLayout(new BorderLayout());
    	tracker.setSize(800, 600);
    	tracker.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set up Panel for input selections
    	JPanel area = new JPanel();
    	
        // Play Button
    	start = new JButton("Play");
    	start.addActionListener(this);
    	
        // CheckBox to enable/disable stops
    	box = new JCheckBox("Include Stops");
    	box.addActionListener(this);
    	
        // ComboBox to pick animation time
    	String[] spped = {"Animation Time","15","30","60","90"};
        dropDown = new JComboBox(spped);
        dropDown.addActionListener(this);
    	
        // Add all to top panel
        area.add(dropDown);
        area.add(box);
        area.add(start);
        tracker.add(area, BorderLayout.NORTH);
        
        // Set up mapViewer
        System.setProperty("http.agent", "JavaTripMap");
        google = new JMapViewer();
        Coordinate ooc = new Coordinate(35.211037,-107.438866);
        google.setDisplayPosition(ooc, 6);
        tracker.add(google, BorderLayout.CENTER);
        
        // Add listeners for GUI components
        

        // Set the map center and zoom level
        
        tracker.setVisible(true);
       
        
        
	}
	public void actionPerformed(ActionEvent arg0)
	{
		
		if(arg0.getSource()==start)
		{
			google.removeAllMapPolygons();
			// TODO Auto-generated method stub
			Coordinate coo = new Coordinate(35.211037,-97.438866);
		    Image racoon;
			try {
				racoon = ImageIO.read(new File("raccoon.png"));
				IconMarker findTheMarkers = new IconMarker(coo,racoon);
			    google.addMapMarker(findTheMarkers);
		        
		        
				new Thread(() -> 
				{
					for(int i = 0;i<pringles.size();i++)
			        {
						if(i+1<pringles.size())
						{
				        	Coordinate coo3 = new Coordinate(pringles.get(i).getLat(),pringles.get(i).getLon());
				        	Coordinate coo4 = new Coordinate(pringles.get(i+1).getLat(),pringles.get(i+1).getLon());
				        	MapPolygonImpl line = new MapPolygonImpl(Arrays.asList(coo3, coo4, coo4));
				        	google.addMapPolygon(line);
				        	google.removeAllMapMarkers();
				        	google.addMapMarker(new IconMarker(coo4,racoon));
				        	try 
				        	{
								TimeUnit.MICROSECONDS.sleep(1000*deeps);
							}
				        	catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
						else
						{
							Coordinate coo3 = new Coordinate(pringles.get(i).getLat(),pringles.get(i).getLon());
				        	MapPolygonImpl line = new MapPolygonImpl(Arrays.asList(coo3, coo3, coo3));
				        	google.addMapPolygon(line);
				        	google.removeAllMapMarkers();
				        	google.addMapMarker(new IconMarker(coo3,racoon));
				        	try 
				        	{
								TimeUnit.MICROSECONDS.sleep(1000*deeps);
							}
				        	catch (InterruptedException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
						}
			        }
					 
				}
				).start();
		        
		        
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if(arg0.getSource()==dropDown)
		{
			deeps = Integer.parseInt((String) dropDown.getSelectedItem());
			System.out.println(deeps);
		}
		else if(arg0.getSource()==box)
		{
			try {
				TripPoint.readFile("triplog.csv");
				TripPoint.h1StopDetection();
				pringles = TripPoint.getMovingTrip();
				if(box.isSelected()==true)
				{
					pringles = TripPoint.getTrip();
				}
				else
				{
					pringles = TripPoint.getMovingTrip();
				}
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
	}
    public static void main(String[] args) throws FileNotFoundException, IOException 
    {
    	Driver d = new Driver();
    }
    
    // Animate the trip based on selections from the GUI components
    // 
    
    
}