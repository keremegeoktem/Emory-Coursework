/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

/**
 * Represents an edge in a graph connecting two vertices with a specified weight.
 *
 * @param <K> The type of the key that uniquely identifies the vertices.
 * @param <W> The type of the weight associated with the edge.
 */
public class Edge<K, W> {
	/** The origin vertex of the edge. */
    public K orig;
    
    /** The destination vertex of the edge. */
    public K dest;
    
    /** The weight of the edge. */
    public W weight;

    /**
     * Constructs a new edge with the specified origin, destination, and weight.
     * 
     * @param orig The origin vertex of the edge.
     * @param dest The destination vertex of the edge.
     * @param weight The weight associated with the edge.
     */
	public Edge(K orig, K dest, W weight) {
		this.orig = orig;
		this.dest = dest;
		this.weight = weight;
	}
	
	/**
     * Returns a string representation of the edge in the format "destination(weight)".
     * 
     * @return A string representing the edge, including the destination and weight.
     */
	public String toString() {
		return dest.toString() + "(" + weight + ")";
	}
}
