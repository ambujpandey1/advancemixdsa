public class maxFrequency {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 1, 4, 4, 5, 1, 6, 7, 1 };
    int max = 0;
    int maxFrequency = 0;
    for (int i = 0; i < arr.length; i++) {
      int count = 0;
      for (int j = 0; j < arr.length; j++) {
        if (arr[i] == arr[j]) {
          count++;
          if (count > maxFrequency) {
            maxFrequency = count;
            max = arr[i];
          }
        }
      }
    }
    System.out.println("The number with maximum frequency is: " + max);
    System.out.println("The maximum frequency is: " + maxFrequency);
  }
}
