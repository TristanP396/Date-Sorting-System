/**
 * Date212List.java
 * 
 * Abstract base class representing a linked list of Date212 objects.
 * Provides common functionality for managing the list, including
 * appending dates and accessing the first and last nodes.
 * 
 * Author: Tristan Pimentel
 * Version: 1.0
 */

public abstract class Date212List{
	
	protected Date212Node first; //Pointer for first node
	protected Date212Node last; //Pointer for last node
	protected int length; //Length of list excluding dummy head
	
	//Constructor that initializes an empty list
	public Date212List() {
		first = new Date212Node(null);
		last = first;
		length = 0;
	}
	
	/**
     * Appends a Date212 object to the end of the list.
     *
     * @param data the Date212 object to append
     */
	public void append(Date212 data) {
		Date212Node newNode = new Date212Node(data);
		last.next = newNode;
		last = newNode;
		length++;
	}
	
	/**
     * Returns the first node in the list (dummy head node).
     *
     * @return the first Date212Node
     */
	public Date212Node getFirst() {
		return first;
	}
	
	/**
     * Returns the last node in the list.
     *
     * @return the last Date212Node
     */
	public Date212Node getLast() {
		return last;
	}
	
	/**
     * Returns the number of Date212 objects in the list.
     *
     * @return the length of the list (excluding dummy head)
     */
	public int getLength() {
		return length;
	}
}