package edu.ncsu.csc216.wolf_proceedings.model.util;

/**
 * An implementation of ISortedList backed by a linked list.
 * @param <E> type parameter
 * 
 * @author srikar
 */
public class SortedList<E extends Comparable<E>> implements ISortedList<E> {
	/**
	 * Stores the current number of elements in the sorted list.
	 */
	private int size;
	/**
	 * Reference to the first node in the linked list structure used for storage and sorting.
	 */
    private ListNode front;

    /** Inner class for linked list nodes. */
    private class ListNode {
    	/** Data stored in the node */
    	E data;
    	/** Reference to the next node */
        ListNode next;
        
        

        ListNode(E data, ListNode next) {
            this.data = data;
            this.next = next;
        }
    }

    /**
     * Constructs an empty SortedList.
     */
    public SortedList() { 
    	size = 0;
    	front = null; }

    /**
     * Adds the element to the list in sorted order.
     *
     * @param element element to add
     * @throws NullPointerException if element is null 
     * @throws IllegalArgumentException if element is a duplicate 
     */
    @Override
    public void add(E element) {
    	if (element == null) {
            throw new NullPointerException("Cannot add null element.");
        }
        if (contains(element)) {
            throw new IllegalArgumentException("Cannot add duplicate element.");
        }
        
        ListNode newNode = new ListNode(element, null);


        if (front == null || element.compareTo(front.data) < 0) {
            newNode.next = front;
            front = newNode;
        } else {

            ListNode current = front;
            while (current.next != null && element.compareTo(current.next.data) > 0) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    /**
     * Returns the element from the given index. The element is removed from the list.
     *
     * @param idx index to remove element from
     * @return element at given index
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public E remove(int idx) {
    	checkIndex(idx);

        E removed;
        if (idx == 0) {
            removed = front.data;
            front = front.next;
        } else {
            ListNode current = front;
            for (int i = 0; i < idx - 1; i++) {
                current = current.next;
            }
            removed = current.next.data;
            current.next = current.next.next;
        }
        size--;
        return removed; }

    /**
     * Returns true if the element is in the list.
     *
     * @param element element to search for
     * @return true if element is found
     */
    @Override
    public boolean contains(E element) { 
    	if (element == null) {
            return false;
        }
        ListNode current = front;
        while (current != null) {
            if (element.compareTo(current.data) == 0) {
                return true;
            }
            if (element.compareTo(current.data) < 0) {
                return false; 
            }
            current = current.next;
        }
        return false; }

    /**
     * Returns the element at the given index.
     *
     * @param idx index of the element to retrieve
     * @return element at the given index
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public E get(int idx) { 
    	checkIndex(idx);
        ListNode current = front;
        for (int i = 0; i < idx; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return number of elements in the list
     */
    public int size() { 
    	return size; }

    /**
     * Returns the index of the item in the list or -1 if the item isn't found.
     *
     * @param element element to search for
     * @return the index of the item or -1 if not found.
     */
    @Override
    public int indexOf(E element) { 
    	if (element == null) {
            return -1;
        }
        ListNode current = front;
        int idx = 0;
        while (current != null) {
            if (element.compareTo(current.data) == 0) {
                return idx;
            }
            if (element.compareTo(current.data) < 0) {
                return -1; 
            }
            current = current.next;
            idx++;
        }
        return -1;
        }
    
    /**
     * Checks that the supplied index is valid for the current list.
     *
     * @param idx index to validate
     * @throws IndexOutOfBoundsException with message "Invalid index."
     */
    private void checkIndex(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException("Invalid index.");
        }
    }
    
    
}
