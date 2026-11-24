package traversal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Ветка дерева с потомками. */
public class Branch implements Node {
  private final int value;
  private final List<Node> children;

  Branch(int value, Node... children) {
    this.value = value;
    this.children = Collections.unmodifiableList(Arrays.asList(children.clone()));
  }

  public List<Node> children() {
    return children;
  }

  public void print() {
    System.out.println("branch value " + value);
  }

  public void accept(NodeVisitor visitor) {
    visitor.visit(this);
  }
}
