import java.util.*;

public class List {
  int v;
  int e;

  LinkedList<Integer>[] arr;

  List(int node) {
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

  public static void main(String... k) {
    List obj = new List(5);
    obj.addEdge(0, 1);
    obj.addEdge(0, 2);
    obj.addEdge(2, 1);
    obj.addEdge(2, 3);
    obj.addEdge(1, 3);
    System.out.println(obj);
  }
}
