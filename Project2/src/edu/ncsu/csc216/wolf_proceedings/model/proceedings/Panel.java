package edu.ncsu.csc216.wolf_proceedings.model.proceedings;

/**
 * Represents a panel discussion accepted for the conference.
 * Panels have a fixed duration of 75 minutes.
 * 
 * @author srikar
 */
public class Panel extends AcceptedItem {
	/** Fixed duration in minutes for a panel */
    public static final int PRESENTATION_LENGTH = 75;
    /** Type identifier for a panel */
    public static final String ITEM_TYPE = "Panel";

    /**
     * Constructs a Panel with authors and title using fixed duration.
     *
     * @param authors the panelists/moderators
     * @param title   the title of the panel
     */
    public Panel(String authors, String title) {
        super(authors, title, ITEM_TYPE, PRESENTATION_LENGTH);
        setHasDuration(false);
    }
    
    

}
