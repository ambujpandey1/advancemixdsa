package GREEDY;

import java.util.ArrayList;
import java.util.List;

public class LargestPalindrom {
  private static boolean isValidate(List<Integer> frequency) {
    boolean isOdd = false;
    for (int count : frequency) {
      if (count % 2 != 0) {
        if (isOdd) {
          return false;
        }
        isOdd = true;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    String number = "313551";
    int n = number.length();
    List<Integer> frequency = new ArrayList<>();
    // assign frequency array with 0
    for (int i = 0; i < 10; i++) {
      frequency.add(0);
    }
    // frequency array to store the count of each digit
    for (int i = 0; i < n; i++) {
      int digit = number.charAt(i) - '0';
      frequency.set(digit, frequency.get(digit) + 1);
    }

    if (!isValidate(frequency)) {
      System.out.println("Plaindrome is not possible");
      return;
    }

    String firstHalf = "";

    for (int i = 9; i >= 0; i--) {
      while (frequency.get(i) > 1) {
        firstHalf += i;
        frequency.set(i, frequency.get(i) - 2);
      }
    }

    StringBuilder sb = new StringBuilder(firstHalf);
    sb.reverse();
    String secondHalf = sb.toString();

    for (int i = 0; i < 10; i++) {
      if (frequency.get(i) == 1) {
        firstHalf += i;
        break;
      }
    }

    String result = firstHalf + secondHalf;
    System.out.println(result);
  }
}
