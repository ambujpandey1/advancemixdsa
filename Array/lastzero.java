public class lastzero {
  public static void main(String[] args) {
    int[] a = { 1, 0, 1, 0, 1, 1, 0, 0, 1, 0 };
    int n = a.length;

    for (int i = 0; i < n; i++) {
      System.out.print(a[i] + " ");
    }
    // code for all zero at right side and all 1 at right side of array;
    int l = 0;
    int r = n - 1;
    while (l < r) {
      if (a[l] == 1) {
        l++;
      }
      if (a[r] == 0) {
        r--;

      } else {
        int temp = a[l];
        a[l] = a[r];
        a[r] = temp;

      }

    }
    System.out.println();
    for (int i = 0; i < n; i++) {
      System.out.print(a[i] + " ");
    }
  }
}
