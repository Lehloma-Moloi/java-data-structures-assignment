public class Node
{
    Data data;
    int height;
    Node left;
    Node right;
    //Set the values for the left and right node and the height of the node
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
    //Returns the left node
    public Node getLeft()
    {
        return this.left;
    }
    //returns the right node.
    public Node getRight()
    {
        return this.right;
    }
}


