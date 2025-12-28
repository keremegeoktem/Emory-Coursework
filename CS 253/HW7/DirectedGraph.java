
/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

/**
 * A directed graph implementation using an adjacency list to represent vertices and edges.
 * This class extends {@link AdjacencyListGraph} and provides specific methods for adding,
 * removing vertices and edges, and computing shortest paths in a directed graph.
 *
 * @param <K> The type of the key used to identify vertices.
 * @param <W> The type of the weight associated with the edges, which must extend {@link Number}.
 */
public class DirectedGraph<K, W extends Number> extends AdjacencyListGraph<K, W> {
	
	/**
     * Constructs an empty directed graph.
     */
    public DirectedGraph() {
    }

    /**
     * Adds a vertex with the specified key to the graph.
     * This method should be implemented to insert a new vertex into the graph's vertex list.
     * 
     * @param key The unique key identifying the vertex to add.
     */
    @Override
    public void addVertex(K key) {
        // TODO: Implement vertex addition logic
        if(!vertices.containsKey(key)){
            Vertex first = new Vertex<>(key);
            vertices.put(key,first);
            adjacencyLists.put(key, new ArrayList<>());
        }
        //nothing here to avoid dupe vertices
    }

    /**
     * Adds a directed edge to the graph between two vertices.
     * This method should be implemented to insert the edge into the graph's adjacency list.
     * 
     * @param edge The edge to add to the graph.
     */
    @Override
    public void addEdge(Edge<K, W> edge) {
        // TODO: Implement edge addition logic
        if(vertices.containsKey(edge.orig) && vertices.containsKey(edge.dest)){
            adjacencyLists.get(edge.orig).add(edge);
        }
        //nothing was specified when an incorrect input is accepted so it does nothing when that happens
    }

    /**
     * Retrieves the list of edges outgoing from the vertex specified by the key.
     * This method should be implemented to return the list of edges for the specified vertex.
     * 
     * @param key The key of the vertex whose outgoing edges are to be retrieved.
     * @return A list of edges going out from the vertex with the specified key, or {@code null} if no edges exist.
     */
    @Override
    public List<Edge<K, W>> getEdges(K key) {
        // TODO: Implement logic to return the outgoing edges of the vertex
        if(vertices.containsKey(key)){//ensures the vertex actually exists with that key
            return adjacencyLists.get(key);
        }
        return null;
    }

    /**
     * Removes the vertex with the specified key from the graph.
     * This method should be implemented to remove the vertex and any edges associated with it.
     * 
     * @param key The key of the vertex to remove.
     */
    @Override
    public void removeVertex(K key) {
        // TODO: Implement vertex removal logic
        if(vertices.containsKey(key)){
            adjacencyLists.remove(key);
            vertices.remove(key);
             
            for(List<Edge<K,W>> edgeList : adjacencyLists.values()){
                List<Edge<K,W>> removeEdge = new ArrayList<Edge<K,W>>();
                for(int i = 0; i < edgeList.size(); i++){
                    Edge<K,W> edge = edgeList.get(i);
                    if(edge.dest.equals(key)){
                        removeEdge.add(edge);
                    }
                }
                edgeList.removeAll(removeEdge);
            }
        }
    }

    /**
     * Removes the specified edge from the graph.
     * This method should be implemented to remove the edge from the adjacency list.
     * 
     * @param edge The edge to remove from the graph.
     */
    @Override
    public void removeEdge(Edge<K, W> edge) {
        // TODO: Implement edge removal logic
        for(List<Edge<K,W>> edgeList : adjacencyLists.values()){
            for(int i = 0; i < edgeList.size(); i++){
                Edge<K,W> edging = edgeList.get(i);
                if(edging.orig.equals(edge.orig) && edging.dest.equals(edge.dest)){
                    edgeList.remove(i);
                    break;
                }
            }
        }
    }

    /**
     * Computes the shortest paths between all pairs of vertices in the directed graph.
     * This method should be implemented to calculate the shortest paths using an appropriate algorithm.
     * 
     * @return A list of paths representing the shortest paths between all pairs of vertices in the graph.
     */
    @Override
    public List<Path<Vertex<K>>> allPairShortestPaths() {
        // TODO: Implement all-pairs shortest path algorithm.
        return null;
    }

    /**
     * Computes the shortest paths from the specified source vertex to all other vertices in the directed graph.
     * This method uses a priority queue to compute the shortest path from the source to each vertex.
     * 
     * @param source The key of the source vertex.
     * @return A list of paths representing the shortest path from the source vertex to each other vertex.
     */
    @Override
    public List<Path<Vertex<K>>> shortestPath(K source) {
        // priority queue (distance, vertex)
        queue = new PriorityQueue<>(Comparator.comparing(Node::getDistance));
        // TODO: Implement a single-source shortest path algorithm 
        for(Vertex<K> vertex: vertices.values()){ 
            vertex.addProperty("dist", Double.POSITIVE_INFINITY);
            vertex.addProperty("prev", null);

        }
        Vertex<K> sourceVertex = getVertex(source);
        sourceVertex.addProperty("dist", 0.0);

        queue.add(new Node(0.0, source));

        while(!queue.isEmpty()){
            Node current = queue.poll();
            Vertex<K> currentVertex = getVertex(current.value);
            double vertexDist = (double)currentVertex.getProperty("dist"); 

            if(current.getDistance() > vertexDist){
                continue;
            }
            
            List<Edge<K,W>> outgoingEdges = getEdges(currentVertex.getKey());
            if(outgoingEdges != null){
                for(Edge<K,W> itsEdge : outgoingEdges){
                    double itsWeight = itsEdge.weight.doubleValue();
                    double newDistance = vertexDist+ itsWeight;

                    Vertex<K> neighborVertex = getVertex(itsEdge.dest);
                    double nVertexDist = (double)neighborVertex.getProperty("dist");

                    if(newDistance < nVertexDist){
                        neighborVertex.addProperty("dist", newDistance);
                        neighborVertex.addProperty("prev", currentVertex.getKey());

                        boolean found = false;
                        for(Node node : queue){
                            if(node.value.equals(neighborVertex.getKey())){
                                queue.update(new Node(newDistance, neighborVertex.getKey()));
                                found = true;
                                break;
                            }
                        }

                        if(!found){
                            queue.add(new Node(newDistance, neighborVertex.getKey()));
                        }
                        

                        
                    }
                }
            }
           
        }
        List<Path<Vertex<K>>> finalPaths = new ArrayList<>();
        List<Vertex<K>> vertexList = new ArrayList<>(vertices.values());
        int idx = 0;
        while(idx < vertexList.size()){
            Vertex<K> currentVertex = vertexList.get(idx);
            Path<Vertex<K>> individualPaths = new Path<>();
            while(currentVertex != null){
                individualPaths.add(currentVertex);
                K previous = (K) currentVertex.getProperty("prev");

                if(previous == null){
                    currentVertex = null;
                }
                else{
                    currentVertex = getVertex(previous);
                }
            }
            individualPaths = individualPaths.reversed();
            finalPaths.add(individualPaths);
            idx++;
        }

        return finalPaths;
    }

    /**
     * Computes the shortest path from the specified source vertex to the specified sink vertex in the directed graph.
     * This method uses a priority queue to compute the shortest path from the source to the sink vertex.
     * 
     * @param source The key of the source vertex.
     * @param sink The key of the sink (destination) vertex.
     * @return A path representing the shortest path from the source to the sink vertex.
     */
    @Override
    public Path<Vertex<K>> shortestPath(K source, K sink) {
        // priority queue (distance, vertex)
        queue = new PriorityQueue<>(Comparator.comparing(Node::getDistance));
        // TODO: Implement a shortest path algorithm for the source to sink path
        for(Vertex<K> vertex: vertices.values()){
            vertex.addProperty("dist", Double.POSITIVE_INFINITY);
            vertex.addProperty("prev", null);

        }
        Vertex<K> sourceVertex = getVertex(source);
        sourceVertex.addProperty("dist", 0.0);

        queue.add(new Node(0.0, source));

        while(!queue.isEmpty()){
            Node current = queue.poll();
            Vertex<K> currentVertex = getVertex(current.value);
            double vertexDist = (double)currentVertex.getProperty("dist"); 

            if(current.getDistance() > vertexDist){
                continue;
            }

            if(currentVertex.getKey().equals(sink)){
                break;
            }
            
            List<Edge<K,W>> outgoingEdges = getEdges(currentVertex.getKey());
            if(outgoingEdges != null){
                for(Edge<K,W> itsEdge : outgoingEdges){
                    double itsWeight = itsEdge.weight.doubleValue();
                    double newDistance = vertexDist+ itsWeight;

                    Vertex<K> neighborVertex = getVertex(itsEdge.dest);
                    double nVertexDist = (double)neighborVertex.getProperty("dist");

                    if(newDistance < nVertexDist){
                        neighborVertex.addProperty("dist", newDistance);
                        neighborVertex.addProperty("prev", currentVertex.getKey());

                        boolean found = false;
                        for(Node node : queue){
                            if(node.value.equals(neighborVertex.getKey())){
                                queue.update(new Node(newDistance, neighborVertex.getKey()));
                                found = true;
                                break;
                            }
                        }

                        if(!found){
                            queue.add(new Node(newDistance, neighborVertex.getKey()));
                        }
                    }
                }
            }
           
        }
        Path<Vertex<K>> finalPath = new Path<>();
        Vertex<K> sinkVertex = getVertex(sink);
        while(sinkVertex != null){
            finalPath.add(sinkVertex);
            K previous = (K) sinkVertex.getProperty("prev");
            
            if(previous == null){
                sinkVertex = null;
            }
            else{
                sinkVertex = getVertex(previous);
            }
        }

        finalPath = finalPath.reversed();
        return finalPath;
    }


}