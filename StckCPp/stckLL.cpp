#include <iostream>
using namespace std;

// Node structure
struct Node
{
  int data;
  Node *next;
};

// Stack class
class Stack
{
private:
  Node *top; // Pointer to the top of the stack
  int count; // To keep track of the number of elements in the stack

public:
  // Constructor
  Stack()
  {
    top = NULL;
    count = 0;
  }

  // Push an element onto the stack (pushFront)
  void push(int value)
  {
    Node *newNode = new Node();
    newNode->data = value;
    newNode->next = top;
    top = newNode;
    count++;
  }

  // Pop an element from the stack
  void pop()
  {
    if (isEmpty())
    {
      cout << "Stack underflow! Cannot pop from an empty stack." << endl;
      return;
    }
    Node *temp = top;
    top = top->next;
    delete temp;
    count--;
  }

  // Peek the top element of the stack
  int peek()
  {
    if (isEmpty())
    {
      cout << "Stack is empty! No top element." << endl;
      return -1; // Return -1 to indicate an empty stack
    }
    return top->data;
  }

  // Check if the stack is empty
  bool isEmpty()
  {
    return top == NULL;
  }

  // Get the size of the stack
  int size()
  {
    return count;
  }

  // Reverse the stack using recursion
  void reverseStack()
  {
    if (isEmpty())
    {
      return;
    }
    int topElement = peek();
    pop();
    reverseStack();
    insertAtBottom(topElement);
  }

  // Helper function to insert an element at the bottom of the stack
  void insertAtBottom(int value)
  {
    if (isEmpty())
    {
      push(value);
      return;
    }
    int topElement = peek();
    pop();
    insertAtBottom(value);
    push(topElement);
  }

  void display()
  {
    if (isEmpty())
    {
      cout << "Stack is empty!" << endl;
      return;
    }
    Node *current = top;
    cout << "Stack elements (top to bottom): ";
    while (current != NULL)
    {
      cout << current->data << " ";
      current = current->next;
    }
    cout << endl;
  }
  bool search(int value)
  {
    Node *current = top;
    while (current != NULL)
    {
      if (current->data == value)
      {
        return true; // Element found
      }
      current = current->next;
    }
    return false; // Element not found
  }
  // Destructor to free memory
  ~Stack()
  {
    while (!isEmpty())
    {
      pop();
    }
    cout << "\n\nStack memory cleared" << endl;
  }
};

int main()
{
  Stack s;

  // Push elements onto the stack
  s.push(10);
  s.push(20);
  s.push(30);

  // Display the stack before reversing
  cout << "Top element before reversing: " << s.peek() << endl;

  s.display();
  // Reverse the stack
  s.reverseStack();
  s.display();
  // Display the stack after reversing
  cout << "Top element after reversing: " << s.peek() << endl;
  cout << "Top element after reversing: " << s.peek() << endl;
  cout << "Top element after reversing: " << s.peek() << endl;

  // search for an element
  int searchValue = 2;

  if (s.search(searchValue))
  {
    cout << "Present";
  }
  else
  {
    cout << "Not Present";
  }

  return 0;
}