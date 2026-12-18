package labyrinth.util.graph;

import java.util.*;

public class Paths<T> {
   private final Map<T,T> predecessors;


   public Paths(Graph<T> graph,T from){
        this.predecessors = new HashMap<>();
        parcourBfs(graph,from);
   }

   public void parcourBfs(Graph<T> graph,T from){
       predecessors.put(from,null);
       Queue<T> queue = new  LinkedList<>();

       queue.add(from);
       while (!queue.isEmpty()){
           T node = queue.remove();
           for (T succ: graph.getSuccessors(node)){
               if(!predecessors.containsKey(succ)){
                   predecessors.put(succ,node);
                   queue.add(succ);
               }
           }
       }
   }

   public boolean isAccessible(T node){return predecessors.containsKey(node);}
   public List<T> getPath(T node){
        if(!isAccessible(node)) return null;
        List<T> path = new ArrayList<>();
        T current = node;
        while (current != null){
            path.add(current);
            current = predecessors.get(current);
        }
        Collections.reverse(path);
        return path;
   }
}
