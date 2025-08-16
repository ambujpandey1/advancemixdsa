package HEAP;

import java.util.HashSet;
import java.util.Set;

public class see {
  public String shortestCommonSupersequence(String str1, String str2) {
    String s = "";
    Set<Character> se = new HashSet<>();
    int n1 = str1.length();
    for (int i = 0; i < n1; i++) {
      char c = str1.charAt(i);
      se.add(c);
    }
    int n2 = str2.length();
    for (int i = 0; i < n2; i++) {
      char d = str2.charAt(i);
      se.add(d);
    }
    for (char ch : se) {
      s += ch;
    }
    return s;
  }

  public static void main(String[] args) {
    see solution = new see();
    String str1 = "abc";
    String str2 = "bcd";
    System.out.println(solution.shortestCommonSupersequence(str1, str2)); // Output: abc
  }
}