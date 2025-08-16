import java.util.Stack;

public class removeConsucativeSubsequences {

  public static int[] remove(int[] arr) {
    int n = arr.length;
    Stack<Integer> st = new Stack<>();

    // stack to store the elements
    for (int i = 0; i < n; i++) {
      if (st.size() == 0 || st.peek() != arr[i]) {
        st.push(arr[i]);
      } else if (arr[i] == st.peek()) {
        if (i == n - 1 || arr[i] != arr[i + 1])
          st.pop();

      }

    }

    int[] temp = new int[st.size()];
    int m = st.size();
    for (int i = m - 1; i >= 0; i--) {
      temp[i] = st.pop();
    }
    return temp;
  }

  public static void main(String[] args) {
    int arr[] = { 1, 2, 2, 3, 4, 4, 4, 5, 5 };
    System.out.println("Original array:");
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
    System.out.println("\nArray after removing consecutive subsequences:");
    int[] ans = remove(arr);
    for (int i = 0; i < ans.length; i++) {
      System.out.print(ans[i] + " ");
    }
  }
}