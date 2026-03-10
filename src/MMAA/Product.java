package MMAA;

public class Product {
    int id;
    String name;
    double price;
    int quantity;
     int warehouseCapacity=1000;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", warehouseCapacity=" + warehouseCapacity +
                '}';
    }
}
