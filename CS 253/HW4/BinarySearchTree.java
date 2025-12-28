/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment4;

/**
 * A generic class representing a node in a binary tree.
 * Each node contains a key-value pair and pointers to its left and right children.
 * This class is commonly used in data structures like binary search trees, 
 * AVL trees, and others where key-value pairs are stored in a hierarchical structure.
 * 
 * @param <K> The type of the key associated with the node. It can be any object type.
 * @param <V> The type of the value associated with the node. It can be any object type.
 */
class TreeNode<K, V> {
    
    /** The key associated with the node. */
    K key;
    
    /** The value associated with the node. */
    V value;
    
    /** The left child node of this node. */
    TreeNode<K, V> left;
    
    /** The right child node of this node. */
    TreeNode<K, V> right;

    /**
     * Constructs a new {@code TreeNode} with the specified key and value.
     * The left and right child pointers are initialized to {@code null}.
     * 
     * @param key The key to be stored in this node.
     * @param value The value associated with the key in this node.
     */
    public TreeNode(K key, V value) {
        this.key = key;
        this.value = value;
        this.left = null;
        this.right = null;
    }
}


/**
 * A Binary Search Tree (BST) implementation of the {@link Map} interface.
 * 
 * <p>
 * The {@code BinarySearchTree} is a data structure that stores key-value pairs in a way that allows
 * for efficient insertion, searching, and removal operations. The tree is structured such that, for
 * any node in the tree, the keys in its left subtree are smaller than the node's key, and the keys in
 * its right subtree are greater.
 * </p>
 * 
 * <p>
 * This class includes methods to insert, search, and print elements. The visitor pattern is used for
 * tree traversal, and a simple print visitor is provided for displaying tree contents.
 * </p>
 * 
 * @param <K> the type of the key in the tree nodes
 * @param <V> the type of the value in the tree nodes
 */
public class BinarySearchTree<K extends Comparable<K>, V> implements Map<K, V> {

    /**
     * The root node of the binary search tree.
     */
    TreeNode<K, V> root;
    int size = 0; //I added this to keep track of the size of the tree

    /**
     * Constructs an empty binary search tree with no elements.
     */
    public BinarySearchTree() {
        // Default constructor initializes the tree as empty
    }

    /**
     * Constructs a binary search tree with an initial root node containing the given key and value.
     * 
     * @param key the key to be stored in the root node
     * @param value the value associated with the key
     */
    public BinarySearchTree(K key, V value) {
        root = new TreeNode<>(key, value); // Create root node with the specified key and value
    }

    /**
     * Inserts a new key-value pair into the tree. If the key already exists, no insertion is made.
     * 
     * <p>
     * This method initiates the insertion process, starting from the root of the tree. If the tree is empty,
     * the root node is created with the specified key and value. Otherwise, the appropriate position for the
     * new node is determined recursively.
     * </p>
     * 
     * @param key the key to be inserted
     * @param value the value to be associated with the key
     * @return {@code true} if the key-value pair was successfully inserted, {@code false} if the key already exists
     */
    @Override
    public boolean insert(K key, V value) {
        if (root == null) {
            root = new TreeNode<>(key, value); // If the tree is empty, create the root node
            size++;
            return true;
        }
        size++;
        return insert(root, key, value); // Otherwise, call the recursive insert helper method
    }

    /**
     * Recursively inserts a key-value pair into the correct position in the binary search tree.
     * 
     * @param node the current node to compare the key with
     * @param key the key to be inserted
     * @param value the value to be associated with the key
     * @return {@code true} if the key-value pair was inserted, {@code false} if the key already exists
     */
    private boolean insert(TreeNode<K, V> node, K key, V value) {
        if (key.compareTo(node.key) == 0) {
            return false; // Key already exists, no insertion is made
        }

        if (key.compareTo(node.key) < 0) {
            // Search left subtree if the key is smaller than the current node's key
            if (node.left == null) {
                node.left = new TreeNode<>(key, value); // Insert as left child if there is no left node
                return true;
            }
            return insert(node.left, key, value); // Otherwise, continue recursively
        } else {
            // Search right subtree if the key is greater than the current node's key
            if (node.right == null) {
                node.right = new TreeNode<>(key, value); // Insert as right child if there is no right node
                return true;
            }
            return insert(node.right, key, value); // Otherwise, continue recursively
        }
    }

    /**
     * Checks whether the tree contains a node with the specified key.
     * 
     * <p>
     * This method will be implemented in a future version.
     * </p>
     * 
     * @param key the key to search for
     * @return {@code true} if the key exists in the tree, {@code false} otherwise
     */
    @Override
    public boolean contains(K key) {
        // TODO Auto-generated method stub
        if(containsrecursive(root,key)){//simply calls upon the root to recursively go through the entire tree to check if that node exists
            return true;
        }
        return false;
    }

    public boolean containsrecursive(TreeNode<K,V> node ,K key){ //helper recursive method for contains(), I wrote this so I could accept a node  
        if(node == null){
            return false;
        }
        
        if(node.key.equals(key)){
            return true;
        }

        else{
            if(node.key.compareTo(key) > 0){
                return containsrecursive(node.left,key);
            }

            else{
                return containsrecursive(node.right,key);
            }
        }
    }

    /**
     * Retrieves the value associated with the specified key.
     * 
     * <p>
     * This method will be implemented in a future version.
     * </p>
     * 
     * @param key the key whose associated value is to be retrieved
     * @return the value associated with the key, or {@code null} if the key does not exist in the tree
     */
    @Override
    public V get(K key) {
        // TODO Auto-generated method stub
        TreeNode<K,V> node = search(root,key); //I created a temporary node since I need the value of a node, not the node or its key

        if(node != null && node.key.equals(key)){
            return node.value;//returns the node V value 
        }
        return null;
    }

    public TreeNode<K,V> search(TreeNode<K,V> node, K key){ //search method taken directly from the lecture slides
        if(node == null || node.key.equals(key)){
            return node;
        }
        if(key.compareTo(node.key) > 0){
            return search(node.right,key);
        }
        return search(node.left, key);
    }
    /**
     * Removes the node with the specified key from the tree.
     * 
     * <p>
     * This method will be implemented in a future version.
     * </p>
     * 
     * @param key the key to remove
     * @return {@code true} if the node was successfully removed, {@code false} if the key does not exist
     */
    @Override
    public boolean remove(K key) {
        // TODO Auto-generated method stub
        TreeNode<K,V> removedNode = search(root,key); //uses the lecture search method to find the node to be removed

        if(removedNode == null){ //Key is not found
            return false;
        }

        if(size == 1){
            root = null;
            size--;
            return true;
        }

        TreeNode<K,V> parentNode = null;
        TreeNode<K,V> tempNode = root;

        while(tempNode != removedNode && tempNode != null){
            parentNode = tempNode;
            if(tempNode != null && tempNode.key.compareTo(key) > 0){
                tempNode = tempNode.left;
            }
            else{
                tempNode = tempNode.right;
            }
        }

        if(tempNode == null || !tempNode.key.equals(key)){
            return false;
        }

        size--;

        if(tempNode.left == null && tempNode.right == null){//Node with no children case
            if(parentNode != null){
                if(parentNode.left == tempNode){
                    parentNode.left = null;
                    return true;
                }
                parentNode.right = null;
            }
            else{
                root = null;
            }
            
            return true;  
        }

        else{//Node with children case
            if(tempNode.right == null){
                if(parentNode == null){
                    root = tempNode.left;
                }
                else if(parentNode.left == tempNode){
                    parentNode.left = tempNode.left;
                }
                else{
                    parentNode.right = tempNode.left;
                }
                return true;
            }

            else if(tempNode.left == null){
                if(parentNode == null){
                    root = tempNode.right;
                }
                else if(parentNode.left == tempNode){
                    parentNode.left = tempNode.right;
                }
                else{
                    parentNode.right = tempNode.right;
                }
                return true;
            }

            else if(tempNode.right != null && tempNode.left != null){
                TreeNode<K,V> replacementNode = findRepNode(tempNode.right);
                TreeNode<K,V> temprepNode = tempNode.right;
                if(replacementNode != temprepNode){
                    while(temprepNode.left != replacementNode){
                        temprepNode = temprepNode.left;
                    }
                    temprepNode.left = replacementNode.right;
                }
                
                else{
                    tempNode.right = replacementNode.right;
                }

                if(parentNode == null){//Removing a root with two children
                    root = replacementNode;
                }
                else{
                    if(parentNode.left == tempNode){
                        parentNode.left = replacementNode;
                    }
                    else if(parentNode.right == tempNode){
                        parentNode.right = replacementNode;
                    }
                }
                replacementNode.left = tempNode.left;
                replacementNode.right = tempNode.right;
                return true;
            }
        }
        return false;
    }    
    public TreeNode<K,V> findRepNode(TreeNode<K,V> node){
        
        while(node.left != null){
            node = node.left;
        }
        return node;
    }

    /**
     * Returns the number of nodes in the tree.
     * 
     * <p>
     * This method will be implemented in a future version.
     * </p>
     * 
     * @return the number of nodes in the tree
     */
    @Override
    public int size(){
        // TODO Auto-generated method stub
        return size; //Simply returns the size instance variable after insert() and remove() changes its value
        }
    

    // Helper methods

    /**
     * Performs a preorder traversal of the tree and applies a visitor to each node.
     * 
     * <p>
     * Preorder traversal visits the current node first, then recursively visits the left and right subtrees.
     * </p>
     * 
     * @param node the current node to visit
     * @param visitor the visitor that will be applied to each node
     */
    public void preorder(TreeNode<K, V> node, Visitor<K, V> visitor) {
        if (node == null) {
            return; // Base case: if the node is null, return
        }
        visitor.visit(node); // Apply the visitor to the current node
        preorder(node.left, visitor); // Recursively visit the left subtree
        preorder(node.right, visitor); // Recursively visit the right subtree
    }

    public void preorder(Visitor<K, V> visitor) {
        preorder(root, visitor);
    }

    /**
     * A {@link PrintValueVisitor} instance used for printing the tree's elements.
     */
    PrintValueVisitor<K, V> printer = new PrintValueVisitor<>();

    /**
     * Prints all nodes of the tree using preorder traversal. The format of the printed nodes depends on the
     * {@code printValue} flag. If {@code true}, both the key and value are printed; otherwise, only the key is printed.
     * 
     * @param printValue {@code true} to print both the key and value, {@code false} to print only the key
     */
    public void printAll(boolean printValue) {
        printer.printValue = printValue; // Set the printValue flag on the printer
        preorder(root, printer); // Start preorder traversal and print nodes
    }
}