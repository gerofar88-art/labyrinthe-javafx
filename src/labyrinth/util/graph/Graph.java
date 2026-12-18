package labyrinth.util.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph<T>{
    //le T pour dire n'importe quel type
    private final Set<T> nodes;
    private final Map<T,Set<T>> edges;

    public Graph(){
        this.nodes = new HashSet<>();
        this.edges = new HashMap<>();
    }

    public void addNode(T node){
        nodes.add(node);
        edges.putIfAbsent(node,new HashSet<>());
    }
    public void addEdge(T from,T to){
        addNode(from);
        addNode(to);
        edges.get(from).add(to);
    }
    //getters
    public Set<T> getNodes(){return nodes;}
    public Set<T> getSuccessors(T node){
        Set<T> successors = edges.get(node);
        return successors != null ? successors : new HashSet<>();
    }

}
