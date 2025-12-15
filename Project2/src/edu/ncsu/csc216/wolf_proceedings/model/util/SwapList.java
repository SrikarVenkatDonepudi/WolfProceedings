package edu.ncsu.csc216.wolf_proceedings.model.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A list that supports swapping elements.
 * @param <E> type parameter
 */
public class SwapList<E> implements ISwapList<E> {
   
	/**Internal array that holds the elements*/
	private E[] list;
	/**Number of elements that are currently in the list.*/
    private int size;
    /**Initial capacity of the internal array*/
    public static final int INITIAL_CAPACITY = 10;

    /**
     * Constructs an empty SwapList with the default initial capacity.
     */
    @SuppressWarnings("unchecked")
    public SwapList() {
    	list = (E[]) new Object[INITIAL_CAPACITY];
    	size = 0;
    }

    private void checkCapacity(int size) {
    	if(size > list.length) {
    		growArray();
    	}
    }
    
    /**
     * Helper method to grow the array when it reaches capacity.
     */
    @SuppressWarnings("unchecked")
    private void growArray() {
    	E[] newList = (E[]) new Object[list.length * 2];
    	for(int i = 0; i < size; i++) {
    		newList[i] = list[i];
    	}
    	list = newList;
    }

    /**
     * Adds the element to the end of the list.
     *
     * @param element element to add
     * @throws NullPointerException if element is null 
     */
    @Override
    public void add(E element) {
    	if (element == null) {
            throw new NullPointerException("Cannot add null element.");
        }
        checkCapacity(size + 1);
        list[size] = element;
        size++;
    }

    /**
     * Returns the element from the given index. The element is removed from the list.
     *
     * @param idx index to remove element from
     * @return element at given index
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    public E remove(int idx) {
    	checkIndex(idx);
        E removedElement = list[idx];
        for (int i = idx; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        list[size - 1] = null;  
        size--;
        return removedElement;
    }

    /**
     * Moves the element at the specified index up by one position.
     *
     * @param idx the index of the element to move up
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public void moveUp(int idx) {
    	checkIndex(idx);
        if (idx == 0) {
            return;
        }
        E temp = list[idx];
        list[idx] = list[idx - 1];
        list[idx - 1] = temp;
    }

    /**
     * Moves the element at the specified index down by one position.
     *
     * @param idx the index of the element to move down
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public void moveDown(int idx) {
    	checkIndex(idx);
        if (idx == size - 1) {
            return;
        }
        E temp = list[idx];
        list[idx] = list[idx + 1];
        list[idx + 1] = temp;
    }

    /**
     * Moves the element at the specified index to the front of the list.
     *
     * @param idx the index of the element to move to the front
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public void moveToFront(int idx) {
    	checkIndex(idx);
        if (idx == 0) {
            return;
        }
        E temp = list[idx];
        for (int i = idx; i > 0; i--) {
            list[i] = list[i - 1];
        }
        list[0] = temp;
    }

    /**
     * Moves the element at the specified index to the back of the list.
     *
     * @param idx the index of the element to move to the back
     * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
     */
    @Override
    public void moveToBack(int idx) {
    	checkIndex(idx);
        if (idx == size - 1) {
            return;
        }
        E temp = list[idx];
        for (int i = idx; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        list[size - 1] = temp;
    }

    /**
     * Retrieves the element at the specified index.
     *
     * @param idx the index of the element to retrieve
     * @return the element at the specified index
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public E get(int idx) { 
    	checkIndex(idx);
        return list[idx];
    }

    /**
     * Returns the number of elements in the list.
     *
     * @return the size of the list
     */
    @Override
    public int size() {
    	return size;
    	}

    /**
     * Iterator inner class.
     */
    private class SwapListIterator implements Iterator<E> {
    	/**
    	 * Index of the next element to return during iteration.
    	 */
        private int current;
        /**
         * Start iteration at the beginning of the list.
         */
        public SwapListIterator() {
            current = 0;
        }
        
        /**
         * Returns true if the iteration has more elements.
         *
         * @return true if at least one more element exists, false otherwise
         */
        @Override
        public boolean hasNext() { 
        	return current < size;
        }

        /**
         * Returns the next element in the iteration and advances the cursor.
         *
         * @return the next element in the list
         * @throws NoSuchElementException if the iteration has no more elements
         */
        @Override
        public E next() { 
        	if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return list[current++];
        }

        /**
         * Removes from the underlying collection the last element returned by this iterator.
         * Unsupported by this implementation.
         *
         * @throws UnsupportedOperationException always thrown
         */
        public void remove() {
        	throw new UnsupportedOperationException();
        }
    }
    
    /**
     * Checks that the supplied index is valid for the current list.
     *
     * @param idx    index to validate
     * @throws IndexOutOfBoundsException with message "Invalid index."
     */
    private void checkIndex(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException("Invalid index.");
        }
    }

    /**
     * Returns an iterator over the elements in this SwapList in proper sequence.
     *
     * @return an iterator positioned at the start of the list
     */
    @Override
    public Iterator<E> iterator() { 
    	return new SwapListIterator();
    }
}
