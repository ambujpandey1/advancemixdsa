package Array;

public class secondLargest {
  public static void main(String[] args) {
    int[] a = { 10, 5, 7, 11, 9, 20 };
    int largest = Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;
    int n = a.length;
    for (int i = 0; i < n; i++) {
      if (a[i] > largest) {
        secondLargest = largest;
        largest = a[i];
      }
    }

    System.out.println(secondLargest);
  }
}
