/**
 * IllegalDate212Exceptiob.java
 * 
 * Custom exception for invalid Date212 strings.
 * 
 * Thrown when a date string does not meet the required yyyymmdd format
 * or contains invalid day or month values.
 * Extends IllegalArgumentException.
 * 
 * Author: Tristan Pimentel
 * Version: 1.0
 */
public class IllegalDate212Exception extends IllegalArgumentException{
    public IllegalDate212Exception(String message) {
        super(message); // Passes the custom message to the superclass
    }
}
