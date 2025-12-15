/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test cases for SwapList
 * 
 * @author srikar
 */
class SwapListTest {

	/**
     * Tests the default constructor for SwapList,
     * ensuring a new list starts empty.
     */
	@Test
	void testSwapList() {
		 SwapList<String> list = new SwapList<>();
	        assertEquals(0, list.size());
	}

	/**
     * Tests the add method by adding multiple elements
     * and checking size and access.
     */
	@Test
	void testAdd() {
		SwapList<String> list = new SwapList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));	}

	/**
     * Tests the remove method, including exception for
     * attempting to add a null element and removing elements.
     */
	@Test
	void testRemove() {
		SwapList<String> list = new SwapList<>();
        Exception ex = assertThrows(NullPointerException.class, () -> {
            list.add(null);
        });
        assertEquals("Cannot add null element.", ex.getMessage());
	}

	/**
     * Tests list manipulation: moveUp, moveDown, 
     * moveToFront, and moveToBack, including 
     * out-of-bounds exception handling.
     */
	 @Test
	    void testMoveUpAndDownAndFrontAndBack() {
	        SwapList<String> list = new SwapList<>();
	        list.add("X"); list.add("Y"); list.add("Z");
	        // X Y Z
	        list.moveDown(0); // Y X Z
	        assertEquals("Y", list.get(0));
	        list.moveUp(1); // X Y Z
	        assertEquals("X", list.get(0));
	        list.moveToFront(2); // Z X Y
	        assertEquals("Z", list.get(0));
	        list.moveToBack(0); // X Y Z
	        assertEquals("Z", list.get(2));
	        Exception ex = assertThrows(IndexOutOfBoundsException.class, () -> {
	            list.moveUp(10);
	        });
	        assertEquals("Invalid index.", ex.getMessage());
	    }

	

	 /**
	  *  Tests the size method increments and decrements
	  * properly with adds and removes.
      */
	@Test
	void testSize() {
		 SwapList<String> list = new SwapList<>();
		    assertEquals(0, list.size());
		    list.add("Alpha");
		    assertEquals(1, list.size());
		    list.add("Beta");
		    list.add("Gamma");
		    assertEquals(3, list.size());
		    list.remove(0);
		    assertEquals(2, list.size());
	}

	/**
     * Tests the iterator by verifying traversal
     * through all elements and correct count.
     */
	 @Test
	    void testIterator() {
	        SwapList<String> list = new SwapList<>();
	        list.add("Alpha"); list.add("Beta");
	        int count = 0;
	        for (String s : list) {
	            assertNotNull(s);
	            count++;
	        }
	        assertEquals(2, count);
	    }

}
