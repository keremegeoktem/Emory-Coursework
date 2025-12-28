/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This interface defines the basic operations for a key-value map data structure. 
 * It allows the insertion, retrieval, and removal of key-value pairs, as well 
 * as checking the size of the map and if a key is present.
 *
 * @param <K> the type of keys in this map
 * @param <V> the type of values in this map
 */
public interface Map<K, V> {

    /**
     * Associates the specified value with the specified key in the map.
     * If the key already exists, the previous value is replaced with the new value.
     *
     * @param key the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     * @return the previous value associated with the key, or null if there was no mapping for the key
     */
    V put(K key, V value);

    /**
     * Associates the specified value with the specified key if the key is not already present in the map.
     * If the key already exists, the value is not updated.
     *
     * @param key the key with which the specified value is to be associated
     * @param value the value to be associated with the specified key
     * @return the previous value associated with the key, or null if there was no mapping for the key
     */
    V putIfAbsent(K key, V value);

    /**
     * Checks if the map contains a mapping for the specified key.
     *
     * @param key the key whose presence in the map is to be checked
     * @return true if the map contains the specified key, false otherwise
     */
    boolean contains(K key);

    /**
     * Retrieves the value associated with the specified key.
     * Returns null if the key is not present in the map.
     *
     * @param key the key whose associated value is to be returned
     * @return the value associated with the key, or null if the key is not found
     */
    V get(K key);

    /**
     * Removes the mapping for the specified key if present.
     *
     * @param key the key whose mapping is to be removed
     * @return the previous value associated with the key, or null if there was no mapping for the key
     */
    V remove(K key);

    /**
     * Returns the number of key-value mappings in the map.
     *
     * @return the number of key-value mappings in the map
     */
    int size();
}
