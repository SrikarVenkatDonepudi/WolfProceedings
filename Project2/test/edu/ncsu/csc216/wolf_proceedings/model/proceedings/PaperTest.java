/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class for paper class
 * 
 * @author srikar
 */
class PaperTest {

	/**
     * Tests the output formatting of a Paper item using toString.
     */
	@Test
	void testToString() {
	    Paper p = new Paper("Alice", "Formal Methods");
	    String expected = "Paper|Alice|Formal Methods|15"; 
	    assertEquals(expected, p.toString());
	}
	/**
     * Tests constructing a Paper with authors and title,
     * and verifies default type and duration.
     */
	@Test
	void testPaperStringString() {
		Paper p = new Paper("Bob", "Title");
	    assertEquals("Bob", p.getAuthors());
	    assertEquals("Title", p.getTitle());
	    assertEquals("Paper", p.getType());
	    assertEquals(15, p.getDuration());

	}

	/**
     * Tests constructing a Paper with authors, title, and custom duration.
     * Verifies field values and default type.
     */
	@Test
	void testPaperStringStringInt() {
		Paper p = new Paper("Ada", "Something", 17);
	    assertEquals("Ada", p.getAuthors());
	    assertEquals("Something", p.getTitle());
	    assertEquals("Paper", p.getType());
	    assertEquals(17, p.getDuration());
	}

	

}
