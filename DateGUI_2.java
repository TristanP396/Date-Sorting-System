/**
 * DateGUI_2.java
 * 
 * This class creates a GUI with a grid layout of 1 row by 2 columns
 * The Left column shows the unsorted dates
 * The Right column shows the sorted dates
 * 
 * @author Tristan Pimentel
 * @version 1.0
 */

import javax.swing.*;
import java.awt.*;

public class DateGUI_2{
	
	 /**
     * Initializes the GUI with unsorted and sorted dates.
     * 
     * @param unsortedDates The raw file contents (unsorted dates)
     * @param sortedDates The dates sorted in chronological order
     * @throws Exception If the GUI cannot be created
     */
	public static void initialize(String unsortedDates, String sortedDates) throws Exception{
		
		//Create main JFrame
		JFrame myGUI = new JFrame();
		myGUI.setSize(400,200);
		myGUI.setLocation(100,100);
		myGUI.setTitle("Date GUI");
		
		//Sets layout as 1 row by 2 columns
		myGUI.setLayout(new GridLayout(1,2));
		
		
		//Left Text Area (Unsorted Dates)
		TextArea Left = new TextArea(unsortedDates);
		Left.setEditable(false); //Read only
		
		//Right Text Area (Sorted Dates)
		TextArea Right = new TextArea(sortedDates);
		Right.setEditable(false); //Read only
		
		//Creates a menu bar labeled File
		JMenuBar menuBar = new JMenuBar();
		JMenu fileMenu = new JMenu("File");
		JMenuItem item;
		
		//Adds sub-tabs called Open and Quit
		FileMenuHandle fmh = new FileMenuHandle(myGUI, Left, Right);
		
		item = new JMenuItem("Open");
		item.addActionListener(fmh);
		fileMenu.add(item);
		fileMenu.addSeparator();
		
		item = new JMenuItem("Quit");
		item.addActionListener(fmh);
		fileMenu.add(item);
		menuBar.add(fileMenu);
		myGUI.setJMenuBar(menuBar);
		
		myGUI.add(Left);
		myGUI.add(Right);
	
		//Ensure program terminates when JFrame is closed
		myGUI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		myGUI.setVisible(true);
	}
	
}
