package MMAA;
import javax.swing.*;
public class DeliveryPrioritySystem {

    private DeliveryOrder[] heap;
        private int size;
        private int capacity;

        public DeliveryPrioritySystem(int capacity) {
            this.capacity = capacity;
            this.heap = new DeliveryOrder[capacity];
            this.size = 0;
        }

    public DeliveryOrder[] getHeap() {
        return heap;
    }

    public int getSize() {
        return size;
    }

    // إضافة طلب جديد
        public boolean addOrder(DeliveryOrder order) {
            if (size == capacity) {
                System.out.println("The priority management system is full!");
                return false;
            }
if (findOrder(order.getOrderId()) !=null) {

    System.out.println(" Pre-existing order with the same ID");
return false;
}

            heap[size] = order;
            heapifyUp(size);
            size++;
            System.out.println("The request has been successfully added!");
return true;
        }

        // استرجاع الطلب ذو الأولوية العالية
        public DeliveryOrder getHighestPriority() {
            if (size == 0) {
                System.out.println("There are no requests in the system");
                return null;
            }
            return heap[0];
        }

        // إزالة الطلب ذو الأولوية العالية
        public DeliveryOrder removeHighestPriority() {
            if (size == 0) {
                System.out.println("There are no requests in the system");
                return null;
            }

            DeliveryOrder highest = heap[0];
            heap[0] = heap[size - 1];
            size--;
            heapifyDown(0);
            return highest;
        }

        // تحديث أولوية طلب
        public boolean updateOrderPriority(int orderId, int newPriority) {
            for (int i = 0; i < size; i++) {
                if (heap[i].getOrderId() == orderId) {
                    int oldPriority = heap[i].getPriority();
                    heap[i].setPriority(newPriority);

                    if (newPriority > oldPriority) {
                        heapifyUp(i);
                    } else {
                        heapifyDown(i);
                    }
                    return true;
                }
            }
            System.out.println(" The order was not found: " + orderId);
            return false;
        }

        // عرض جميع الطلبات
        public void displayAllOrders(JTextArea outputArea) {
            if (size == 0) {
                System.out.println("There are no requests in the system");
                return;
            }

            System.out.println("\n:All delivery orders");
            for (int i = 0; i < size; i++) {
                System.out.println(heap[i]);
            }
            System.out.println("---------------------------------------");
        }

        // دوال مساعدة لتنظيم الكومة
        private void heapifyUp(int index) {
            int parent = (index - 1) / 2;
            while (index > 0 && heap[index].getPriority() > heap[parent].getPriority()) {
                swap(index, parent);
                index = parent;
                parent = (index - 1) / 2;
            }
        }

        private void heapifyDown(int index) {
            int largest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < size && heap[left].getPriority() > heap[largest].getPriority()) {
                largest = left;
            }

            if (right < size && heap[right].getPriority() > heap[largest].getPriority()) {
                largest = right;
            }

            if (largest != index) {
                swap(index, largest);
                heapifyDown(largest);
            }
        }

        private void swap(int i, int j) {
            DeliveryOrder temp = heap[i];
            heap[i] = heap[j];
            heap[j] = temp;
        }
    public double getTotalCost() {
        double total = 0;
       for (int i=0;i<size;i++){
           total +=heap[i].getCost();
       }
        return total;
    }

    public DeliveryOrder findOrder(int orderId){
            for (int i=0;i<size;i++){
                if (heap[i].getOrderId()==orderId){
                    return  heap[i];
                }
            }
            return null;

    }
    public boolean updateOrderCost(int orderId,double newCost ){
            for (int i=0;i<size;i++){
                if (heap[i].getOrderId()==orderId){
                    heap[i].setCost(newCost);
                    heapifyDown(i);
                    return true;
                }
            }
            return false;

    }

        public DeliveryOrder[] getHeapArray() {
            DeliveryOrder[] result = new DeliveryOrder[size];
            for (int i = 0; i < size; i++) {
                result[i] = heap[i];
            }
            return result;
        }


    }


