/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment4;

/**
 * A generic interface representing a map (also known as a dictionary or associative array)
 * that maps keys of type {@code K} to values of type {@code V}.
 * The keys must implement the {@link Comparable} interface for comparison purposes.
 * 
 * @param <K> The type of keys maintained by this map. Keys must be {@link Comparable}.
 * @param <V> The type of mapped values.
 */
public interface Map<K extends Comparable<K>, V> {

    /**
     * Inserts a key-value pair into the map.
     * 
     * @param key The key to be inserted. Cannot be {@code null}.
     * @param value The value to be associated with the key. Cannot be {@code null}.
     * @return {@code true} if the insertion was successful, {@code false} if the key already exists.
     */
    boolean insert(K key, V value);

    /**
     * Checks if the map contains a mapping for the specified key.
     * 
     * @param key The key to be checked. Cannot be {@code null}.
     * @return {@code true} if the map contains the key, {@code false} otherwise.
     */
    boolean contains(K key);

    /**
     * Retrieves the value associated with the specified key.
     * 
     * @param key The key whose associated value is to be retrieved. Cannot be {@code null}.
     * @return The value associated with the key, or {@code null} if the key is not found in the map.
     */
    V get(K key);

    /**
     * Removes the key-value pair for the specified key from the map.
     * 
     * @param key The key to be removed. Cannot be {@code null}.
     * @return {@code true} if the key-value pair was successfully removed, {@code false} if the key does not exist.
     */
    boolean remove(K key);

    /**
     * Returns the number of key-value pairs currently in the map.
     * 
     * @return The number of key-value pairs in the map.
     */
    int size();
}
