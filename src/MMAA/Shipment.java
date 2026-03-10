package MMAA;
import java.time.LocalDate;
public class Shipment {

 int id;
 String destination; // وجهة الشحنة
double cost;// تكلفة الشحنة (يجب أن تكون غير سالبة)
 LocalDate deliveryDate; // تاريخ التسليم المقرر (يجب أن يكون في المستقبل)
 public Shipment(int id, String destination, double cost, LocalDate deliveryDate) {
     this.destination = destination;
     this.cost = cost;
     this.deliveryDate = deliveryDate;
 }
         public int getId() { return id; }
 public String getDestination() { return destination; }
public double getCost() { return cost; }
public LocalDate getDeliveryDate() { return deliveryDate; }
        public void setDestination(String destination) { this.destination = destination; }
public void setCost(double cost)
{ this.cost = cost; }
 public void setDeliveryDate(LocalDate deliveryDate)
 { this.deliveryDate = deliveryDate; }


    @Override
    public String toString() {
        return "Shipment{" +
                "id=" + id +
                ", destination='" + destination + '\'' +
                ", cost=" + cost +
                ", deliveryDate=" + deliveryDate +
                '}';
    }
}
