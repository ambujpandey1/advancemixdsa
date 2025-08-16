import java.util.Stack;

public class nextGreaterElement {
  public static void main(String[] args) {
    int[] nums = { 1, 3, 2, 1, 8, 6, 3, 4 };
    int n = nums.length;
    int[] result = new int[n];
    Stack<Integer> st = new Stack<>();
    result[n - 1] = -1;
    st.push(nums[n - 1]);
    // Traverse the array from the end
    for (int i = 0; i < n; i++) {
      System.out.print(nums[i] + " ");
    }
    for (int i = n - 2; i >= 0; i--) {
      while (!st.isEmpty() && nums[i] > st.peek()) {
        st.pop();
      }
      if (st.isEmpty()) {
        result[i] = -1;
      } else {
        result[i] = st.peek();
      }
      st.push(nums[i]);
    }

    System.out.println();
    for (int i = 0; i < n; i++) {
      System.out.print(result[i] + " ");
    }
  }
}
