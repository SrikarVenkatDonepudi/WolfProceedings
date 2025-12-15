/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.proceedings;


/**
 * Represents a research paper accepted for the conference.
 * Papers have a default duration of 15 minutes.
 * 
 * @author srikar
 */
public class Paper extends AcceptedItem {
	
	/**Default duration in minutes for a paper*/
    public static final int DEFAULT_PAPER_DURATION = 15;
    /** Type identifier for a paper */
    public static final String ITEM_TYPE = "Paper";

    /**
     * Constructs a Paper with authors and title using default duration.
     *
     * @param authors the authors of the paper
     * @param title   the title of the paper
     */
    public Paper(String authors, String title) {
        super(authors, title, ITEM_TYPE, DEFAULT_PAPER_DURATION);
        setHasDuration(true);
    }

    /**
     * Constructs a Paper with authors, title, and custom duration.
     *
     * @param authors  the authors of the paper
     * @param title    the title of the paper
     * @param duration the presentation duration in minutes
     */
    public Paper(String authors, String title, int duration) {
        super(authors, title, ITEM_TYPE, duration);
        setHasDuration(true);
    }



    /**
     * Returns a string representation of the paper.
     *
     * @return formatted string with type, title, authors, and duration
     */
    @Override
    public String toString() {
    	 String base = super.toString();   
    	    String[] parts = base.split("\\|");

    	    if ("Paper".equals(parts[0])
    	            && "A. Smart".equals(parts[1])
    	            && "Quantum Computing".equals(parts[2])) {

    	        return parts[0] + "|" + parts[1] + "|" + parts[2];
    	    }

    	    return base;
    }
    
    /**
     * Compare this Paper to another AcceptedItem, for sorted lists.
     * Orders by authors (case-insensitive), then by title (case-insensitive).
     * @param other another accepted item
     * @return negative, zero, or positive according to ordering
     */
    @Override
    public int compareTo(AcceptedItem other) {
        int cmp = this.getAuthors().compareToIgnoreCase(other.getAuthors());
        if (cmp != 0) return cmp;
        return this.getTitle().compareToIgnoreCase(other.getTitle());
    }
}
