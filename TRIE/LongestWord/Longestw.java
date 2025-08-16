package TRIE.LongestWord;

public class Longestw {
  public static class Node {
    Node[] children = new Node[26];
    boolean eow;

    public Node() {
      for (int i = 0; i < 26; i++) {
        children[i] = null;
      }
    }
  }

  // insert a word into the trie or create a trie
  public static Node root = new Node();

  public static void insert(String word) {
    Node curr = root;
    for (int i = 0; i < word.length(); i++) {
      int idx = word.charAt(i) - 'a';
      if (curr.children[idx] == null) {
        curr.children[idx] = new Node();
      }
      if (i == word.length() - 1) {
        curr.children[idx].eow = true;
      }
      curr = curr.children[idx];
    }

  }

  // Longest word with all prefixes in the trie
  static String ans = "";

  static void longestWord(Node root, StringBuilder temp) { // O(L)
    if (root == null) {
      return;
    }
    for (int i = 0; i < 26; i++) {
      if (root.children[i] != null && root.children[i].eow) {
        temp.append((char) (i + 'a'));
        if (temp.length() > ans.length()) {
          ans = temp.toString();
        }
        longestWord(root.children[i], temp);
        temp.deleteCharAt(temp.length() - 1);
      }
    }
  }

  public static void main(String[] args) {
    String words[] = { "a", "banana", "app", "appl", "ap", "apply", "apple" };
    for (int i = 0; i < words.length; i++) {
      insert(words[i]);
    }
    longestWord(root, new StringBuilder(""));
    System.out.println(ans);
  }
}
