/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.conference.Conference;

/**
 * test class for conferenceReader class
 * 
 * @author srikar
 */
class ConferenceReaderTest {

	/**
     * Tests file reading logic with a sample input, confirming the conference name and accepted item parsing.
     */
	@Test
	void testReadConferenceFile() throws Exception {
		File testFile = new File("test-files/conference10.txt");
	    testFile.getParentFile().mkdirs();
	    PrintWriter out = new PrintWriter(testFile);
	    out.println("Wolf Proceedings 2026");
	    out.println("# +++");
	    out.println("*LightningTalk\tKevin Lin\tTransitioning From Peer Instruction to POGIL with Guided Lecture Notes\tExtra Item as Possible Session Name");
	    out.close();

	    Conference conf = ConferenceReader.readConferenceFile(testFile);
	    assertEquals("Wolf Proceedings 2026", conf.getConferenceName());


	}
	
	/**
	 * Test for when File is not found 
	 */
	 @Test
	    void testReadConferenceFileFileNotFound() {

	        File missingFile = new File("test-files/does_not_exist.txt");
	        if (missingFile.exists()) {
	            assertTrue(missingFile.delete());
	        }

	        Exception e = assertThrows(IllegalArgumentException.class, () -> {
	            ConferenceReader.readConferenceFile(missingFile);
	        });
	        assertEquals("Unable to load file.", e.getMessage());
	    }

	 /**
	  * Tests parsing of blank blocks and accepted items from a conference file.
	  * @throws Exception if it fails
	  */
	  @Test
	   void testBlockSkippingAndAcceptedItemsProcessing() throws Exception {
	       File testFile = new File("test-files/conference.txt");

	       PrintWriter out = new PrintWriter(testFile);
	       out.println("Wolf Proceedings 2028");
	       out.println("#");
	       out.println("   "); 
	       out.println("# +++");
	       out.println("*Paper|Amy|Logic in Practice|15");
	       out.println("*Panel|Ben|Next Steps of AI");
	       out.println("*LightningTalk|Chris|Tips For Java");
	       out.close();
           Conference conf = ConferenceReader.readConferenceFile(testFile);
	        
	        assertEquals("Wolf Proceedings 2028", conf.getConferenceName());
	        String[][] items = conf.getAcceptedItemsAsArray();
	        assertEquals(3, items.length);
	        assertEquals("Paper", items[0][0]);
	        assertEquals("Amy", items[0][1]);
	        assertEquals("Logic in Practice", items[0][2]);
	        assertEquals("15", items[0][3]);

	        assertEquals("Panel", items[1][0]);
	        assertEquals("Ben", items[1][1]);
	        assertEquals("Next Steps of AI", items[1][2]);

	        assertEquals("LightningTalk", items[2][0]);
	        assertEquals("Chris", items[2][1]);
	        assertEquals("Tips For Java", items[2][2]);

	        assertTrue(testFile.delete());
	    }

}
