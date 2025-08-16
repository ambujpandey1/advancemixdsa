import java.util.*;

class DFS{
  int v;
  int e;

  LinkedList<Integer> []arr;

  DFS(int node){
    v=node;
    e=0;
    
    arr=new LinkedList[node];
    for(int i=0;i<v;i++){
      arr[i]=new LinkedList<>();
    }
  }

  void addEdge(int u, int v){
    arr[u].add(v);
    arr[v].add(u);
    e++;  // no of Edges
  }

  public String toString(){
    StringBuilder sb= new StringBuilder();
    sb.append(v+":"+e);
    sb.append("\n");
    for(int i=0;i<v;i++){
      sb.append(i+" -> ");
      for(int j: arr[i]){
        sb.append(j+" ");
      }
      sb.append("\n");
    }
    return sb.toString();
  }


   void dfs(int s){
    boolean []vis=new boolean[v];
    Stack<Integer> st= new Stack<>();
    st.push(s);

    while(!st.isEmpty()){
      int u=st.pop();
      if(!vis[u]){
        vis[u]=true;System.out.print(u+" ");

        for(int V:arr[u]){
          if(!vis[V]){
            st.push(V);
          }
        }
      }
    }

  }

  public static void main(String...k){
    DFS obj= new DFS(5);
    obj.addEdge(0,1);
    obj.addEdge(0,2);
    obj.addEdge(1,2);
    obj.addEdge(2,3);
    obj.addEdge(1,4);

    
   System.out.println(obj);

   obj.dfs(0);
  }
}