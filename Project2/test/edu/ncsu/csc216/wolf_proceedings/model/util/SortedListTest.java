/**
 * 
 */
package edu.ncsu.csc216.wolf_proceedings.model.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * test classes for sortedList
 * 
 * @author srikar
 */
class SortedListTest {

	/**
     * Tests the no-argument constructor for SortedList,
     * ensuring the list is initialized empty.
     */
	@Test
	void testSortedList() {
		SortedList<Integer> list = new SortedList<>();
	    assertEquals(0, list.size());
	}

	/**
     * Tests the add method by adding multiple integers
     * and asserting they are stored in sorted order.
     */
	@Test
	void testAdd() {
		SortedList<Integer> list = new SortedList<>();
	    list.add(5);
	    list.add(3);
	    list.add(8);
	    assertEquals(3, list.size());
	    assertEquals(3, list.get(0));
	    assertEquals(5, list.get(1));
	    assertEquals(8, list.get(2));
	}

	/**
     * Tests removal of elements by index, including verifying
     * the correct element is removed and that size updates accordingly.
     */
	@Test
	void testRemove() {
		SortedList<Integer> list = new SortedList<>();
	    list.add(1); list.add(2);
	    int removed = list.remove(0);
	    assertEquals(1, removed);
	    assertEquals(1, list.size());
	}

	/**
     * Tests the contains method for detecting
     * included and not-included elements.
     */
	@Test
	void testContains() {
		SortedList<Integer> list = new SortedList<>();
	    list.add(7);
	    assertTrue(list.contains(7));
	    assertFalse(list.contains(2));
	}

	/**
     * Tests get and indexOf methods for locating the
     * position of added values and handling missing elements.
     */
	@Test
	void testGet() {
		SortedList<Integer> list = new SortedList<>();
	    list.add(100); list.add(200);
	    assertEquals(0, list.indexOf(100));
	    assertEquals(-1, list.indexOf(300));
	}


}
