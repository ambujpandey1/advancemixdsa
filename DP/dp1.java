public class dp1 {
  // recursion and memoization
  private static int lcs(String s1, String s2, int i, int j, int[][] dp) {
    if (i == -1 || j == -1)
      return 0;
    if (dp[i][j] != -1)
      return dp[i][j];
    // If the characters match, move diagonally in the dp array
    // and add 1 to the result
    // If the characters do not match, move in the direction of the maximum value
    if (s1.charAt(i) == s2.charAt(j))
      // match
      return dp[i][j] = 1 + lcs(s1, s2, i - 1, j - 1, dp);
    // not match
    return dp[i][j] = Math.max(lcs(s1, s2, i - 1, j, dp), lcs(s1, s2, i, j - 1, dp));
  }

  public static void main(String[] args) {
    // String s1 = "SUNDAY";
    // String s2 = "SATURDAY";
    String s1 = "CAT";
    String s2 = "CUT";
    int m = s1.length();
    int n = s2.length();
    // by using tabulation O(n*m) time and O(n) space
    int[] cur = new int[n + 1];
    int[] prev = new int[n + 1];
    for (int j = 0; j <= n; j++)
      prev[j] = 0;

    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
          cur[j] = 1 + prev[j - 1];
        } else {
          cur[j] = Math.max(prev[j], cur[j - 1]);
        }
        prev = cur;
      }
    }
    System.out.println("Length of LCS is " + prev[n]);

    int lcslength = prev[n];
    int ansOp = Math.max(s1.length() - lcslength, s2.length() - lcslength);

    System.out.println("No of operation(To convert s1 into s2) " + ansOp);
  }
}

// dp array to store the lengths of longest common subsequence
// tabulation
// int[][] dp = new int[m + 1][n + 1];
// for (int j = 0; j <= n; j++)
// dp[0][j] = 0;
// for (int i = 0; i <= m; i++)
// dp[i][0] = 0;