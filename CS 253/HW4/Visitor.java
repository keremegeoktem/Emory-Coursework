/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment4;

/**
 * A generic interface representing a visitor that can visit a {@link TreeNode} during a tree traversal.
 * The visitor pattern allows you to define operations on the elements of a tree structure
 * without modifying the tree itself. This interface is intended to be used with various types of
 * tree traversal algorithms (e.g., in-order, pre-order, post-order).
 *
 * @param <K> The type of the key in the tree nodes.
 * @param <V> The type of the value in the tree nodes.
 */
public interface Visitor<K, V> {

    /**
     * Visits a {@link TreeNode} during a traversal.
     * This method is invoked on each node of the tree during a traversal operation.
     * The specific operation performed depends on the implementation of the {@code visit} method.
     * 
     * @param node The {@link TreeNode} to be visited. It may not be {@code null}.
     */
    public void visit(TreeNode<K, V> node);
}
