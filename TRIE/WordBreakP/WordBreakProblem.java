package TRIE.WordBreakP;

public class WordBreakProblem {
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

  // searching a word in the trie
  public static boolean search(String key) { // O(L)
    Node curr = root;

    for (int i = 0; i < key.length(); i++) {
      int idx = key.charAt(i) - 'a';
      Node node = curr.children[idx];
      if (node == null) {
        return false;
      }
      if (i == key.length() - 1 && node.eow == false) {
        return false;
      }
      curr = curr.children[idx];
    }
    return true;
  }

  // WordBreak problems
  public static boolean wordBreak(String key) {
    if (key.length() == 0) {
      return true;
    }
    for (int i = 1; i <= key.length(); i++) {
      String firstPart = key.substring(0, i);
      String secondPart = key.substring(i);
      if (search(firstPart) && wordBreak(secondPart)) {
        return true;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    // WordBreak problems
    String words[] = { "i", "like", "sam", "samsung", "mobile", "ice" };
    for (int i = 0; i < words.length; i++) {
      insert(words[i]);
    }
    String key = "ilikesamsung";
    System.out.println(wordBreak(key));
  }

}
