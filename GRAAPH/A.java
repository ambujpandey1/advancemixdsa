class A {
  int v;
  int e;

  int[][] arr;

  A(int node) {
    v = node;
    e = 0;

    arr = new int[node][node];

  }

  void addEdge(int u, int v) {
    arr[u][v] = 1;
    arr[v][u] = 1;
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
    A obj = new A(4);
    obj.addEdge(0, 1);
    obj.addEdge(0, 2);
    obj.addEdge(2, 1);
    obj.addEdge(2, 3);
    obj.addEdge(1, 3);
    System.out.println(obj);
  }
}

// javap java.lang.String (For see the conplket function of packeges)