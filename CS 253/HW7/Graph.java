/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.util.List;
import java.util.ArrayList;

/**
 * Represents a graph data structure, allowing operations to add/remove vertices and edges,
 * and to find shortest paths between vertices.
 *
 * @param <K> The type of the key used to identify vertices.
 * @param <W> The type of the weight associated with the edges, which must extend {@link Number}.
 */
public interface Graph<K, W extends Number> {
	/**
     * Adds a new vertex to the graph with the specified key.
     * 
     * @param key The unique key that identifies the vertex.
     */
	void addVertex(K key);
	
	/**
     * Adds an edge to the graph.
     * 
     * @param edge The edge to add to the graph.
     */
	void addEdge(Edge<K, W> edge);
	
	/**
     * Retrieves the vertex associated with the specified key.
     * 
     * @param key The key of the vertex to retrieve.
     * @return The vertex associated with the specified key, or null if the vertex does not exist.
     */
	Vertex<K> getVertex(K key);
	
	/**
     * Retrieves the list of edges incident to the specified vertex.
     * 
     * @param key The key of the vertex whose edges are to be retrieved.
     * @return A list of edges connected to the specified vertex.
     */
	List<Edge<K, W>> getEdges(K key);
	
	/**
     * Removes the vertex with the specified key from the graph.
     * 
     * @param key The key of the vertex to remove.
     */
	void removeVertex(K key);
	
	/**
     * Removes the specified edge from the graph.
     * 
     * @param edge The edge to remove from the graph.
     */
	void removeEdge(Edge<K, W> edge);
	
	/**
     * Computes the shortest paths between all pairs of vertices in the graph.
     * 
     * @return A list of paths representing the shortest paths between all pairs of vertices.
     */
	List<Path<Vertex<K>>> allPairShortestPaths();
	
	/**
     * Computes the single-source shortest path from the specified source vertex to all other vertices.
     * 
     * @param source The key of the source vertex.
     * @return A list of paths representing the shortest path from the source vertex to each other vertex.
     */
	List<Path<Vertex<K>>> shortestPath(K source);
	
	/**
     * Computes the shortest path between the specified source and sink vertices.
     * 
     * @param source The key of the source vertex.
     * @param sink The key of the sink (destination) vertex.
     * @return A path representing the shortest path from the source to the sink vertex.
     */
	Path<Vertex<K>> shortestPath(K source, K sink);
}
