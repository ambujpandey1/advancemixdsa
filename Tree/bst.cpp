#include <iostream>
using namespace std;

class BinarySearchTree
{
private:
  class Node
  {
  public:
    int data;
    Node *left;
    Node *right;

    Node(int data)
    {
      this->data = data;
      this->left = nullptr;
      this->right = nullptr;
    }
  };

  Node *root;

  Node *insert(Node *node, int data)
  {
    if (node == nullptr)
    {
      return new Node(data);
    }
    if (data < node->data)
    {
      node->left = insert(node->left, data);
    }
    else if (data > node->data)
    {
      node->right = insert(node->right, data);
    }
    return node;
  }

  // Helper function for in-order traversal
  void inorderTraversal(Node *node)
  {
    if (node == nullptr)
    {
      return;
    }

    inorderTraversal(node->right);
    cout << node->data << " ";
    inorderTraversal(node->left);
  }

  void PreorderTraversal(Node *node)
  {
    if (node == nullptr)
    {
      return;
    }
    cout << node->data << " ";
    PreorderTraversal(node->left);
    PreorderTraversal(node->right);
  }

  void PostorderTraversal(Node *node)
  {
    if (node == nullptr)
    {
      return;
    }
    PostorderTraversal(node->left);
    PostorderTraversal(node->right);
    cout << node->data << " ";
  }

public:
  // Constructor
  BinarySearchTree()
  {
    root = nullptr;
  }

  // Destructor
  ~BinarySearchTree()
  {
    // Optional: Implement a function to delete all nodes if needed
  }

  // Public insert function
  void insert(int data)
  {
    root = insert(root, data);
  }

  // Public display function (in-order traversal)
  void display()
  {
    cout << "In-order Traversal: ";
    inorderTraversal(root);
    cout << endl;
    cout << "Pre-order Traversal: ";
    PreorderTraversal(root);
    cout << endl;
    cout << "Post-order Traversal: ";
    PostorderTraversal(root);
    cout << endl;
  }

  bool search(int data)
  {
    Node *current = root;
    while (current != nullptr)
    {
      if (data == current->data)
      {
        return true; // Found the data
      }
      else if (data < current->data)
      {
        current = current->left; // Search in the left subtree
      }
      else
      {
        current = current->right; // Search in the right subtree
      }
    }
    return false; // Data not found
  }
};

int main()
{
  BinarySearchTree bst;

  // Insert elements into the BST
  bst.insert(50);
  bst.insert(30);
  bst.insert(70);
  bst.insert(20);
  bst.insert(40);
  bst.insert(60);
  bst.insert(80);

  // Display the BST using in-order traversal
  bst.display();
  cout << "Searching for 40: " << (bst.search(40) ? "Found" : "Not Found") << endl;
  cout << "Searching for 100: " << (bst.search(100) ? "Found" : "Not Found") << endl;

  return 0;
}