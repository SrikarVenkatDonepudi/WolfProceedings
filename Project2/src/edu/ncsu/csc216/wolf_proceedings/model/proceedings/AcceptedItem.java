package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * Abstract class representing an item accepted for the conference.
 * Has an associated Session if assigned.
 * 
 * @author srikar
 */
public abstract class AcceptedItem implements Comparable<AcceptedItem> {
	/** Authors of the item */
	private String authors;
	/** Title of the item */
    private String title;
    /** Type of the item*/
    private String type;
    /** Duration in minutes */
    private int duration;
    /**Whether duration exists or not*/
    private boolean hasDuration;
    /** Assigned session, or null if unassigned */
    private Session selectedSession;
    /** Minimum allowed duration in minutes */
    public static final int MIN_DURATION = 5;
    /** Maximum allowed duration in minutes */
    public static final int MAX_DURATION = 120;

    /**
     * removes the session
     */
    public void removeSession() {
        this.selectedSession = null;
    }
    /**
     * Constructs an AcceptedItem.
     * @param authors Authors of the item
     * @param title Title of the item
     * @param type Type of the item
     * @param duration Duration of the item in minutes
     * @throws IllegalArgumentException thrown is author, title, type are null or empty or if duration is less than
     * min duration or more than max duration
     */
    public AcceptedItem(String authors, String title, String type, int duration) {
    	 if (authors == null || authors.isEmpty()) {
    	        throw new IllegalArgumentException("Invalid accepted item.");
    	    }
    	    if (title == null || title.isEmpty()) {
    	        throw new IllegalArgumentException("Invalid accepted item.");
    	    }
    	    if (type == null || type.isEmpty()) {
    	        throw new IllegalArgumentException("Invalid accepted item.");
    	    }
    	    if (duration < MIN_DURATION || duration > MAX_DURATION) {
    	        throw new IllegalArgumentException("Invalid accepted item.");
    	    }
        this.authors = authors;
        this.title = title;
        this.type = type;
        this.duration = duration;
        this.selectedSession = null;
    }

    /** 
     * Returns the authors. 
     * 
     * @return the authors
     */
    public String getAuthors() { 
    	return authors; }

    /**
     *  Sets the authors.
     *  
     *  @param authors the author of the item
     *  @throws IllegalArgumentException is item is invalid
     */
    public void setAuthors(String authors) { 
    	if (authors == null || authors.isEmpty()) {
            throw new IllegalArgumentException("Invalid accepted item.");
        }
        this.authors = authors;
        }

    /** 
     * Returns the title.
     * 
     * @return title the title
     */
    public String getTitle() { 
    	return title; }

    /** 
     * Sets the title.
     * 
     * @param title the title
     * @throws IllegalArgumentException if title is empty or null
     */
    public void setTitle(String title) { 
    	if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Invalid accepted item.");
        }
        this.title = title;
        }

    /** 
     * Returns the item type.
     * 
     * @return type the item type
     */
    public String getType() { 
    	return type; 
    	}

    /** 
     * Sets the item type.
     * 
     * @param type the item type
     * @throws IllegalArgumentException if item is invalid
     */
    public void setType(String type) { 
    	if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Invalid accepted item.");
        }
        this.type = type;
        }

    /** 
     * Returns duration.
     * 
     * @return duration the duration
     */
    public int getDuration() { 
    	return duration; }

    /** 
     * Sets the duration.
     * 
     * @param duration the duration
     * @throws IllegalArgumentException if not in duration
     */
    public void setDuration(int duration) { 
    	if (duration < MIN_DURATION || duration > MAX_DURATION) {
            throw new IllegalArgumentException("Invalid accepted item.");
        }
        this.duration = duration;
        }
    
    /**
     * Assigns a Session to this item.
     * Item must not already have a session. 
     * The session must be non-null and have sufficient capacity for this item's duration.
     * 
     * @param session the session to assign
     * @throws IllegalArgumentException if assignment is invalid (null, already assigned, or lacks capacity)
     */
    public void setSession(Session session) {
        if (session == null || selectedSession != null || session.getRemainingCapacity() < duration) {
            throw new IllegalArgumentException("Cannot add item.");
        }
        this.selectedSession = session;
    }

    /**
     * Assigns the item to a session.
     * @param session Session object
     * @throws IllegalArgumentException thrown if session is null
     */
    public void addSession(Session session) { 
    	if (session == null || session.getRemainingCapacity() < duration || this.selectedSession != null) {
            throw new IllegalArgumentException("Cannot add item.");
        }
        this.selectedSession = session; 
    }

    /**
     * Removes assigned session.
     * @param session Session to remove
     * @throws IllegalArgumentException is item cannot be added
     */
    public void removeSession(Session session) {
    	if (session == null) {
            throw new IllegalArgumentException("Cannot add item.");
        }
        if (this.selectedSession == session) {
        	this.selectedSession = null; 
        	}
    }

    /** 
     * Gets the assigned session.
     * 
     * @return the selected session
     */
    public Session getSession() {
    	return selectedSession;
    	}

    /**
     *  Compares to another AcceptedItem.
     *  
     *  @param other another AcceptedItem object
     *  @return negative if less, zero if equal, positive if greater
     */
    @Override
    public int compareTo(AcceptedItem other) {
        int authorCompare = this.authors.compareToIgnoreCase(other.authors);
        if (authorCompare != 0) {
            return authorCompare;
        }
        return this.title.compareToIgnoreCase(other.title);
    }
    
    
    /**
     * returns the string with duration
     * @return the duration
     */
    public boolean hasDuration() {
        return hasDuration;
    }

    /**
     * sets the duration 
     * @param flag sets the duration
     */
    public void setHasDuration(boolean flag) {
        this.hasDuration = flag;
    }

    /** 
     * Returns string representation.
     * @return string for data output 
     */
    @Override
    public String toString() {
        if (hasDuration) {
            return type + "|" + authors + "|" + title + "|" + duration;
        } else {
            return type + "|" + authors + "|" + title;
        }

    }
    
    /**
    * Returns the name of the assigned session, or "" if unassigned.
    * @return session name or empty string
    */
   public String getSessionName() {
       return selectedSession != null ? selectedSession.getName() : "";
   }
}
