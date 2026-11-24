package traversal;

/** Действия для веток и листьев. */
public interface NodeVisitor {
  void visit(Branch branch);

  void visit(Leaf leaf);
}
