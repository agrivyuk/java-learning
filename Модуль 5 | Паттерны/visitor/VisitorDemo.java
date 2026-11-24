package visitor;

import traversal.Branch;
import traversal.Leaf;
import traversal.Node;
import traversal.NodeVisitor;
import traversal.Tree;
import traversal.TreeDemo;

/** Пример обработки веток и листьев. */
public class VisitorDemo {
  // применяем действие к вершинам
  static void visitAll(Iterable<Node> nodes, NodeVisitor visitor) {
    for (Node node : nodes) {
      node.accept(visitor);
    }
  }

  /** Обходит дерево с посетителем. */
  public static void main(String[] args) {
    Tree tree = new Tree(TreeDemo.sampleTree(), TreeDemo::breadthFirst);
    visitAll(
        tree,
        new NodeVisitor() {
          @Override
          public void visit(Branch branch) {
            System.out.println("I found branch");
          }

          @Override
          public void visit(Leaf leaf) {
            System.out.println("I found leaf");
          }
        });
  }
}
