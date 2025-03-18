public class BST
{
    Node root;

    public BST()
    {
        root = null;
    }
    //returns height of the tree
    public int getHeight ()
    {
        return getHeight (root);
    }
    //returns height of a node
    public int getHeight ( Node node )
    {
        if (node == null)
            return -1;
        else
            return 1 + Math.max (getHeight (node.getLeft ()), getHeight (node.getRight ()));
    }
    //returns size of the tree
    public int getSize ()
    {
        return getSize (root);
    }
    //returns size of a node
    public int getSize ( Node node )
    {
        if (node == null)
            return 0;
        else
            return 1 + getSize (node.getLeft ()) + getSize (node.getRight ());
    }
    //prints a node
    public void visit ( Node node )
    {
        System.out.println (node.data);
    }
    //prints the nodes from left to right but the root is printed out first
    public void preOrder ()
    {
        preOrder (root);
    }
    public void preOrder ( Node node )
    {
        if (node != null)
        {
            visit (node);
            preOrder (node.getLeft ());
            preOrder (node.getRight ());
        }
    }
    //prints the tree out from left to right but prints the root at the end
    public void postOrder ()
    {
        postOrder (root);
    }
    public void postOrder ( Node node )
    {
        if (node != null)
        {
            postOrder (node.getLeft ());
            postOrder (node.getRight ());
            visit (node);
        }
    }
    //prints the tree out in order
    public void inOrder ()
    {
        inOrder (root);
    }
    public void inOrder ( Node node )
    {
        if (node != null)
        {
            inOrder (node.getLeft ());
            visit (node);
            inOrder (node.getRight ());
        }
    }

    public void insert (Data d)
    {
        if (root == null)
            root = new Node (d, null, null);
        else
            insert (d, root);
    }
    public void insert ( Data d, Node node )
    {
        if (d.getTerm().compareTo(node.data.getTerm()) <= 0)
        {
            if (node.left == null)
                node.left = new Node (d, null, null);
            else
                insert (d, node.left);
        }
        else
        {
            if (node.right == null)
                node.right = new Node (d, null, null);
            else
                insert (d, node.right);
        }
    }

    public Node find ( Data d )
    {
        if (root == null)
            return null;
        else
            return find (d, root);
    }
    public Node find ( Data d, Node node )
    {
        if (d.getTerm().compareTo(node.data.getTerm()) == 0)
            return node;
        else if (d.getTerm().compareTo (node.data.getTerm()) < 0)
            return (node.left == null) ? null : find (d, node.left);
        else
            return (node.right == null) ? null : find (d, node.right);
    }

    public void delete ( Data d )
    {
        root = delete (d, root);
    }
    public Node delete ( Data d, Node node )
    {
        if (node == null) return null;
        if (d.getTerm().compareTo (node.data.getTerm()) < 0)
            node.left = delete (d, node.left);
        else if (d.getTerm().compareTo (node.data.getTerm()) > 0)
            node.right = delete (d, node.right);
        else if (node.left != null && node.right != null )
        {
            node.data = findMin (node.right).data;
            node.right = removeMin (node.right);
        }
        else
        if (node.left != null)
            node = node.left;
        else
            node = node.right;
        return node;
    }

    public Node findMin ( Node node )
    {
        if (node != null)
            while (node.left != null)
                node = node.left;
        return node;
    }

    public Node removeMin ( Node node )
    {
        if (node == null)
            return null;
        else if (node.left != null)
        {
            node.left = removeMin (node.left);
            return node;
        }
        else
            return node.right;
    }
}



    /*
            root = null;
    }

    // Insert a new statement into the BST
    public void insert(Data data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, Data data) {
        if (root == null) {
            return new Node(data);
        }

        // Compare terms to decide the position in the BST
        if (data.getTerm().compareTo(root.data.getTerm()) < 0) {
            root.left = insertRec(root.left, data);
        } else if (data.getTerm().compareTo(root.data.getTerm()) > 0) {
            root.right = insertRec(root.right, data);
        } else {
            // If the term already exists, update the statement if the new score is higher
            if (data.getConfidence() > root.data.getConfidence()) {
                root.data.setStatement(data.getStatement());
                root.data.setScore(data.getConfidence());
            }
        }

        return root;
    }
     */
