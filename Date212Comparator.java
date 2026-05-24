import java.util.Comparator;

/**
 * Date212Comparator.java
 * 
 * Comparator for Date212 objects.
 * 
 * Allows a TreeMap or other sorted collections to order
 * Date212 objects chronologically using the compareTo method.
 * 
 * @author Tristan Pimentel
 * @version 1.0
 */
public class Date212Comparator implements Comparator <Date212>{
	
	/**
     * Compares two Date212 objects chronologically.
     * 
     * @param date1 the first Date212 object
     * @param date2 the second Date212 object
     * @return a negative integer if date1 is earlier than date2,
     *         a positive integer if date1 is later than date2,
     *         or 0 if both dates are equal
     */
	public int compare (Date212 Date1, Date212 Date2) {
		return Date1.compareTo(Date2);
	}
	
}