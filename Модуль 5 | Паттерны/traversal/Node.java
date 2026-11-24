package traversal;

import java.util.List;

/** Вершина дерева. */
public interface Node {
  void print();

  List<Node> children();

  void accept(NodeVisitor visitor);
}
