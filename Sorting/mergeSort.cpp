#include <iostream>
#include <vector>
using namespace std;

class MergeSort
{
private:
  vector<int> arr;

  // Helper function to merge two halves
  void merge(int left, int mid, int right)
  {
    int n1 = mid - left + 1;
    int n2 = right - mid;

    // Create temporary arrays
    vector<int> leftArr(n1), rightArr(n2);

    // Copy data to temporary arrays
    for (int i = 0; i < n1; i++)
      leftArr[i] = arr[left + i];
    for (int i = 0; i < n2; i++)
      rightArr[i] = arr[mid + 1 + i];

    // Merge the temporary arrays back into arr
    int i = 0, j = 0, k = left;
    while (i < n1 && j < n2)
    {
      if (leftArr[i] <= rightArr[j])
      {
        arr[k] = leftArr[i];
        i++;
      }
      else
      {
        arr[k] = rightArr[j];
        j++;
      }
      k++;
    }

    // Copy remaining elements of leftArr, if any
    while (i < n1)
    {
      arr[k] = leftArr[i];
      i++;
      k++;
    }

    // Copy remaining elements of rightArr, if any
    while (j < n2)
    {
      arr[k] = rightArr[j];
      j++;
      k++;
    }
  }

  // Recursive function to perform merge sort
  void mergeSortRecursive(int left, int right)
  {
    if (left < right)
    {
      int mid = left + (right - left) / 2;

      // Recursively sort first and second halves
      mergeSortRecursive(left, mid);
      mergeSortRecursive(mid + 1, right);

      // Merge the sorted halves
      merge(left, mid, right);
    }
  }

public:
  // Constructor to initialize the array
  MergeSort(const vector<int> &inputArr) : arr(inputArr)
  {
    cout << "MergeSort object created!" << endl;
  }

  // Destructor
  ~MergeSort()
  {
    cout << "MergeSort object destroyed!" << endl;
  }

  // Function to sort the array
  void sort()
  {
    mergeSortRecursive(0, arr.size() - 1);
  }

  // Function to display the array
  void display() const
  {
    for (int num : arr)
    {
      cout << num << " ";
    }
    cout << endl;
  }
};

int main()
{
  vector<int> inputArr = {38, 27, 43, 3, 9, 82, 10};

  // Create MergeSort object
  MergeSort ms(inputArr);

  cout << "Original array: ";
  ms.display();

  // Perform merge sort
  ms.sort();

  cout << "Sorted array: ";
  ms.display();

  return 0;
}