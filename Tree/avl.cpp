#include <iostream>
using namespace std;

// Node class
class Node
{
public:
  int data;
  Node *left;
  Node *right;
  int height;

  Node(int value)
  {
    data = value;
    left = right = nullptr;
    height = 1; // Height of a new node is 1
  }
};

// AVL Tree class
class AVLTree
{
private:
  // Get the height of a node
  int getHeight(Node *node)
  {
    return node == nullptr ? 0 : node->height;
  }

  // Get the balance factor of a node
  int getBalanceFactor(Node *node)
  {
    return node == nullptr ? 0 : getHeight(node->left) - getHeight(node->right);
  }

  // Right rotate
  Node *rightRotate(Node *y)
  {
    Node *x = y->left;
    Node *T2 = x->right;

    // Perform rotation
    x->right = y;
    y->left = T2;

    // Update heights
    y->height = max(getHeight(y->left), getHeight(y->right)) + 1;
    x->height = max(getHeight(x->left), getHeight(x->right)) + 1;

    // Return new root
    return x;
  }

  // Left rotate
  Node *leftRotate(Node *x)
  {
    Node *y = x->right;
    Node *T2 = y->left;

    // Perform rotation
    y->left = x;
    x->right = T2;

    // Update heights
    x->height = max(getHeight(x->left), getHeight(x->right)) + 1;
    y->height = max(getHeight(y->left), getHeight(y->right)) + 1;

    // Return new root
    return y;
  }

  // Insert a node into the AVL tree
  Node *insert(Node *node, int key)
  {
    // Perform normal BST insertion
    if (node == nullptr)
    {
      return new Node(key);
    }

    if (key < node->data)
    {
      node->left = insert(node->left, key);
    }
    else if (key > node->data)
    {
      node->right = insert(node->right, key);
    }
    else
    {
      // Duplicate keys are not allowed
      return node;
    }

    // Update the height of the current node
    node->height = 1 + max(getHeight(node->left), getHeight(node->right));

    // Get the balance factor
    int balance = getBalanceFactor(node);

    // Perform rotations to balance the tree
    // Left Left Case
    if (balance > 1 && key < node->left->data)
    {
      return rightRotate(node);
    }

    // Right Right Case
    if (balance < -1 && key > node->right->data)
    {
      return leftRotate(node);
    }

    // Left Right Case
    if (balance > 1 && key > node->left->data)
    {
      node->left = leftRotate(node->left);
      return rightRotate(node);
    }

    // Right Left Case
    if (balance < -1 && key < node->right->data)
    {
      node->right = rightRotate(node->right);
      return leftRotate(node);
    }

    return node;
  }

  // In-order traversal
  void inorderTraversal(Node *node)
  {
    if (node == nullptr)
    {
      return;
    }
    inorderTraversal(node->left);
    cout << node->data << " ";
    inorderTraversal(node->right);
  }

public:
  Node *root;

  // Constructor
  AVLTree()
  {
    root = nullptr;
  }

  // Insert a key into the AVL tree
  void insert(int key)
  {
    root = insert(root, key);
  }

  // Display the AVL tree using in-order traversal
  void display()
  {
    cout << "In-order Traversal: ";
    inorderTraversal(root);
    cout << endl;
  }
};

int main()
{
  AVLTree avl;

  // Insert elements into the AVL tree
  avl.insert(10);
  avl.insert(20);
  avl.insert(30);
  avl.insert(40);
  avl.insert(50);
  avl.insert(25);

  // Display the AVL tree
  avl.display();

  return 0;
}