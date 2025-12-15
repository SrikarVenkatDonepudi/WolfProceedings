/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.session;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;

/**
 * test cases for session
 * 
 * @author srikar
 */
class SessionTest {

	/**
     * Tests the constructor for Session,
     * verifying name, duration, and initial item list size.
     */
	@Test
	void testSession() {
		 Session s = new Session("Morning", 30);
		    assertEquals("Morning", s.getName());
		    assertEquals(30, s.getDuration());
		    assertEquals(0, s.getItemList().size());

	}

	/**
     * Tests setting the session name correctly as well as
     * handling invalid names. Expects exception on empty string.
     */
	@Test
	void testSetName() {
		Session s = new Session("Backup", 30);
	    s.setName("Primary");
	    assertEquals("Primary", s.getName());
	    Exception e = assertThrows(IllegalArgumentException.class, () -> {
	        s.setName("");
	    });
	    assertEquals("Invalid session.", e.getMessage());
	}

	

	/**
     * Tests setting the session duration within valid bounds,
     * and confirms an exception is thrown for out-of-bounds duration.
     */
	@Test
	void testSetDuration() {
		Session s = new Session("Short", 10);
	    s.setDuration(25);
	    assertEquals(25, s.getDuration());
	    Exception e = assertThrows(IllegalArgumentException.class, () -> {
	        s.setDuration(200); // Too large
	    });
	    assertEquals("Invalid session.", e.getMessage());
	}
	
	/**
     * Tests removal of accepted items from the session,
     * and verifies session assignment is cleared from the item.
     */
	@Test
	void testRemoveAcceptedItem() {
		Session s = new Session("RemoveTest", 20);
	    Paper p = new Paper("A", "T");
	    s.addAcceptedItem(p);
	    assertEquals(1, s.getItemList().size());
	    s.removeAcceptedItem(0); 
	    assertEquals(0, s.getItemList().size());
	    assertNull(p.getSession()); 

	 
	}

	

}
