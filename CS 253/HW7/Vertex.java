/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

/**
 * Represents a vertex in a graph with a unique key and associated properties.
 * 
 * @param <K> The type of the key that uniquely identifies the vertex.
 */
public class Vertex<K> {
	/** The key associated with the vertex, used for identification. */
	K key;
	
	/** A map of properties associated with the vertex. */
	Map<String, Object> properties;
	
	/**
     * Constructs a new vertex with the specified key.
     * 
     * @param key The unique key for this vertex.
     */
	public Vertex(K key) {
		this.key = key;
		properties = new HashMap<>();
	}
	
	/**
     * Retrieves the key associated with this vertex.
     * 
     * @return The key of the vertex.
     */
	public K getKey() {
		return key;
	}
	
	/**
     * Adds or updates a property for this vertex.
     * 
     * @param name The name of the property to add or update.
     * @param value The value to assign to the property.
     * @return The previous value associated with the specified property, or null if there was no mapping.
     */
	public Object addProperty(String name, Object value) {
		return properties.put(name, value);
	}
	
	/**
     * Removes the specified property from this vertex.
     * 
     * @param name The name of the property to remove.
     * @return The value associated with the removed property, or null if the property was not found.
     */
	public Object removeProperty(String name) {
		return properties.remove(name);
	}
	
	/**
     * Retrieves the value of a property associated with this vertex.
     * 
     * @param name The name of the property to retrieve.
     * @return The value associated with the specified property, or null if the property does not exist.
     */
	public Object getProperty(String name) {
		return properties.get(name);
	}
	
	/**
     * Returns a string representation of the vertex, which is the string form of its key.
     * 
     * @return A string representation of the vertex.
     */
	public String toString() {
		return key.toString();
	}
}
