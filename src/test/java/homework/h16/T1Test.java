package homework.h16;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T1Test {

  @Test
  void example1() {
    int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
    int[][] expected = {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}};
    assertThat(new T1().floodFill(image, 1, 1, 2)).isEqualTo(expected);
  }

  @Test
  void example2() {
    int[][] image = {{0, 0, 0}, {0, 0, 0}};
    int[][] expected = {{0, 0, 0}, {0, 0, 0}};
    assertThat(new T1().floodFill(image, 0, 0, 0)).isEqualTo(expected);
  }
}
