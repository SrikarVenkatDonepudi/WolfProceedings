/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.session;

import java.util.List;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISwapList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SwapList;

/**
 * Represents a conference session. the functions of adding, editing and removing items are done in the sessions 
 * 
 * @author srikar
 */
public class Session implements Comparable<Session> {
	/**List for storing accepted items in this session.*/
    private List<AcceptedItem> acceptedItems; 
    /** Name of this session. */
	private String name;
	/** Total allowed duration for this session, in minutes. */
	private int duration;
	/**Internal swap-enabled list storing the accepted items for this session.*/
    private ISwapList<AcceptedItem> itemList; 
    /** Minimum allowed duration for a session */
    public static final int MIN_DURATION = 5;
    /** Maximum allowed duration for a session */
    public static final int MAX_DURATION = 120;

    /**
     * Constructs a Session with the given name and duration.
     * @param name Name of the session
     * @param duration Duration of the session in minutes
     * @throws IllegalArgumentException if session or duration is invalid
     */
    public Session(String name, int duration) {
    	 if (name == null || name.isEmpty()) {
    	        throw new IllegalArgumentException("Invalid session.");
    	    }
    	    if (duration < MIN_DURATION || duration > MAX_DURATION) {
    	        throw new IllegalArgumentException("Invalid session.");
    	    }
        this.name = name;
        this.duration = duration;
        this.itemList = new SwapList<AcceptedItem>(); 
    }

    /**
     * Gets the name of the session.
     * @return session name
     */
    public String getName() {
    	return name; 
    	}

    /**
     * Sets the session name.
     * @param name the session name
     * @throws IllegalArgumentException if name is null or empty
     */
    public void setName(String name) { 
    	if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Invalid session.");
        }
        this.name = name;
    	}

    /**
     * Gets the session duration.
     * @return session duration in minutes
     */
    public int getDuration() { 
    	return duration;
    	}

    /**
     * Sets the session duration, which must be between MIN_DURATION and MAX_DURATION inclusive.
     * 
     * @param duration the duration to set in minutes
     * @throws IllegalArgumentException if duration is out of bounds
     */
    public void setDuration(int duration) { 
    	if (duration < MIN_DURATION || duration > MAX_DURATION) {
            throw new IllegalArgumentException("Invalid session.");
        }
        this.duration = duration;
        }

    /**
     * Gets the item list for this session.
     * @return ISwapList of AcceptedItem
     */
    public ISwapList<AcceptedItem> getItemList() {
    	return itemList; }

    /**
     * Adds an AcceptedItem to this session.
     * @param item item to add
     * @throws IllegalArgumentException if there is no remaining capacity or item cannot be added
     */
    public void addAcceptedItem(AcceptedItem item) {
    	if (item == null || getRemainingCapacity() < item.getDuration()) {
            throw new IllegalArgumentException("Cannot add item.");
        }
        item.setSession(this); 
        itemList.add(item);
    }

    /**
     * Removes an AcceptedItem at the given index.
     * @param idx index to remove
     */
    public void removeAcceptedItem(int idx) {
    	AcceptedItem item = itemList.remove(idx);
        if (item != null) {
            item.removeSession();
        }
    }

    /**
     * Gets the remaining capacity in minutes for this session.
     * @return remaining capacity
     */
    public int getRemainingCapacity() { 
    	int used = 0;
        for (int i = 0; i < itemList.size(); i++) {
            used += itemList.get(i).getDuration();
        }
        return duration - used;
    }

    /**
     * Compares this session to another session.
     * @param other other session
     * @return comparison result
     */
    public int compareTo(Session other) { 
    	return this.name.compareToIgnoreCase(other.name);	
    }

    /**
     * Returns a string representation of the session.
     * @return string representation
     */
    public String toString() { 
    	return name + "\t" + duration;
    }
    

    /**
     * Returns the list of accepted items for this session.
     *
     * @return list of accepted items
     */
    public List<AcceptedItem> getAcceptedItems() {
        return acceptedItems;
    }
    
}
