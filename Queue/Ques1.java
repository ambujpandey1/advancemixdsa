import java.util.*;
public class Ques1 {
  public static void main(String[] args) {
    int a[] = { 4, 6, 2, 8 };
    int n = a.length;
    for (int i = 0; i <= n; i++) {
      int max = a[i];
      if (a[i] > a[i + 1]) {
         max=a[i];
      }
    }
    HashSet<Integer> st=new Hashset<>();

    for(int i=0;i<n;i++){
      if(!st.containes(min)){
        int max2=a[i];
        if(a[i]>a[i+1]){
          max2=a[i+1];
        }
      }
    }

    System.out.println(max2);

  }
}