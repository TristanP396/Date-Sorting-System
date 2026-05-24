import java.util.TreeMap;
import java.io.File;
import java.util.Scanner;
import java.util.StringTokenizer;

/**
 * Date212TreeMap.java
 * 
 * Stores dates from a file in both an unsorted list and a TreeMap
 * that automatically sorts the dates chronologically.
 * Invalid dates are skipped with an error message.
 * 
 * Author: Tristan Pimentel
 * Version: 1.0
 */
public class Date212TreeMap{
	
	//Keeps the dates in order read from file
	private UnsortedDate212List unsorted = new UnsortedDate212List();
	
	//Treemap automatically sorts dates using Date212Comparator
	private TreeMap <Date212, String> sorted = new TreeMap(new Date212Comparator());
	
	/**
     * Returns all dates in the unsorted list as a single string.
     *
     * @return a string containing all unsorted dates
     */
	public String getUnsorted () {
		String result = "";
		Date212Node current = unsorted.getFirst().next;
		
		while (current != null) {
			result += current.data +"\n";
			current = current.next;
		}
		return result;
	}
	
	/**
     * Returns all dates in chronological order as a single string.
     *
     * @return a string containing all sorted dates
     */
	public String getSorted() {
		String result = "";
		for (Date212 d : sorted.keySet()) {
			result += d + "\n";
		}
		return result;
	}
	
	/**
     * Constructs a Date212TreeMap from a file.
     * Reads each line, splits by commas, and adds valid dates
     * to both the unsorted list and sorted TreeMap.
     * Invalid dates are skipped with an error message.
     *
     * @param filename the name of the file containing dates
     * @throws Exception if the file cannot be read
     */
	public Date212TreeMap (String filename) throws Exception{
	
	//Reads each line from file
		String myFile = readFile(filename);
		
		Scanner lineScanner = new Scanner (myFile);
		
			while (lineScanner.hasNextLine()) {
				String line = lineScanner.nextLine();
				
				//Takes comma as a delimiter
				StringTokenizer ST = new StringTokenizer(line, ",");
				
				while (ST.hasMoreTokens()) {
					String token = ST.nextToken();
					
					try {
						//Each token or date becomes a new Date212 object
						Date212 date = new Date212(token);
						unsorted.add(date); // add to unsorted list
						sorted.put(date, null);   // add to sorted list
					}
					catch (IllegalDate212Exception e){
						System.out.println("Error: " + token + e.getMessage());
					}
				} //while (hasMoreTokens)
			} //while (hasNextLine)
			lineScanner.close();
	}
	
	 /**
     * Reads the entire contents of a file into a single string.
     *
     * @param file the path to the input file
     * @return the contents of the file as a string
     * @throws Exception if the file cannot be opened or read
     */
	public static String readFile(String file) throws Exception {
		String data = "";
		File input = new File(file);
		Scanner reader = new Scanner(input);
		
		//Loop to read lines until the file ends
		while (reader.hasNextLine()) {
			data += reader.nextLine() + "\n";
		}
		
		reader.close();
		return data;
	}

}