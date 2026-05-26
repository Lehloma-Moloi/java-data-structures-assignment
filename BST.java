/**
 * The BST class represents a Binary Search Tree data structure.
 * It supports insertion, search, and traversal operations.
 */
public class BST
{
    Node root;

    /**
     * Constructs an empty BST.
     */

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

    /**
     * Inserts a new node into the BST.
     *
     * @param d the data to insert
     */
    public void insert (Data d)
    {
        if (root == null)
            root = new Node (d, null, null);
        else
            insert (d, root);
    }

    /**
     * Inserts a new node into the BST.
     *
     * @param d the data to insert
     */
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

    /**
     * Searches for a node with the specified data.
     *
     * @param d the data to search for
     * @return the node containing the data if found, otherwise null
     */
    public Node find ( Data d )
    {
        if (root == null)
            return null;
        else
            return find (d, root);
    }

    /**
     * Searches for a node with the specified data.
     *
     * @param d the data to search for
     * @return the node containing the data if found, otherwise null
     */
    public Node find ( Data d, Node node )
    {
        if (d.getTerm().compareTo(node.data.getTerm()) == 0)
            return node;
        else if (d.getTerm().compareTo (node.data.getTerm()) < 0)
            return (node.left == null) ? null : find (d, node.left);
        else
            return (node.right == null) ? null : find (d, node.right);
    }

    /**
     * find the minumum node. this is a helper method
     */
    public Node findMin ( Node node )
    {
        if (node != null)
            while (node.left != null)
                node = node.left;
        return node;
    }


    /**
     * remove the minumum node. this is a helper method
     */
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