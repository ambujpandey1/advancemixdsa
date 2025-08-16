#include <iostream>
#include <climits>
using namespace std;

class Node
{
public:
  int data;
  Node *next;
  Node(int data)
  {
    this->data = data;
    this->next = NULL;
  }
};

// Global head pointer
Node *head = NULL;

// Function to add a new element at the end of the linked list
void push_back(int newElement)
{
  if (head == NULL)
  {
    head = new Node(newElement);
    return;
  }
  Node *current = head;
  while (current->next != NULL)
  {
    current = current->next;
  }
  current->next = new Node(newElement);
}

// Function to find the maximum value in the linked list
int findMax()
{
  if (head == NULL)
    return INT_MIN; // Return minimum integer value if the list is empty

  int maxVal = head->data;
  Node *current = head;
  while (current != NULL)
  {
    if (current->data > maxVal)
      maxVal = current->data;
    current = current->next;
  }
  return maxVal;
}

// Function to find the minimum value in the linked list
int findMin()
{
  if (head == NULL)
    return INT_MAX; // Return maximum integer value if the list is empty

  int minVal = head->data;
  Node *current = head;
  while (current != NULL)
  {
    if (current->data < minVal)
      minVal = current->data;
    current = current->next;
  }
  return minVal;
}

// Function to count the number of elements in the linked list
int countElements()
{
  int count = 0;
  Node *current = head;
  while (current != NULL)
  {
    count++;
    current = current->next;
  }
  return count;
}

int main()
{
  // Adding elements to the linked list
  for (int i = 1; i <= 10; i++)
  {
    push_back(i);
  }

  // Displaying the results
  cout << "Maximum value in the list: " << findMax() << endl;
  cout << "Minimum value in the list: " << findMin() << endl;
  cout << "Total number of elements in the list: " << countElements() << endl;

  return 0;
}