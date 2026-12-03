package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class T1Test {

  @Test
  void example1() {
    T1.TreeNode root =
        new T1.TreeNode(
            4,
            new T1.TreeNode(2, new T1.TreeNode(1), new T1.TreeNode(3)),
            new T1.TreeNode(7, new T1.TreeNode(6), new T1.TreeNode(9)));

    T1.TreeNode inverted = new T1().invertTree(root);

    assertThat(inverted.val).isEqualTo(4);
    assertThat(inverted.left.val).isEqualTo(7);
    assertThat(inverted.left.left.val).isEqualTo(9);
    assertThat(inverted.left.right.val).isEqualTo(6);
    assertThat(inverted.right.val).isEqualTo(2);
    assertThat(inverted.right.left.val).isEqualTo(3);
    assertThat(inverted.right.right.val).isEqualTo(1);
  }
}
