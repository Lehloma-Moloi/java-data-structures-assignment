/**
 * The Node class represents a node in a Binary Search Tree (BST).
 * Each node contains a Data object and references to its left and right children.
 */
public class Node
{
    Data data;
    int height;
    Node left;
    Node right;

    /**
     * Constructs a new Node with the specified data and child nodes.
     *
     * @param data  the data to store in the node
     * @param left  the left child node
     * @param right the right child node
     */
    public Node(Data data, Node left, Node right)
    {
        this.data=data;
        this.left=left;
        this.right=right;
        height=0;
    }
    public Node()
    {
        this.data=null;
        this.left=null;
        this.right=null;
    }
    public Node(Data term)
    {
        this.data=term;
        this.left=null;
        this.right=null;
        height=0;
    }
    /**
     * Returns the left child node.
     *
     * @return the left child node
     */
    public Node getLeft()
    {
        return this.left;
    }
    /**
     * Returns the right child node.
     *
     * @return the right child node
     */
    public Node getRight()
    {
        return this.right;
    }
}


