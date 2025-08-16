import java.util.PriorityQueue;

public class kthLargest {
  public static int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> p = new PriorityQueue<>();
    for (int i = 0; i < nums.length; i++) {
      p.add(nums[i]);
      if (p.size() > k) {
        // p.remove();
        p.poll();
      }
    }
    return p.peek();
  }

  public static void main(String[] args) {
    int[] nums = { 3, 7, 2, 9, 5 };
    int k = 2;

    System.out.println(findKthLargest(nums, k)); // Output: 5
  }

}
