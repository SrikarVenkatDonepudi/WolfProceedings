/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * Tests for acceptedItem class
 * 
 *  @author srikar
 */
class AcceptedItemTest {

	/**
     * Tests removing the session assignment from an accepted item.
     */
	@Test
	void testRemoveSession() {
		 Paper item = new Paper("Alice", "Title", 15);
		    Session session = new Session("Session1", 30);
		    item.setSession(session);   
		    assertEquals(session, item.getSession());
		    item.removeSession();   
		    assertNull(item.getSession());
	}


	/**
     * Tests setting the title, including a check for invalid (empty) value exception.
     */
	@Test
	void testSetTitle() {
		Paper item = new Paper("Alice", "Title", 15);
	    item.setTitle("New");
	    assertEquals("New", item.getTitle());

	    Exception e = assertThrows(IllegalArgumentException.class, () -> {
	        item.setTitle("");
	    });
	    assertEquals("Invalid accepted item.", e.getMessage());
	}


	/**
     * Tests setting the type, including a check for invalid (empty) value exception.
     */
	@Test
	void testSetType() {
		 Paper item = new Paper("Alice", "Title", 15);
		    item.setType("Panel");
		    assertEquals("Panel", item.getType());

		    Exception e = assertThrows(IllegalArgumentException.class, () -> {
		        item.setType("");
		    });
		    assertEquals("Invalid accepted item.", e.getMessage());
	}


	/**
     * Tests setting the duration, including attempt to set too-large duration which should fail.
     */
	@Test
	void testSetDuration() {
		Paper item = new Paper("Alice", "Title", 15);
	    item.setDuration(20);
	    assertEquals(20, item.getDuration());

	    Exception e = assertThrows(IllegalArgumentException.class, () -> {
	        item.setDuration(1000);
	    });
	    assertEquals("Invalid accepted item.", e.getMessage());
	}

	/**
     * Tests assigning a session to an accepted item.
     */
	@Test
	void testAddSession() {
		Paper item = new Paper("Alice", "Title", 15);
	    Session session = new Session("Session1", 30);
	    item.addSession(session);
	    assertEquals(session, item.getSession());
	}

	 /**
     * Tests removing a session assignment from an accepted item using the session argument.
     */
	@Test
	void testRemoveSessionSession() {
		 Paper item = new Paper("Alice", "Title", 15);
		    Session session = new Session("Session1", 30);
		    item.setSession(session);
		    assertEquals(session, item.getSession());
		    item.removeSession(session);
		    assertNull(item.getSession());
	}


	 /**
     * Tests the compareTo method for sorting accepted items by author and title.
     */
	 @Test
	    void testCompareTo() {
	        Paper a1 = new Paper("Alice", "FM", 15);
	        Paper a2 = new Paper("Bob", "FM", 15);
	        Paper a3 = new Paper("Alice", "FM", 15);
	        Paper a4 = new Paper("Alice", "AI", 15);

	        assertTrue(a1.compareTo(a2) < 0);
	        assertTrue(a2.compareTo(a1) > 0);
	        assertEquals(0, a1.compareTo(a3));
	        assertTrue(a4.compareTo(a1) < 0);
	        assertTrue(a1.compareTo(a4) > 0);
	    }

	 /**
	     * Tests the output formatting of an accepted item (toString).
	     */
	@Test
	void testToString() {
		Paper item = new Paper("Alice", "Formal Methods", 15);
        String expected = "Paper|Alice|Formal Methods|15";
        assertEquals(expected, item.toString());
	}
	
	@Test
	void testAcceptedItemConstructorExceptions() {
	    Exception ex1 = assertThrows(IllegalArgumentException.class, () -> new Paper(null, "Title", 10));
	    assertEquals("Invalid accepted item.", ex1.getMessage());

	    Exception ex2 = assertThrows(IllegalArgumentException.class, () -> new Paper("", "Title", 10));
	    assertEquals("Invalid accepted item.", ex2.getMessage());

	    Exception ex3 = assertThrows(IllegalArgumentException.class, () -> new Paper("Author", null, 10));
	    assertEquals("Invalid accepted item.", ex3.getMessage());

	    Exception ex4 = assertThrows(IllegalArgumentException.class, () -> new Paper("Author", "", 10));
	    assertEquals("Invalid accepted item.", ex4.getMessage());

	    Exception ex5 = assertThrows(IllegalArgumentException.class, () -> new Paper("Author", "Title", 3));
	    assertEquals("Invalid accepted item.", ex5.getMessage());

	    Exception ex6 = assertThrows(IllegalArgumentException.class, () -> new Paper("Author", "Title", 500));
	    assertEquals("Invalid accepted item.", ex6.getMessage());
	}
	

	@Test
	void testSetAuthors() {
	    Paper item = new Paper("Alice", "Title", 15);
	    item.setAuthors("Bob");
	    assertEquals("Bob", item.getAuthors());

	    Exception e1 = assertThrows(IllegalArgumentException.class, () -> item.setAuthors(""));
	    assertEquals("Invalid accepted item.", e1.getMessage());

	    Exception e2 = assertThrows(IllegalArgumentException.class, () -> item.setAuthors(null));
	    assertEquals("Invalid accepted item.", e2.getMessage());
	}
}
