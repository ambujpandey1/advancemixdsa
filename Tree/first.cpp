#include <iostream>
using namespace std;

class Tree
{
private:
  class Node
  {
  public:
    int data;
    Node *top;
    Node *bottom;

    Node(int data)
    {
      this->data = data;
      top = nullptr;
      bottom = nullptr;
    }
  };

  Node *root;

  // Helper function to delete all nodes recursively
  void deleteTree(Node *node)
  {
    if (node == nullptr)
      return;

    deleteTree(node->top);
    deleteTree(node->bottom);
    delete node;
  }

public:
  Tree()
  {
    root = nullptr;
  }

  ~Tree()
  {
    deleteTree(root);
  }

  // INSERT operation
  void insert(int data)
  {
    Node *newNode = new Node(data);
    if (root == nullptr)
    {
      root = newNode;
    }
    else
    {
      Node *current = root;
      Node *parent = nullptr;
      while (true)
      {
        parent = current;
        if (data < current->data)
        {
          current = current->top;
          if (current == nullptr)
          {
            parent->top = newNode;
            return;
          }
        }
        else
        {
          current = current->bottom;
          if (current == nullptr)
          {
            parent->bottom = newNode;
            return;
          }
        }
      }
    }
  }

  // In-order traversal to display the tree
  void inOrderTraversal(Node *node)
  {
    if (node == nullptr)
      return;

    inOrderTraversal(node->top);
    cout << node->data << " ";
    inOrderTraversal(node->bottom);
  }

  void display()
  {
    inOrderTraversal(root);
    cout << endl;
  }
};

int main()
{
  Tree tree;

  // Insert elements into the tree
  tree.insert(10);
  tree.insert(5);
  tree.insert(15);
  tree.insert(3);
  tree.insert(7);

  // Display the tree
  cout << "In-order traversal of the tree: ";
  tree.display();

  return 0;
}