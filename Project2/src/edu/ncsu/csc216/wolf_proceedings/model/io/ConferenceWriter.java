/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.io;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;
import edu.ncsu.csc216.wolf_proceedings.model.util.ISortedList;

/**
 * Writes conference data to file.
 * 
 * @author srikar
 */
public class ConferenceWriter  {
    /**
     * Writes a conference to a file.
     * @param conferenceFile file to write to
     * @param conferenceName conference name
     * @param sessions sorted list of Session objects
     * @param proceedings sorted list of AcceptedItem objects
     * @throws IllegalArgumentException if the file cannot be saved
     */
    public static void writeConferenceFile(File conferenceFile, String conferenceName,
    		 ISortedList<Session> sessions, ISortedList<AcceptedItem> proceedings) {
        try (PrintWriter out = new PrintWriter(new FileWriter(conferenceFile))) {
            out.println(conferenceName);

            for (int i = 0; i < sessions.size(); i++) {
                Session session = sessions.get(i);
                out.println("# " + session.getName() + ", " + session.getDuration());
                for (AcceptedItem item : session.getItemList()) {
                    out.println("*" + item.toString());
                }
            }

            boolean wroteUnassigned = false;
            for (int i = 0; i < proceedings.size(); i++) {
                AcceptedItem item = proceedings.get(i);
                if (item.getSession() == null) {
                    if (!wroteUnassigned) {
                        out.println("+++ Proceedings"); 
                        wroteUnassigned = true;
                    }
                    out.println("*" + item.toString());
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to save file.");
        }
    }    
}

