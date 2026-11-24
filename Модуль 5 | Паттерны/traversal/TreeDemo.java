package traversal;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/** Примеры обхода дерева. */
public class TreeDemo {
  // обходим дерево в глубину
  static Iterator<Node> depthFirst(Node root) {
    Deque<Node> stack = new ArrayDeque<>();
    stack.push(root);
    return new Iterator<Node>() {
      public boolean hasNext() {
        return !stack.isEmpty();
      }

      public Node next() {
        Node node = stack.pop();
        List<Node> children = node.children();
        for (int i = children.size() - 1; i >= 0; i--) {
          stack.push(children.get(i));
        }
        return node;
      }
    };
  }

  /** Обходит дерево в ширину. */
  public static Iterator<Node> breadthFirst(Node root) {
    Queue<Node> queue = new ArrayDeque<>();
    queue.add(root);
    return new Iterator<Node>() {
      public boolean hasNext() {
        return !queue.isEmpty();
      }

      public Node next() {
        Node node = queue.remove();
        queue.addAll(node.children());
        return node;
      }
    };
  }

  /** Создает дерево для обоих примеров. */
  public static Node sampleTree() {
    return new Branch(5, new Branch(8, new Leaf(2), new Leaf(3)), new Leaf(9));
  }

  /** Показывает обходы в глубину и ширину. */
  public static void main(String[] args) {
    Node root = sampleTree();
    System.out.println("DFS");
    for (Node node : new Tree(root, TreeDemo::depthFirst)) {
      node.print();
    }
    System.out.println("BFS");
    for (Node node : new Tree(root, TreeDemo::breadthFirst)) {
      node.print();
    }
  }
}
