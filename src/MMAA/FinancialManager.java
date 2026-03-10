package MMAA;
import java.time.LocalDate;

public class FinancialManager {

        private double budgetLimit = 100000; // الحد الأقصى للميزانية
        private double currentExpenses = 0;

        // التحقق من السعر
        public boolean validatePrice(double price) {
            if (price < 0) {
                System.out.println("The price can not be negative");
                return false;
            }
            return true;
        }

        // التحقق من الكمية
        public boolean validateQuantity(int quantity, int warehouseCapacity) {
            if (quantity < 0) {
                System.out.println("The quantity cannot be negative");
                return false;
            }
            if (quantity > warehouseCapacity) {
                System.out.println("The quantity exceeds the warehouse capacity");
                return false;
            }
            return true;
        }

        // التحقق من تاريخ التسليم
        public boolean validateDeliveryDate(LocalDate date) {
            if (date.isBefore(LocalDate.now())) {
                System.out.println("EThe delivery date cannot be in the past");
                return false;
            }
            return true;
        }

        // التحقق من تكلفة الشحنة
        public boolean validateShipmentCost(double cost) {
            if (cost < 0) {
                System.out.println("The cost of shipment can not be negative");
                return false;
            }
            if (currentExpenses + cost > budgetLimit) {
                System.out.println("The cost of the shipment exceeds the remaining budget");
                return false;
            }
            return true;
        }

        // إضافة مصروف
        public void addExpense(double amount) {
            currentExpenses += amount;
        }

        // إزالة مصروف
        public void removeExpense(double amount) {
            currentExpenses -= amount;
        }

        // تحديث الميزانية
        public void updateBudget(double newBudget) {
            this.budgetLimit = newBudget;
        }

        // الحصول على التقرير المالي
        public String getFinancialReport() {
            return String.format(
                    "التقرير المالي:\n- الميزانية: %.2f\n- المصروفات: %.2f\n- المتبقي: %.2f",
                    budgetLimit, currentExpenses, budgetLimit - currentExpenses
            );
        }

        public boolean validateOrderCost(double cost) {
            if (cost < 0) {
                System.out.println("The cost of the order can not be negative");
                return false;
            }

            if (currentExpenses + cost > budgetLimit) {
                System.out.println("The cost of ordering exceeds the remaining budget");
                return false;
            }

            return true;
        }











    }










