package MMAA;

public class DeliveryOrder {
        private int orderId;
        private int priority; // الأولوية (كلما زاد الرقم زادت الأولوية)
        private String customerType; // نوع العميل (عادي، مميز، عاجل)
        private String details; // تفاصيل إضافية
        private double cost;
        public DeliveryOrder(int orderId, int priority, String customerType, String details,double cost) {
            this.orderId = orderId;
            this.priority = priority;
            this.customerType = customerType;
            this.details = details;
            this.cost=cost;
        }

        public int getOrderId() {
            return orderId;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public String getCustomerType() {
            return customerType;
        }

        public String getDetails() {
            return details;
        }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
        public String toString() {
            return String.format(
                    " [ID: %d | priority: %d | type: %s | details: %s]",
                    orderId, priority, customerType, details,cost
            );
        }
    }


















