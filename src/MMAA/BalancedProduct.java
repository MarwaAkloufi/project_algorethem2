package MMAA;

public class BalancedProduct {
    int warehouseCapacity=1000;

    private AvlNode root;
    private int height(AvlNode node){
        return (node==null) ? 0 : node.height;
    }
private int balanceFactor(AvlNode node){
        return (node==null)? 0 : height(node.left)-height(node.right);

}
private AvlNode rightRotate(AvlNode y){
        AvlNode x=y.left;
        AvlNode T=x.right;
        x.right=y;
        y.left=T;
  y.height=Math.max(height(y.left),height(y.right))  +1;
  x.height=Math.max(height(x.left),height(x.right)) +1;
  return x;
}
    private AvlNode leftRotate(AvlNode x){
        AvlNode y=x.left;
        AvlNode T=y.right;

        y.right=x;
        x.left=T;

        x.height=Math.max(height(x.left),height(x.right))  +1;
        y.height=Math.max(height(y.left),height(y.right)) +1;
        return y;
    }

    public void addProduct(int id, String name, double price, int quantity) {
        if (price < 0 || quantity > 1000) {
            System.out.println("Invalid price or quantity");
            return;
        }

        Product newProduct = new Product(id, name, price, quantity);
        root = insert(root, newProduct);
    }

    private AvlNode insert(AvlNode node, Product product) {
        if (node == null) {
            return new AvlNode(product);
        }

        if (product.id < node.product.id) {
            node.left = insert(node.left, product);
        } else if (product.id > node.product.id) {
            node.right = insert(node.right, product);
        } else {
            System.out.println("Product already exists");
            return node;
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = balanceFactor(node);

        // Left Left
        if (balance > 1 && product.id < node.left.product.id) {
            return rightRotate(node);
        }

        // Right Right
        if (balance < -1 && product.id > node.right.product.id) {
            return leftRotate(node);
        }

        // Left Right
        if (balance > 1 && product.id > node.left.product.id) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left
        if (balance < -1 && product.id < node.right.product.id) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }


    public Product searchProduct(int id) {
        AvlNode node = search(root, id);
        return (node == null) ? null : node.product;
    }

    private AvlNode search(AvlNode node, int id) {
        if (node == null)
            return null;

        if (id == node.product.id)
            return node;
        else if (id < node.product.id)
            return search(node.left, id);
        else
            return search(node.right, id);
    }
    //*************************************

    public void updateProduct(int id, Double newPrice, Integer newQuantity) {
        AvlNode node = search(root, id);
        if (node == null) {
            System.out.println(" The product does not exist");
            return;
        }

        Product p = node.product;
        if (newPrice != null) {
            if (newPrice >= 0) {
                p.price = newPrice;
            } else {
                System.out.println("The price can not be negative");
            }
        }

        if (newQuantity != null) {
            if (newQuantity >= 0 && newQuantity <= 1000) {
                p.quantity = newQuantity;
            } else {
                System.out.println("The quantity should be between 0 و 1000");
            }
        }
        //***********************************
    }


    public String printProducts(){
        System.out.println("\n: List of products");
        if (root==null){
            System.out.println(" The warehouse is empty");
            return null;
        }
        printInOrder(root);
        System.out.println("---------------------------------------");
        return null;
    }
    public  void printInOrder(AvlNode node){
        if (node!=null){
            printInOrder(node.left);
            System.out.println(node.product);
            printInOrder(node.right);
        }
    }
//*****************************


    public double getInventoryValue() {
        return calculateInventoryValue(root);
    }

    private double calculateInventoryValue(AvlNode node) {
        if (node == null) return 0;
        double value = node.product.price * node.product.quantity;
        value += calculateInventoryValue(node.left);
        value += calculateInventoryValue(node.right);
        return value;
    }


    public AvlNode getRoot() {

        return root;
    }
}
