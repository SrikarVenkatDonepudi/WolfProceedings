/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.conference;

import java.io.File;
import java.util.List;

import edu.ncsu.csc216.wolf_proceedings.model.io.ConferenceWriter;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SortedList;

/**
 * Represents a conference containing sessions and accepted items.
 * 
 * @author srikar
 */
public class Conference {
	/**Conference name.*/
    private String conferenceName;
    /**	Tracks if the conference has unsaved changes.*/
    private boolean isChanged;
    /**Sorted list of sessions in the conference.*/
    private ISortedList<Session> sessions;
    /**Sorted list of accepted items  in the proceedings */
    private ISortedList<AcceptedItem> proceedings;

    /**
     * Constructs a Conference with a given name.
     * @param conferenceName the name of the conference
     * @throws IllegalArgumentException if name is invalid
     */
    public Conference(String conferenceName) {
    	if (conferenceName == null || conferenceName.trim().length() == 0) {
            throw new IllegalArgumentException("Invalid name.");
        }
        this.conferenceName = conferenceName;
        this.sessions = new SortedList<>(); 
        this.proceedings = new SortedList<>(); 
        this.isChanged = true;
    }

    /**
     * Saves the conference data to a file.
     * @param conferenceFile the file to write to
     */
    public void saveConference(File conferenceFile) {
    	ConferenceWriter.writeConferenceFile(conferenceFile, this.conferenceName, this.sessions, this.proceedings);
        isChanged = false;
    }

    /**
     * Gets the conference name.
     * @return name of the conference
     */
    public String getConferenceName() { return conferenceName; }

    /**
     * Sets the conference name.
     * @param conferenceName new conference name
     */
    public void setConferenceName(String conferenceName) { 
    	this.conferenceName = conferenceName; 
    	}

    /**
     * Checks if the conference has unsaved changes.
     * @return true if changed, false otherwise
     */
    public boolean isChanged() { 
    	return isChanged; 
    	}

    /**
     * Adds an accepted item to the conference proceedings.
     * @param item the accepted item
     * @throws NullPointerException the item is null
     * @throws IllegalArgumentException with "Invalid accepted item." if item is null or duplicate.
     */
    public void addAcceptedItem(AcceptedItem item) {
    	if (item == null) {
    		throw new NullPointerException("Accepted item cannot be null.");
        }
        for (int i = 0; i < proceedings.size(); i++) {
            AcceptedItem ai = proceedings.get(i);
            if (ai.getAuthors().equalsIgnoreCase(item.getAuthors())
                    && ai.getTitle().equalsIgnoreCase(item.getTitle())) {
                throw new IllegalArgumentException("Invalid accepted item.");
            }
        }
        try {
            proceedings.add(item);
            isChanged = true;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid accepted item.");
        }        
    }

    /**
     * Assigns an accepted item in proceedings to the given session.
     * @param sessionIdx the session index
     * @param itemIdx the item index
     * @throws IndexOutOfBoundsException thrown if sessionIdx or itemIdx is out of bounds.
     * @throws IllegalArgumentException thrown if session cannot accept item.
     */
    public void addItemToSession(int sessionIdx, int itemIdx) {
    	 if (sessionIdx < 0 || sessionIdx >= sessions.size()
    	            || itemIdx < 0 || itemIdx >= proceedings.size()) {
    	        throw new IndexOutOfBoundsException();
    	    }
    	    Session session = sessions.get(sessionIdx);
    	    AcceptedItem item = proceedings.get(itemIdx);

    	    try {
    	        session.addAcceptedItem(item); 
    	        isChanged = true;

    	    } catch (IllegalArgumentException e) {
    	        throw new IllegalArgumentException("Cannot add item.");
    	    }
    }
    
    
    
    /**
     * Sets the changed status of this conference.
     * @param changed change status
     */
    public void setChanged(boolean changed) {
    	this.isChanged = changed; 
    	}

    /**
     * Adds a session to this conference.
     * @param toAdd the session to add
     * @throws NullPointerException if tooAdd is null
     * @throws IllegalArgumentException if session is invalid
     * @return index or status
     */
    public int addSession(Session toAdd) { 
    	if (toAdd == null) {
            throw new NullPointerException("Session cannot be null.");
        }
        for (int i = 0; i < sessions.size(); i++) {
            if (sessions.get(i).getName().equalsIgnoreCase(toAdd.getName())) {
                throw new IllegalArgumentException("Invalid session.");
            }
        }
        sessions.add(toAdd);
        isChanged = true;
        for (int i = 0; i < sessions.size(); i++) {
            if (sessions.get(i).equals(toAdd)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Edits a session at the specified index.
     * @param idx index
     * @param toEdit the session to update
     * @throws IndexOutOfBoundsException if out of bounds
     * @throws NullPointerException if toEdit is null
     * @throws IllegalArgumentException if session is invalid
     * @return status code
     */
    public int editSession(int idx, Session toEdit) {
    	 if (idx < 0 || idx >= sessions.size()) {
    	        throw new IndexOutOfBoundsException();
    	    }
    	 
    	 if (toEdit == null) {
    	        throw new NullPointerException("Session cannot be null.");
    	 }
    	    Session original = sessions.get(idx);
    	    sessions.remove(idx);
    	    try {
    	        sessions.add(toEdit);
    	        isChanged = true;
    	        for (int i = 0; i < sessions.size(); i++) {
    	            if (sessions.get(i).equals(toEdit)) {
    	                return i;
    	            }
    	        }
    	        return -1;
    	    } catch (IllegalArgumentException e) {
    	        sessions.add(original);
    	        throw new IllegalArgumentException("Invalid session.");
    	    }
    }

    /**
     * Removes a session by index.
     * @param idx index of session to remove
     * @throws IndexOutOfBoundsException if out of bounds
     */
    public void removeSession(int idx) { 
    	if (idx < 0 || idx >= sessions.size()) {
            throw new IndexOutOfBoundsException();
        }
        sessions.remove(idx);
        isChanged = true;
    	}

    /**
     * Gets a session by its index.
     * @param idx session index
     * @throws IndexOutOfBoundsException if out of bounds
     * @return Session object
     */
    public Session getSession(int idx) {
    	 if (idx < 0 || idx >= sessions.size()) {
    	        throw new IndexOutOfBoundsException();
    	    }
    	    return sessions.get(idx);
    }

    /**
     * Adds an accepted item to the conference proceedings.
     * @param toAdd the item to add
     * @throws IllegalArgumentException is item is invalid
     */
    public void addAcceptedItemToAdd(AcceptedItem toAdd) {
    	 try {
    	        proceedings.add(toAdd);
    	        isChanged = true;
    	    } catch (IllegalArgumentException e) {
    	        throw new IllegalArgumentException("Invalid accepted item.");
    	    }
    }

    /**
     * Edits an accepted item in proceedings.
     * @param idx item index
     * @param toEdit updated AcceptedItem
     * @throws NullPointerException if item is null
     * @throws IndexOutOfBoundsException is out of bounds
     * @throws IllegalArgumentException If item is invalid
     */
    public void editAcceptedItem(int idx, AcceptedItem toEdit) {
    	if (idx < 0 || idx >= proceedings.size()) {
            throw new IndexOutOfBoundsException();
        }
    	
    	if (toEdit == null) {
            throw new NullPointerException("Accepted item cannot be null.");
    	}
        AcceptedItem original = proceedings.get(idx);
        proceedings.remove(idx);
        try {
            proceedings.add(toEdit);
            isChanged = true;
        } catch (IllegalArgumentException e) {
            proceedings.add(original);
            throw new IllegalArgumentException("Invalid accepted item.");
        }
    }

    /**
     * Removes an accepted item in proceedings by index.
     * @param idx item index
     * @throws IndexOutOfBoundsException if out of bounds
     */
    public void removeAcceptedItem(int idx) {
    	if (idx < 0 || idx >= proceedings.size()) {
            throw new IndexOutOfBoundsException();
        }
        proceedings.remove(idx);
        isChanged = true;
    }

    /**
     * Adds accepted item index to a session.
     * @param sessionIdx session index
     * @param itemIdx item index
     * @throws IndexOutOfBoundsException If out of bounds
     * @throws IllegalArgumentException if item can't be added
     */
    public void addToSession(int sessionIdx, int itemIdx) {
    	 if (sessionIdx < 0 || sessionIdx >= sessions.size() ||
    		        itemIdx < 0 || itemIdx >= proceedings.size()) {
    		        throw new IndexOutOfBoundsException();
    		    }
    		    Session session = sessions.get(sessionIdx);
    		    AcceptedItem item = proceedings.get(itemIdx);
    		    try {
    		        session.addAcceptedItem(item);
    		        isChanged = true;
    		    } catch (IllegalArgumentException e) {
    		        throw new IllegalArgumentException("Cannot add item.");
    		    }
    }

    /**
     * Removes accepted item from a session.
     * @param sessionIdx session index
     * @param itemIdx item index
     * @throws IndexOutOfBoundsException If out of bounds
     */
    public void removeFromSession(int sessionIdx, int itemIdx) {
    	if (sessionIdx < 0 || sessionIdx >= sessions.size()) {
            throw new IndexOutOfBoundsException();
        }
        Session session = sessions.get(sessionIdx);
        session.removeAcceptedItem(itemIdx);
        isChanged = true;
    }

    /**
     * Gets all sessions as a 2D String array.
     * @return session details
     */
    public String[][] getSessionsAsArray() { 
    	 String[][] array = new String[sessions.size()][3];
    	    for (int i = 0; i < sessions.size(); i++) {
    	        Session s = sessions.get(i);
    	        array[i][0] = s.getName();
    	        array[i][1] = Integer.toString(s.getDuration());
    	        array[i][2] = Integer.toString(s.getRemainingCapacity());
    	    }
    	    return array;
    }

    /**
     * Gets all accepted items in a session as a 2D String array.
     * @param sessionIdx session index
     * @return item details
     */
    public String[][] getAcceptedItemsInSessionAsArray(int sessionIdx) { 
    	 if (sessionIdx < 0 || sessionIdx >= sessions.size()) {
    	        throw new IndexOutOfBoundsException();
    	    }
    	    Session s = sessions.get(sessionIdx);
    	    List<AcceptedItem> items = s.getAcceptedItems();
    	    if (items == null) {
    	        // Return a zero-length array; no items
    	        return new String[0][4];
    	    }
    	    String[][] array = new String[items.size()][4];
    	    for (int i = 0; i < items.size(); i++) {
    	        AcceptedItem item = items.get(i);
    	        array[i][0] = item.getType();
    	        array[i][1] = item.getAuthors();
    	        array[i][2] = item.getTitle();
    	        array[i][3] = Integer.toString(item.getDuration());
    	    }
    	    return array;
    }

    /**
     * Gets all accepted items as a 2D String array.
     * @return item details
     */
    public String[][] getAcceptedItemsAsArray() { 
    	String[][] array = new String[proceedings.size()][5];
        for (int i = 0; i < proceedings.size(); i++) {
            AcceptedItem item = proceedings.get(i);
            array[i][0] = item.getType();
            array[i][1] = item.getAuthors();
            array[i][2] = item.getTitle();
            array[i][3] = Integer.toString(item.getDuration());
            array[i][4] = item.getSessionName() != null ? item.getSessionName() : "";
        }
        return array;
    	}

    /**
     * Removes an accepted item from a session by index.
     * Marks the conference as changed.
     *
     * @param sessionIdx index of the session in the sessions list
     * @param itemIdx index of the item to remove within the session
     * @throws IndexOutOfBoundsException if sessionIdx is invalid
     */
    public void removeItemFromSession(int sessionIdx, int itemIdx) {
        if (sessionIdx < 0 || sessionIdx >= sessions.size()) {
            throw new IndexOutOfBoundsException();
        }
        Session session = sessions.get(sessionIdx);
        session.removeAcceptedItem(itemIdx);
        isChanged = true;
    }
}

