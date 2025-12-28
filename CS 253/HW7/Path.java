/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Represents a path in a graph, which is a sequence of vertices.
 * This class extends {@link ArrayList} to store the vertices in the path.
 *
 * @param <T> The type of the vertex, which must extend {@link Vertex}.
 */
public class Path<T extends Vertex> extends ArrayList<T> {
	/**
     * Constructs an empty path.
     */
	public Path() {
	}
	
	/**
     * Constructs a path from an existing list of vertices.
     * 
     * @param l A list of vertices to initialize the path.
     */
	Path(List<T> l) {
		super(l);
	}
	
	/**
     * Retrieves the source vertex of the path, which is the first vertex in the list.
     * 
     * @return The source vertex of the path.
     */
	public T getSource() {
		if (size() == 0) {
            throw new NoSuchElementException();
        } else {
            return get(0);
        }
	}
	
	/**
     * Retrieves the destination vertex of the path, which is the last vertex in the list.
     * 
     * @return The destination vertex of the path.
     */
	public T getDestination() {
		int last = size() - 1;
        if (last < 0) {
            throw new NoSuchElementException();
        } else {
            return get(last);
        }
	}
	
	/**
     * Returns a new path that is the reversed version of this path.
     * 
     * @return A new path containing the vertices in reverse order.
     */
	public Path<T> reversed() {
		Collections.reverse(this);
		return this;
	}
	
	/**
     * Returns a string representation of the path, where vertices are separated by "->".
     * 
     * @return A string representation of the path.
     */
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (int i=0; i<size(); i++) {
			sb.append(get(i));
			if (i!=size()-1)
				sb.append("->");
		}
		return sb.toString();
	}

}
