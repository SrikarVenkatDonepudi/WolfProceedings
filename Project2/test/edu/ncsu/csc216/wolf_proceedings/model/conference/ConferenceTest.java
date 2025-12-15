/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.conference;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * Tests the conference class
 * 
 * @author srikar
 */
class ConferenceTest {

	/**
     * Tests the Conference constructor for valid input and exception on empty name.
     */
	@Test
	void testConference() {
		Conference c = new Conference("ICSAI");
	    assertEquals("ICSAI", c.getConferenceName());
	    assertTrue(c.isChanged());
	    Exception e = assertThrows(IllegalArgumentException.class, () -> {
	        new Conference("");
	    });
	    assertEquals("Invalid name.", e.getMessage());
	}

	/**
     * Tests the saveConference method to ensure file is saved and the changed flag is cleared.
     */
	@Test
	void testSaveConference() {
		Conference c = new Conference("SaveMe");
	    File temp = new File("test_save.dat");
	    c.saveConference(temp);
	    assertFalse(c.isChanged());
	    temp.delete(); 
	}

	/**
     * Tests getting and setting the conference name.
     */
	@Test
	void testGetConferenceName() {
		 Conference c = new Conference("A");
		    assertEquals("A", c.getConferenceName());
		    c.setConferenceName("B");
		    assertEquals("B", c.getConferenceName());
	}
	
	/**
     * Tests the isChanged and setChanged methods to confirm change tracking.
     */
	@Test
	void testIsChangedAndSetChanged() {
	    Conference c = new Conference("X");
	    assertTrue(c.isChanged());
	    c.setChanged(false);
	    assertFalse(c.isChanged());
	}

	/**
     * Tests data retrieval as arrays for sessions and accepted items, and session assignment of an item.
     */
	@Test
	void testGetSessionsAndAcceptedItemsArrays() {
	    Conference c = new Conference("ArrTest");
	    Session s = new Session("Fast", 30);
	    c.addSession(s);

	    Paper p = new Paper("Henry", "Automation");
	    c.addAcceptedItem(p);

	    c.addItemToSession(0, 0);

	    String[][] sessionsArr = c.getSessionsAsArray();
	    assertEquals("Fast", sessionsArr[0][0]);
	    assertEquals("30", sessionsArr[0][1]);

	    String[][] itemsArr = c.getAcceptedItemsAsArray();
	    assertEquals("Henry", itemsArr[0][1]);
	}

	/**
     * Tests editing and removing accepted items in the proceedings list.
     */
	@Test
	void testEditRemoveAcceptedItem() {
	    Conference c = new Conference("EditDel");
	    Paper p1 = new Paper("X", "T");
	    c.addAcceptedItem(p1);

	    Paper p2 = new Paper("Y", "Z");
	    c.addAcceptedItem(p2);

	    Paper newp1 = new Paper("X", "T", 20);
	    c.editAcceptedItem(0, newp1);
	    assertEquals("20", c.getAcceptedItemsAsArray()[0][3]);

	    c.removeAcceptedItem(0);
	    assertEquals("Y", c.getAcceptedItemsAsArray()[0][1]);
	}

	/**
     * Tests editing a session, validating update and retrieval logic.
     */
	@Test
	void testEditSession() {
	    Conference c = new Conference("EditTest");
	    Session original = new Session("S1", 30);
	    c.addSession(original);

	    Session updated = new Session("S2", 25);
	    int idx = c.editSession(0, updated);
	    assertEquals("S2", c.getSession(idx).getName());

	}

	/**
     * Tests retrieving a session by index after addition.
     */
	@Test
	void testGetSession() {
	    Conference c = new Conference("GetTest");
	    Session s1 = new Session("SessionA", 10);
	    c.addSession(s1);

	}

	/**
     * Tests adding an accepted item using addAcceptedItemToAdd and verifies its presence.
     */
	@Test
	void testAddAcceptedItemToAdd() {
	    Conference c = new Conference("AddTest");
	    Paper p = new Paper("Jenny", "Robotics");
	    c.addAcceptedItemToAdd(p);

	    String[][] arr = c.getAcceptedItemsAsArray();
	    assertEquals("Jenny", arr[0][1]); 

	}
	
	/**
     * Tests adding an item to a session and checks correct session assignment.
     */
	@Test
	void testAddToSession() {
	    Conference c = new Conference("AddTest");
	    Session s = new Session("Morning", 30);
	    Paper p = new Paper("Alice", "AI");
	    c.addSession(s);
	    c.addAcceptedItemToAdd(p);

	    c.addToSession(0, 0);
	    assertEquals(s, p.getSession());
	   
	}

	/**
     * Tests removing an item from a session, ensuring session assignment is nullified.
     */
	@Test
	void testRemoveFromSession() {
	    Conference c = new Conference("RemoveTest");
	    Session s = new Session("PM", 40);
	    Paper p = new Paper("Bob", "ML");
	    c.addSession(s);
	    c.addAcceptedItemToAdd(p);
	    c.addToSession(0, 0);

	    c.removeFromSession(0, 0);
	    assertNull(p.getSession());

	}

	/**
     * Tests conversion of sessions list to a 2D array for multiple sessions.
     */
	@Test
	void testGetSessionsAsArray() {
	    Conference c = new Conference("ArrTest");
	    Session s1 = new Session("Day", 45);
	    Session s2 = new Session("Eve", 30);
	    c.addSession(s1);
	    c.addSession(s2);

	    String[][] arr = c.getSessionsAsArray();
	    assertEquals("Day", arr[0][0]);
	    assertEquals("45", arr[0][1]);
	    assertEquals("Eve", arr[1][0]);
	}

	/**
     * Tests out-of-bounds error handling for getAcceptedItemsInSessionAsArray.
     */
	 @Test
	    void testGetAcceptedItemsInSessionAsArrayIndexOutOfBounds() {
	        Conference c = new Conference("ConfB");
	        assertThrows(IndexOutOfBoundsException.class,
	            () -> c.getAcceptedItemsInSessionAsArray(0));
	        Session s = new Session("Beta", 45);
	        c.addSession(s);
	        assertThrows(IndexOutOfBoundsException.class,
	            () -> c.getAcceptedItemsInSessionAsArray(-1));
	        assertThrows(IndexOutOfBoundsException.class,
	            () -> c.getAcceptedItemsInSessionAsArray(1));
	    }
	 
	 /**
	  * Tests removing the last item from a session and checks that the returned array is empty.
	  */
	 @Test
	 void testRemoveLastItemFromSession() {
	     Conference c = new Conference("Test");
	     Session s = new Session("S", 20);
	     Paper p = new Paper("A", "T");
	     c.addSession(s);
	     c.addAcceptedItemToAdd(p);
	     c.addToSession(0, 0);
	     c.removeItemFromSession(0, 0);

	     String[][] arr = c.getAcceptedItemsInSessionAsArray(0);
	     assertNotNull(arr); 
	     assertEquals(0, arr.length); 
	 }
	 
	 /**
	  * Tests removing sessions by index and verifies session list size and elements after removal.
	  */
	 @Test
	 void testRemoveSession() {
	     Conference c = new Conference("TestConf");
	     Session s1 = new Session("S1", 30);
	     Session s2 = new Session("S2", 45);
	     c.addSession(s1);
	     c.addSession(s2);

	     c.removeSession(1);
	     assertEquals(1, c.getSessionsAsArray().length);
	     assertEquals("S1", c.getSessionsAsArray()[0][0]);

	     c.removeSession(0);
	     assertEquals(0, c.getSessionsAsArray().length);
	 }

	 /**
	  * Tests getAcceptedItemsInSessionAsArray for an empty session, expecting a zero-length array.
	  */
	 @Test
	 void testAcceptedItemsInSessionAsArrayEmptySession() {
	     Conference c = new Conference("Conf");
	     Session s = new Session("Session1", 20);
	     c.addSession(s);

	     String[][] arr = c.getAcceptedItemsInSessionAsArray(0);
	     assertNotNull(arr); 
	     assertEquals(0, arr.length); 
	 }
	 
	 /**
	  * Tests editSession method for valid editing, index out-of-bounds, and null input handling.
	  */

	 @Test
	 void testEditSession1() {
	     Conference c = new Conference("Test");
	     Session s1 = new Session("Morning", 60);
	     c.addSession(s1);

	     Session s2 = new Session("Afternoon", 90);
	     int idx = c.editSession(0, s2);
	     assertEquals("Afternoon", c.getSession(idx).getName());
	     assertEquals(0, idx);

	     assertThrows(IndexOutOfBoundsException.class, () ->
	         c.editSession(-1, new Session("Invalid", 30)));

	     assertThrows(IndexOutOfBoundsException.class, () ->
	         c.editSession(5, new Session("Invalid", 30)));

	     assertThrows(NullPointerException.class, () -> c.editSession(0, null));

	 }

	 /**
	  * Tests editSession for detection of duplicate session names, expecting IllegalArgumentException.
	  */
	 @Test
	 void testEditSessionIAE() {
	     Conference c = new Conference("Test");
	     Session s1 = new Session("Alpha", 10);
	     Session s2 = new Session("Beta", 15);
	     c.addSession(s1);
	     c.addSession(s2);

	     Session duplicate = new Session("Beta", 20); 
	     Exception e = assertThrows(IllegalArgumentException.class, () -> c.editSession(0, duplicate));
	     assertEquals("Invalid session.", e.getMessage());
	 }
	
	 /**
	  * Tests editing accepted items in the proceedings for updates, errors, and duplicates.
	  */
	 @Test
	 void testEditAcceptedItem() {
	     Conference c = new Conference("EditProceedings");
	     Paper p1 = new Paper("Alice", "AI", 20);
	     Paper p2 = new Paper("Bob", "ML", 30);
	     c.addAcceptedItemToAdd(p1);
	     c.addAcceptedItemToAdd(p2);


	     Paper updated = new Paper("Alice", "AI", 35);
	     c.editAcceptedItem(0, updated);
	     String[][] arr = c.getAcceptedItemsAsArray();
	     assertEquals("35", arr[0][3]); 
	     assertEquals("Bob", arr[1][1]); 

	     assertThrows(IndexOutOfBoundsException.class, () -> c.editAcceptedItem(-1, updated));
	     assertThrows(IndexOutOfBoundsException.class, () -> c.editAcceptedItem(2, updated));
	     assertThrows(NullPointerException.class, () -> c.editAcceptedItem(0, null));

	     Paper duplicate = new Paper("Bob", "ML", 40);
	     Exception e = assertThrows(IllegalArgumentException.class, () -> c.editAcceptedItem(0, duplicate));
	     assertEquals("Invalid accepted item.", e.getMessage());
	 }
	 

}
