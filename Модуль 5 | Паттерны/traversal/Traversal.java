package traversal;

import java.util.Iterator;

/** Порядок обхода дерева. */
public interface Traversal {
  Iterator<Node> iterator(Node root);
}
