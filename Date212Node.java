/**
 * Date212Node.java
 * 
 * Node class for storing a Date212 object in a linked list.
 * Each node contains a Date212 object and a reference to the next node.
 * 
 * Author: Tristan Pimentel
 * Version: 1.0
 */

public class Date212Node{
	
	//Date212 object are stored here
	protected Date212 data;
	//Pointer to next node
	protected Date212Node next; 
	
	/**
     * Constructs a Date212Node with the given Date212 object.
     * The next pointer is initialized to null.
     *
     * @param d the Date212 object to store in this node
     */
	public Date212Node(Date212 d) {
		data = d; //Stores date
		next = null; 
	}
}