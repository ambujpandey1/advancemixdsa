import java.util.*;

public class BFS {
  int v;
  int e;

  LinkedList<Integer>[] arr;

   BFS(int node) {
    v = node;
    e = 0;

    arr = new LinkedList[node];
    for (int i = 0; i < v; i++) {
      arr[i] = new LinkedList<>();
    }

  }

  void addEdge(int u, int v) {
    arr[u].add(v);
    arr[v].add(u);
    e++;
  }

  public String toString() {

    StringBuilder sb = new StringBuilder();
    sb.append(v + ":" + e + "\n");
    for (int i = 0; i < v; i++) {
      sb.append(i + ":");
      for (int j : arr[i]) {
        sb.append(j + " ");
      }
      sb.append("\n");
    }

    return sb.toString();
  }

  void bfs(int s){
    boolean []visited = new boolean[v];
    Queue<Integer> q=new LinkedList<>();
    
    visited[s]=true;
    q.offer(s);

    while(!q.isEmpty()){
      int curr = q.poll();
      System.out.print(curr + " ");
      for(int neighbor : arr[curr]){
        if(!visited[neighbor]){
          visited[neighbor] = true;
          q.offer(neighbor);
        }
      }
    }
    System.out.println();
  }

  public static void main(String... k) {
    BFS obj = new BFS(4);
    obj.addEdge(0, 1);
    obj.addEdge(0, 2);
    obj.addEdge(2, 1);
    obj.addEdge(2, 3);
    obj.addEdge(1, 3);
    System.out.println(obj);
    System.out.print("BFS starting from node 0: ");
    obj.bfs(1);
  }
}
