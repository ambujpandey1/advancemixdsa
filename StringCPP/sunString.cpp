// wap in cpp print all substring of given string
#include <iostream>
#include <string>
using namespace std;
#include <unordered_map>

void printSubstrings(string str)
{
  int c = 0;
  int n = str.length();
  for (int i = 0; i < n; i++)
  {
    for (int j = i; j < n; j++)
    {
      for (int k = i; k <= j; k++)
      {
        cout << str[k];
      }
      cout << endl;
      c++;
    }
  }
  cout << "Total Substrings: " << c << endl;
}

void printSubstrings1(string str)
{
  int c = 0;
  int n = str.length();
  for (int i = 0; i < n; i++)
  {
    for (int j = i; j < n; j++)
    {
      cout << str.substr(i, j - i + 1) << endl;
      c++;
    }
  }
  cout << "Total Substrings: " << c << endl;
}
int main()
{
  // string str = "abcxyzabcxyaa";
  string str = "abc";
  // printSubstrings(str);
  printSubstrings1(str);
}