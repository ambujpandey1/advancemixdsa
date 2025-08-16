package TRIE.CountUniqueNode;

public class countUniqueNode {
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

  public static int countNode(Node root) { // O(N)
    if (root == null) {
      return 0;
    }
    int count = 0;
    for (int i = 0; i < 26; i++) {
      if (root.children[i] != null) {
        count += countNode(root.children[i]);
      }
    }
    return count + 1;
  }

  public static void main(String[] args) {
    String str = "ababa";
    for (int i = 0; i < str.length(); i++) {
      insert(str.substring(i));
    }
    System.out.println(countNode(root));

  }
}
