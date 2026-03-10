package MMAA;
import javax.swing.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.*;
public class ShipmentManager {
private Map<Integer, Shipment> shipments = new HashMap<>(); // تخزين الشحنات باستخدام HashMap

 public boolean addShipment(int id, String destination, double cost, LocalDate deliveryDate) {
// التحقق من القيود
if (cost < 0) {
 System.out.println("Error: Cost cannot be negative");
 return false;
 }
 if (deliveryDate.isBefore(LocalDate.now())) {
System.out.println("Error: Delivery date cannot be in the past");
 return false;
 }

 // التحقق من عدم وجود شحنة بنفس المعرف
 if (shipments.containsKey(id)) {
 System.out.println("Error: Shipment with ID " + id + " already exists");
 return false;
 }

 // إنشاء وإضافة الشحنة الجديدة
 Shipment newShipment = new Shipment(id, destination, cost, deliveryDate);
 shipments.put(id, newShipment);
 System.out.println("Shipment added successfully");
 return true;
}

// البحث عن شحنة باستخدام المعرف
public Shipment findShipment(int id) {
 Shipment shipment = shipments.get(id);
 if (shipment == null) {
 System.out.println("Error: Shipment with ID " + id + " not found");
 }
 return shipment;
 }
     public boolean updateDeliveryDate(int id, LocalDate newDeliveryDate) {
 Shipment shipment = findShipment(id);
 if (shipment == null) {
 return false; // الشحنة غير موجودة
 }

 // التحقق من أن التاريخ الجديد ليس في الماضي
 if (newDeliveryDate.isBefore(LocalDate.now())) {
System.out.println("Error: New delivery date cannot be in the past");
return false;

        }
 shipment.setDeliveryDate(newDeliveryDate);
 System.out.println("Delivery date updated successfully");
 return true;}
    // (إضافي) عرض جميع الشحنات
         public void displayAllShipments(JTextArea outputArea) {
 if (shipments.isEmpty()) {
System.out.println("No shipments available");
return;
  }
 System.out.println("List of all shipments:");
 shipments.forEach((id, shipment) -> {
 System.out.printf("ID: %d, Destination: %s, Cost: %.2f, Delivery Date: %s%n",
                       id, shipment.getDestination(), shipment.getCost(), shipment.getDeliveryDate());
 });
 }
// (إضافي) حذف شحنة
public boolean deleteShipment(int id) {
if (shipments.remove(id) != null) {
 System.out.println("Shipment deleted successfully");
 return true;
 }
 System.out.println("Error: Shipment with ID " + id + " not found");
 return false;

           }

 public List<Shipment> getAllShipments() {
  return new ArrayList<>(shipments.values());
 }
 public Map<Integer, Shipment> getShipments() {
  return shipments;
 }


    }



