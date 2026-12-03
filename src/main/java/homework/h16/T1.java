package homework.h16;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/flood-fill/
public class T1 {
  public int[][] floodFill(int[][] image, int sr, int sc, int color) {
    int startColor = image[sr][sc];
    if (startColor == color) {
      return image;
    }

    int rows = image.length;
    int cols = image[0].length;
    Queue<int[]> queue = new LinkedList<>();
    queue.add(new int[] {sr, sc});
    image[sr][sc] = color;

    while (!queue.isEmpty()) {
      int[] cell = queue.poll();
      int r = cell[0];
      int c = cell[1];

      if (r + 1 < rows && image[r + 1][c] == startColor) {
        image[r + 1][c] = color;
        queue.add(new int[] {r + 1, c});
      }
      if (r - 1 >= 0 && image[r - 1][c] == startColor) {
        image[r - 1][c] = color;
        queue.add(new int[] {r - 1, c});
      }
      if (c + 1 < cols && image[r][c + 1] == startColor) {
        image[r][c + 1] = color;
        queue.add(new int[] {r, c + 1});
      }
      if (c - 1 >= 0 && image[r][c - 1] == startColor) {
        image[r][c - 1] = color;
        queue.add(new int[] {r, c - 1});
      }
    }

    return image;
  }
}
