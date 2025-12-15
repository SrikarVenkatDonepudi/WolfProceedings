/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class for panel class
 * 
 * @author srikar
 */
class PanelTest {

	/**
	 * Tests the construction and default attributes of a Panel accepted item.
	 * Verifies author, title, type, default duration, and output formatting.
	 */
	@Test
	void testPanel() {
		 Panel panel = new Panel("Carol", "Distributed Systems");
		    assertEquals("Carol", panel.getAuthors());
		    assertEquals("Distributed Systems", panel.getTitle());
		    assertEquals("Panel", panel.getType());
		    assertEquals(75, panel.getDuration());

		   
	}

}
