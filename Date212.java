/**
 * Date212.java
 * 
 * This class represents dates using day, month, and year as integers.
 * These integers are set to private
 * Provides methods get and set the dates, compare 2 dates
 * check equality of dates, and format dates into a readable string
 * 
 * Each date is constructed from a string in "yyyymmdd" format.
 * Invalid dates result in an exception
 * The compareTo method allows sorting of Date212 objects chronologically
 * from earliest to latest.
 * 
 * @author Tristan Pimentel
 * @version 4.0
 */

public class Date212{
	
	//Private instance variables
	private int day;
	private int month;
	private int year;
	
	/**
     * Constructor that creates a Date212 object from a string in yyyymmdd format.
     * Parses the string and assigns integer values to day, month, and year.
     * 
     * @param date The date string in yyyymmdd format
     * @throws IllegalDate212Exception if the date is invalid or improperly formatted
     */
	public Date212(String date){
		
		//Checks if the date is 8 digits
		if (date.length() != 8) {
			throw new IllegalDate212Exception (" Date must be 8 digits long");
		}
		
		try {
			//Parses the string dates into integers
			day = Integer.parseInt(date.substring(6));
			month = Integer.parseInt(date.substring(4,6));
			year = Integer.parseInt(date.substring(0,4));
		}
		catch (NumberFormatException e) {
			throw new IllegalDate212Exception(" is not a valid date");
		}
		
		//Checks if month number is valid between 1-12
		//and if day number is valid for corresponding month
		int [] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};		
		if (day > daysInMonth[month - 1] || month < 1 || month > 12) {
				throw new IllegalDate212Exception(" is not a valid date");
		}
		
	}
	
	 /**
     * Returns the day of the month.
     *
     * @return the day value
     */
	public int getday() {
		return day;
	}
	
	/**
     * Returns the month value.
     *
     * @return the month value
     */

	public int getmonth() {
		return month;
	}
	
	 /**
     * Returns the year value.
     *
     * @return the year value
     */
	public int getyear() {
		return year;
	}
	
    /**
     * Sets the day value.
     *
     * @param d the day to set
     */
    public void setday(int d) {
        day = d;
    }

    /**
     * Sets the month value.
     *
     * @param m the month to set
     */
    public void setmonth(int m) {
        month = m;
    }

    /**
     * Sets the year value.
     *
     * @param y the year to set
     */
    public void setyear(int y) {
        year = y;
    }

    
	/*
	 * Returns a string representation of date such as "March 2, 2005"
	 * 
	 * @return a human readable date string
	 */
	public String toString() {
		
		String[] Months = {"January", "February", "March", "April", "May", 
				"June", "July", "August", "September", "October", "November", "December"};
		
		String[] daysOfWeek = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
		
		//Variables for Zeller's Congruence 
		int adjYear;
		int k;
		int m;
		int j;
		if (month <= 2) {
			adjYear = year - 1;
			m = month + 12;
			k = adjYear % 100;
			j = adjYear / 100;
		}
		else {
			m = month;
			k = year % 100;
			j = year / 100;
		}

		//Zeller's congruence
		//Formula to find day of the week
		int h = (day + ((13 * (m + 1))/5) + k + k/4 + j/4 - 2 * j) % 7;
		
		//Safety check for dates that may return negative number
		if (h < 0) {
			h += 7;
		}
		return daysOfWeek[h] + ", " + Months[month-1] + " " + day + ", " + year;
	}
	
	/**
     * Checks if this date is equal to another Date212 object.
     * 
     * @param other Another Date212 object to compare
     * @return true if day, month, and year are all equal; false otherwise
     */

	public boolean equals(Date212 other) {
		if (other == null) {
			return false;
		}
		return (day == other.day && month == other.month && year == other.year);
	}
	
	/**
     * Compares this date to another Date212 object.
     * 
     * @param other Another Date212 object to compare
     * @return negative if this < other, positive if this > other, 0 if equal
     */
	public int compareTo(Date212 other) {
		
		//Compares year
		if (this.year != other.year) {
			return (this.year - other.year);
		}
		
		//Compares month
		if (this.month != other.month) {
			return (this.month - other.month);
		}
		
		//Compares day
		if (this.day != other.day) {
			return (this.day - other.day);
		}
		return 0; //Return 0 if dates are same
	} //int compareTo	
} //Class Date212