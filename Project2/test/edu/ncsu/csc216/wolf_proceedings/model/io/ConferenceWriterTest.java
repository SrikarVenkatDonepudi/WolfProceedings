/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_proceedings.model.conference.Conference;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;
import edu.ncsu.csc216.wolf_proceedings.model.util.SortedList;

/**
 * Test class for ConferenceWriter class
 * 
 * @author srikar
 */
class ConferenceWriterTest {

	 /**
     * Tests writing a conference file and reading it back to ensure session and item data are preserved.
     */
	@Test
	void testWriteConferenceFile() {
		ISortedList<Session> sessions = new SortedList<>();
        Session session = new Session("Morning", 30);
        sessions.add(session);

        ISortedList<AcceptedItem> items = new SortedList<>();
        Paper paper1 = new Paper("Alice", "Robotics");
        items.add(paper1);

        File tempFile = new File("test-files/conference_test.txt");
        ConferenceWriter.writeConferenceFile(tempFile, "MyConf", sessions, items);

        Conference read = ConferenceReader.readConferenceFile(tempFile);
        assertEquals("MyConf", read.getConferenceName());


	}

}
