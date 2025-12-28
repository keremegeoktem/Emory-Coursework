/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;
import java.util.Comparator;
import java.util.ArrayList;

/**
 * A custom implementation of a priority queue that logs the internal operations
 * (add, poll, and update) performed on the queue.
 * This class extends {@link java.util.PriorityQueue} and adds logging functionality
 * to keep track of elements added, removed, or updated.
 *
 * @param <E> The type of elements in the priority queue.
 */
public class PriorityQueue<E> extends java.util.PriorityQueue<E> {
	/** A StringBuilder used to log the operations performed on the priority queue. */
	StringBuilder log = new StringBuilder();
	
	/**
     * Constructs a new priority queue with the specified comparator.
     * 
     * @param c The comparator used to order the elements in the priority queue.
     */
	public PriorityQueue(Comparator<E> c) {
		super(c);
	}
	
	/**
     * Adds the specified element to the priority queue and logs the operation.
     * 
     * @param ele The element to be added to the priority queue.
     * @return {@code true} if the element was successfully added.
     */
	public boolean add(E ele) {
		log.append("+" + ele);
		return super.add(ele);
	}
	
	/**
     * Removes and returns the highest-priority element from the priority queue,
     * and logs the operation.
     * 
     * @return The highest-priority element, or {@code null} if the queue is empty.
     */
	public E poll() {
		E ele = super.poll();
		log.append("-" + ele);
		return ele;
	}
	
	/**
     * Updates an existing element in the priority queue, logs the operation,
     * and re-inserts the updated element into the queue.
     * 
     * @param newEle The element to be updated in the priority queue.
     * @return {@code true} if the element was successfully removed and added back.
     */
	public boolean update(E newEle) {
		log.append("*" + newEle);
		super.remove(newEle);
		return super.add(newEle);
	}
	
	/**
     * Retrieves the log of all operations performed on the priority queue.
     * 
     * @return A string containing the log of operations, where "+" indicates addition,
     *         "-" indicates removal, and "*" indicates an update.
     */
	public String getLog() {
		return log.toString();
	}
}
