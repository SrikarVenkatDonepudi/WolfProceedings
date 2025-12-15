/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

/**
 * Represents a lightning talk accepted for the conference.
 * 
 * @author srikar
 */
public class LightningTalk extends AcceptedItem {
	
	/** Fixed duration in minutes for a lightning talk */
    public static final int PRESENTATION_LENGTH = 5;
    /** Type identifier for a lightning talk */
    public static final String ITEM_TYPE = "LightningTalk";

    /**
     * Constructs a LightningTalk with authors and title using fixed duration.
     *
     * @param authors the speaker(s)
     * @param title   the title of the talk
     */
    public LightningTalk(String authors, String title) {
        super(authors, title, ITEM_TYPE, PRESENTATION_LENGTH);
    }
    

}

