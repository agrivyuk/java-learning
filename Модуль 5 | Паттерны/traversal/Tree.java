package traversal;

import java.util.Iterator;

/** Дерево с выбранным обходом. */
public class Tree implements Iterable<Node> {
  private final Node root;
  private final Traversal traversal;

  /** Создает дерево с указанным обходом. */
  public Tree(Node root, Traversal traversal) {
    this.root = root;
    this.traversal = traversal;
  }

  @Override
  public Iterator<Node> iterator() {
    return traversal.iterator(root);
  }
}
