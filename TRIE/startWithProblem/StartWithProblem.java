package TRIE.startWithProblem;

public class StartWithProblem {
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

  // startWith problems
  public static boolean startsWith(String prefix) { // O(L)

    Node curr = root;
    for (int i = 0; i < prefix.length(); i++) {
      int idx = prefix.charAt(i) - 'a';
      Node node = curr.children[idx];
      if (node == null) {
        return false;
      }
      curr = curr.children[idx];
    }
    return true;
  }

  public static void main(String[] args) {
    // startWith problems
    String[] words = { "apple", "app", "mango", "man", "woman" };
    for (int i = 0; i < words.length; i++) {
      insert(words[i]);
    }
    String prefix = "wo";
    System.out.println(startsWith(prefix));
  }
}
