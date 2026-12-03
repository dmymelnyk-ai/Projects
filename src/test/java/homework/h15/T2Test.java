package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T2Test {

  @Test
  void example1() {
    T2.TreeNode root =
        new T2.TreeNode(
            10,
            new T2.TreeNode(5, new T2.TreeNode(3), new T2.TreeNode(7)),
            new T2.TreeNode(15, null, new T2.TreeNode(18)));

    assertThat(new T2().rangeSumBST(root, 7, 15)).isEqualTo(32);
  }
}
