package MMAA;

public class Tree {
    int warehouseCapacity=1000;
    Node root;

    public Product search_Product(int id) {
        return search(root, id);

    }
    private Product search(Node node, int id) {
        if (node == null) {
            return null;
        }
        if (id == node.product.id) {
            return node.product;
        } else if (id < node.product.id) {
            return search(node.left, id);
        } else {
            return search(node.right, id);
        }
    }

//**********************************************************

    public void update_Product(int id, Double newPrice, Integer newQuantity) {
        Product product = search_Product(id);
        if (product == null) {
            System.out.println("product not found");
            return;
        }
 if(newPrice != null) {

        if (newPrice >= 0) {
            product.price = newPrice;
        } else {
            System.out.println("price cannot negative");
        }}

        if (newQuantity != null) {
            if (newQuantity <= product.warehouseCapacity) {
                product.quantity = newQuantity;
            } else {
                System.out.println("Quantity exceeds warehouse capacity");
            }
        }
    }
    //*********************************************************************
    public void delete_Product(int id) {

root=delete(root,id);
    }

    private Node delete(Node node, int id) {
        if (node == null) {
            System.out.println("product not found");
            return null;
        }
        if (id < node.product.id)
            node.left = delete(node.left, id);
        else if (id > node.product.id)
            node.right = delete(node.right, id);
        else {

            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {

                return node.left;
            }
            node.product=minValue(node.right);
            node.right=delete(node.right,node.product.id);

        }

return  node;
    }
private  Product minValue(Node node) {
        Node current=node;

    while (current.left != null) {
        current = current.left;
    }
    return current.product;
}
//************************************************************

public String printProducts(){
    System.out.println("\n:List of products");
        if (root==null){
            System.out.println("The warehouse is empty");
           // return "قائمة المنتجات في شجرة العادية";
        }
        printInOrder(root);
    System.out.println("---------------------------------------");
    return "List of products in the Tree BST";
}
public  void printInOrder(Node node){
        if (node!=null){
            printInOrder(node.left);
            System.out.println(node.product);
            printInOrder(node.right);
        }
}

//********************************

    public double getInventoryValue() {
        return calculateInventoryValue(root);
    }

    private double calculateInventoryValue(Node node) {
        if (node == null) return 0;
        double value = node.product.price * node.product.quantity;
        value += calculateInventoryValue(node.left);
        value += calculateInventoryValue(node.right);
        return value;
    }



    public void add_Product(int id, String name, double price, int quantity) {
        if (root == null) {
            root = new Node(new Product(id, name, price, quantity));
            System.out.println("The product has been added");
        } else {
            // البحث عن المكان المناسب للإضافة
            Node current = root;
            Node parent = null;

            while (current != null) {
                parent = current;
                if (id < current.product.id) {
                    current = current.left;
                } else if (id > current.product.id) {
                    current = current.right;
                } else {
                    System.out.println("The product already exists");
                    return;
                }
            }

            // إضافة العقدة الجديدة
            if (id < parent.product.id) {
                parent.left = new Node(new Product(id, name, price, quantity));
            } else {
                parent.right = new Node(new Product(id, name, price, quantity));
            }
            System.out.println("The product has been successfully added");
        }
    }





}