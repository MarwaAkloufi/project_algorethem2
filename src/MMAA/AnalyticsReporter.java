package MMAA;
import java.util.stream.Collectors;
import java.util.*;
import  java.time.LocalDate;
public class AnalyticsReporter {

        // تقرير قيمة المخزون
        public String getInventoryValueReport(Tree bstSystem, BalancedProduct avlSystem) {
            double bstValue = bstSystem.getInventoryValue();
            double avlValue = avlSystem.getInventoryValue();

            return String.format(
                    "تقرير قيمة المخزون:\n- الشجرة العادية: %.2f\n- شجرة AVL: %.2f\n- القيمة الإجمالية: %.2f",
                    bstValue, avlValue, bstValue + avlValue
            );
        }

        // تقرير الشحنات عالية التكلفة
        public String getHighCostShipmentsReport(ShipmentManager shipmentManager, double threshold) {
            List<Shipment> highCostShipments = shipmentManager.getAllShipments().stream().filter(s -> s.getCost() > threshold)
                    .collect(Collectors.toList());

            StringBuilder report = new StringBuilder();
            report.append("High cost shipment report ").append(threshold).append("):\n");

            if (highCostShipments.isEmpty()) {
                report.append("There are not high-cost shipment");
            } else {
                highCostShipments.forEach(s ->
                        report.append(String.format(
                                "- ID: %d | التكلفة: %.2f | الوجهة: %s\n",
                                s.getId(), s.getCost(), s.getDestination()
                        ))
                );
            }

            return report.toString();
        }

        // تقرير إجمالي تكلفة الطلبات
        public String getTotalOrdersCostReport(DeliveryPrioritySystem prioritySystem) {
            return String.format(
                    "Report the total cost of orders %.2f",
                    prioritySystem.getTotalCost()
            );
        }

        // تقرير الشحنات المتأخرة
        public String getDelayedShipmentsReport(ShipmentManager shipmentManager) {
            List<Shipment> delayed = shipmentManager.getAllShipments().stream().filter(s -> s.getDeliveryDate().isBefore(LocalDate.now()))
                    .collect(Collectors.toList());

            StringBuilder report = new StringBuilder();
            report.append("Delayed shipments report:\n");

            if (delayed.isEmpty()) {
                report.append("There are not late shipments");
            } else {
                delayed.forEach(s ->
                        report.append(String.format(
                                "- ID: %d | الوجهة: %s | تاريخ التسليم: %s | التأخير: %d يوم\n",
                                s.getId(), s.getDestination(), s.getDeliveryDate(),
                                LocalDate.now().until(s.getDeliveryDate()).getDays()
                        ))
                );
            }

            return report.toString();
        }

        // تقرير الطلبات عالية الأولوية
        public String getHighPriorityOrdersReport(DeliveryPrioritySystem prioritySystem, int threshold) {
            StringBuilder report = new StringBuilder();
            report.append("Report high priority requests ").append(threshold).append("):\n");

            for (int i = 0; i < prioritySystem.getSize(); i++) {
                DeliveryOrder order = prioritySystem.getHeap()[i];
                if (order.getPriority() > threshold) {
                    report.append(String.format(
                            "- ID: %d | الأولوية: %d | التكلفة: %.2f | النوع: %s\n",
                            order.getOrderId(), order.getPriority(), order.getCost(), order.getCustomerType()
                    ));
                }
            }

            if (report.toString().equals(" Report high priority requests" + threshold + "):\n")) {
                report.append("There are no high priority requests");
            }

            return report.toString();
        }
    }

















