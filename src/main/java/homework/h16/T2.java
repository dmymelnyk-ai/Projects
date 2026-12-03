package homework.h16;

// https://leetcode.com/problems/find-the-town-judge/
public class T2 {
  public int findJudge(int n, int[][] trust) {
    int[] trustsSomeone = new int[n + 1];
    int[] trustedBy = new int[n + 1];

    for (int i = 0; i < trust.length; i++) {
      int a = trust[i][0];
      int b = trust[i][1];
      trustsSomeone[a]++;
      trustedBy[b]++;
    }

    for (int i = 1; i <= n; i++) {
      if (trustsSomeone[i] == 0 && trustedBy[i] == n - 1) {
        return i;
      }
    }

    return -1;
  }
}
