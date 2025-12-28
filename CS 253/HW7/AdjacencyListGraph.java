/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.ArrayList;

/**
 * An abstract class representing a graph using an adjacency list.
 * It provides common methods for working with graphs, including methods
 * to retrieve vertices and represent the graph as a string.
 * This class implements the {@link Graph} interface and uses a priority queue
 * for handling nodes during shortest path computation.
 *
 * @param <K> The type of the key used to identify vertices.
 * @param <W> The type of the weight associated with the edges, which must extend {@link Number}.
 */
public abstract class AdjacencyListGraph<K, W extends Number> implements Graph<K, W> {
	/** A map storing adjacency lists, where the key is a vertex and the value is the list of edges from that vertex. */
	protected Map<K, List<Edge<K, W>>> adjacencyLists = new TreeMap<>();
	
	/** A map storing the vertices, where the key is the vertex's key and the value is the vertex itself. */
	protected Map<K, Vertex<K>> vertices = new TreeMap<>();
	
	/** A priority queue used for managing nodes during the shortest path computation. */
	protected PriorityQueue<Node> queue;
	
	/**
     * Retrieves the vertex associated with the specified key.
     * 
     * @param key The key of the vertex to retrieve.
     * @return The vertex associated with the specified key, or {@code null} if no vertex exists with that key.
     */
	public Vertex<K> getVertex(K key) {
		if (!vertices.containsKey(key))
			return null;
		return vertices.get(key);
	}
	
	/**
     * Returns a string representation of the graph, where each line contains a vertex
     * and its corresponding edges.
     * 
     * @return A string representation of the adjacency list graph.
     */
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (Map.Entry<K, List<Edge<K, W>>> entry:adjacencyLists.entrySet()) {
			sb.append(entry.getKey() + ": ");
			entry.getValue().forEach(e-> {
				sb.append(e + " ");
			});
			sb.append("\n");
		}
		if (sb.length()>0) 
			return sb.deleteCharAt(sb.length()-1).toString();
		return sb.toString();
	}
	
	/**
     * Retrieves the log of operations performed on the priority queue.
     * 
     * @return A string representing the log of the priority queue.
     */
	public String getQueueLog() {
		return queue.getLog();
	}
	
	/**
     * Represents a node in the priority queue used during the shortest path computation.
     * A node stores the distance from the source and its associated vertex value.
     */
	public class Node {
		/** The distance from the source vertex to this node. */
		public double distance;
		
		/** The key associated with the vertex. */
		public K value;
		
		/**
         * Constructs a new node with the specified distance and vertex value.
         * 
         * @param distance The distance from the source vertex to this node.
         * @param value The key value associated with the vertex.
         */
		public Node(double distance, K value) {
			this.distance = distance;
			this.value = value;
		}
		
		/**
         * Retrieves the distance associated with this node.
         * 
         * @return The distance from the source vertex to this node.
         */
		public double getDistance() {
			return distance;
		}

		@Override
		public boolean equals(Object obj) {
    		if (this == obj){ 
				return true;
			}
    		if (obj == null){
				return false;
			}
    		Node other = (Node) obj;
    		return value.equals(other.value);
		}

		@Override
		public int hashCode() {
    		return value.hashCode();
		}
		
		/**
         * Returns a string representation of the node in the format "{vertex value: distance}".
         * 
         * @return A string representation of the node.
         */
		public String toString() {
			return "{" + value.toString() + ":" + distance + "}";
		}
	}
}
