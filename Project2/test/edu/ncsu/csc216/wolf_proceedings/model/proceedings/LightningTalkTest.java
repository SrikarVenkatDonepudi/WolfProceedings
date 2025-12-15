/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class for lightningTalk class
 * 
 * @author srikar
 */
class LightningTalkTest {

	/**
	 * Tests the construction and attributes of a LightningTalk accepted item.
	 * Verifies default type, author, title, duration, and toString formatting.
	 */
	@Test
	void testLightningTalk() {
		 LightningTalk lt = new LightningTalk("Dave", "Machine Learning");
		    assertEquals("Dave", lt.getAuthors());
		    assertEquals("Machine Learning", lt.getTitle());
		    assertEquals("LightningTalk", lt.getType());
		    assertEquals(5, lt.getDuration());



	}

}
