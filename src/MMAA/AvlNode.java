package MMAA;

public class AvlNode {
    Product product;
    AvlNode left;
    AvlNode right;
    int height;
    public AvlNode(Product product) {
        this.product = product;
        this.height=1;
    }

}
