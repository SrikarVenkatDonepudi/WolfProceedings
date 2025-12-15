package edu.ncsu.csc216.wolf_proceedings.model.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.util.Scanner;

import edu.ncsu.csc216.wolf_proceedings.model.conference.Conference;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.AcceptedItem;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.LightningTalk;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Panel;
import edu.ncsu.csc216.wolf_proceedings.model.proceedings.Paper;
import edu.ncsu.csc216.wolf_proceedings.model.session.Session;

/**
 * Reads conference files and processes input.
 * 
 * @author srikar
 */
public class ConferenceReader {
    /**
     * Reads a conference from file.
     * @param conferenceFile file to read from
     * @throws IllegalArgumentException if the file cannot be loaded
     * @return Conference object
     */
	public static Conference readConferenceFile(File conferenceFile) {
        StringBuilder allText = new StringBuilder();
        Conference conference;
        try (Scanner fileReader = new Scanner(new FileInputStream(conferenceFile))) {
            while (fileReader.hasNextLine()) {
                allText.append(fileReader.nextLine()).append("\n");
            }
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Unable to load file.");
        }

        String[] lines = allText.toString().split("\\r?\\n", 2);
        conference = new Conference(lines[0].trim());
        String remainder = lines.length > 1 ? lines[1] : "";

        String[] tokens = remainder.split("\\r?\\n[#]");
        for (String block : tokens) {
            block = block.trim();
            if (block.isEmpty()) continue;
            if (block.startsWith("+++")) {

                for (String item : block.split("\\r?\\n[*]")) {
                    item = item.replaceFirst("\\*?\\+?\\+?\\+", "").trim();
                    AcceptedItem ai = processAcceptedItem(item);
                    if (ai != null) {
                        conference.addAcceptedItem(ai);
                    }
                }
            } else {
                processSession(conference, block);
            }
        }

        conference.setChanged(false);
        return conference;
    }

    /**
     * Processes session information for a conference.
     * @param conference Conference object
     * @param sessionText session data
     * @throws IllegalArgumentException if the file cannot be loaded
     * @return Session object
     */
	private static Session processSession(Conference conference, String sessionText) {
        Scanner sessionScanner = new Scanner(sessionText);
        if (!sessionScanner.hasNextLine()) {
            sessionScanner.close();
            return null;
        }

        String sessionHeader = sessionScanner.nextLine().trim();
        if (sessionHeader.startsWith("#")) {
            sessionHeader = sessionHeader.substring(1).trim();
        }

        String[] headerParts = sessionHeader.split(",");
        if (headerParts.length < 2) {
            sessionScanner.close();
            return null; 
        }

        String sessionName = headerParts[0].trim();
        int duration;
        try {
            duration = Integer.parseInt(headerParts[1].trim());
        } catch (NumberFormatException e) {
            sessionScanner.close();
            return null; 
        }
        if (sessionName.isEmpty() || duration < Session.MIN_DURATION || duration > Session.MAX_DURATION) {
            sessionScanner.close();
            return null; 
        }

        Session session;
        try {
            session = new Session(sessionName, duration);
        } catch (IllegalArgumentException e) {
            sessionScanner.close();
            return null;
        }
        conference.addSession(session);
        sessionScanner.useDelimiter("\\r?\\n[*]");
        while (sessionScanner.hasNext()) {
            String itemLine = sessionScanner.next().replaceFirst("\\*", "").trim();
            if (itemLine.isEmpty()) continue;
            AcceptedItem item = processAcceptedItem(itemLine);
            if (item != null) {
                try {
                    session.addAcceptedItem(item);
                    conference.addAcceptedItem(item);
                } catch (IllegalArgumentException ex) {
                	 // Empty catch block.
                }
            }
        }
        sessionScanner.close();
        return session;
    }

    /**
     * Processes accepted item text.
     * @param acceptedItemText item text line
     * @return AcceptedItem object
     */
	 private static AcceptedItem processAcceptedItem(String acceptedItemText) {
	        String[] parts = acceptedItemText.split("\\|");
	        if (parts.length < 3) return null;
	        String type = parts[0].trim();
	        String authors = parts[1].trim();
	        String title = parts[2].trim();
	        int duration = 0;
	        if (parts.length > 3) {
	            try {
	                duration = Integer.parseInt(parts[3].trim());
	            } catch (Exception e) {
	                duration = 0;
	            }
	        }

	        switch (type) {
	            case "Paper":
	                if (duration > 0) {
	                    return new Paper(authors, title, duration);
	                } else {
	                    return new Paper(authors, title);
	                }
	            case "LightningTalk":
	                return new LightningTalk(authors, title);
	            case "Panel":
	                return new Panel(authors, title);
	            default:
	                return null;
	        }
	    }
}