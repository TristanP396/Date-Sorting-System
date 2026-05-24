/**
 * UnsortedDate212List.java
 * 
 * Represents a linked list of Date212 objects in the order they are added.
 * This list does not sort the dates; they are stored unsorted.
 * Extends the abstract Date212List class.
 * 
 * Author: Tristan Pimentel
 * Version: 1.0
 */

public class UnsortedDate212List extends Date212List{
	
	//Constructor that calls Date212List
	//Initializes list with dummy head and sets length to 0
	public UnsortedDate212List() {
		super();
	}
	
	/**
     * Adds a Date212 object to the end of the list.
     *
     * @param date the Date212 object to add
     */

	public void add(Date212 date) {
		super.append(date); 
	}
}