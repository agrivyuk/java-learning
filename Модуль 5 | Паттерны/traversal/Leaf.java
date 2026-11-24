package traversal;

import java.util.Collections;
import java.util.List;

/** Лист дерева без потомков. */
public class Leaf implements Node {
  private final int value;

  Leaf(int value) {
    this.value = value;
  }

  public List<Node> children() {
    return Collections.emptyList();
  }

  public void print() {
    System.out.println("leaf value " + value);
  }

  public void accept(NodeVisitor visitor) {
    visitor.visit(this);
  }
}
