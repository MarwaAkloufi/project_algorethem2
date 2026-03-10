package MMAA;


import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.List;
    public class Main_GUI {

        private Tree regularSystem = new Tree();
        private BalancedProduct avlSystem = new BalancedProduct();
        private ShipmentManager shipmentManager = new ShipmentManager();
        private DeliveryPrioritySystem prioritySystem = new DeliveryPrioritySystem(100);
        private FinancialManager financialManager = new FinancialManager();
        private AnalyticsReporter analyticsReporter = new AnalyticsReporter();

        // ألوان التصميم
        private static final Color PRIMARY_COLOR = new Color(41, 128, 185);
        private static final Color SECONDARY_COLOR = new Color(52, 152, 219);
        private static final Color ACCENT_COLOR = new Color(231, 76, 60);
        private static final Color BACKGROUND_COLOR = new Color(245, 245, 245);
        private static final Color PANEL_COLOR = Color.WHITE;
        private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 24);
        private static final Font HEADING_FONT = new Font("Arial", Font.BOLD, 18);
        private static final Font NORMAL_FONT = new Font("Arial", Font.PLAIN, 14);

        private JFrame mainFrame;
        private JPanel mainPanel;
        private CardLayout cardLayout;

        // متغيرات لتخزين الحقول
        private JTextField shipmentIdField, destinationField, costField, dateField;
        private Object currentProductSystem; // لتخزين النظام الحالي (BST أو AVL)

        public void createAndShowGUI() {
            mainFrame = new JFrame("Warehouse management system");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(900, 650);
            mainFrame.setLocationRelativeTo(null);

            // إعداد نظام البطاقات
            cardLayout = new CardLayout();
            mainPanel = new JPanel(cardLayout);
            mainPanel.setBackground(BACKGROUND_COLOR);
            mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            // إنشاء البطاقات
            mainPanel.add(createMainMenuPanel(), "MainMenu");
            mainPanel.add(createProductsPanel(), "Products");
            mainPanel.add(createShipmentsPanel(), "Shipments");
            mainPanel.add(createDeliveryPrioritiesPanel(), "DeliveryPriorities");
            mainPanel.add(createAnalyticsPanel(), "Analytics");
            mainPanel.add(createFinancePanel(), "Finance");

            mainFrame.add(mainPanel);
            mainFrame.setVisible(true);
        }

        private JPanel createMainMenuPanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // العنوان
            JLabel titleLabel = new JLabel("Warehouse management system for products, shipments and delivery priorities");
            titleLabel.setFont(TITLE_FONT);
            titleLabel.setForeground(PRIMARY_COLOR);
            titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(titleLabel, BorderLayout.NORTH);

            // الأزرار
            JPanel buttonsPanel = new JPanel(new GridLayout(6, 1, 15, 15));
            buttonsPanel.setBackground(BACKGROUND_COLOR);
            buttonsPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

            String[] menuItems = {
                    "1. Product management (BST tree)",
                    "2.Product management (balanced tree AVL)",
                    "3. Shipment management",
                    "4. delivery priorities",
                    "5.Analytical reports ",
                    "6.Financial management"
            };

            for (String item : menuItems) {
                JButton button = createStyledButton(item);
                button.addActionListener(e -> {
                    int index = Arrays.asList(menuItems).indexOf(item) + 1;

                    switch (index) {


                        case 1:
                            currentProductSystem = regularSystem;
                            cardLayout.show(mainPanel, "Products");
                            break;
                        case 2:
                            currentProductSystem = avlSystem;
                            cardLayout.show(mainPanel, "Products");
                            break;
                        case 3:
                            cardLayout.show(mainPanel, "Shipments");
                            break;
                        case 4:
                            cardLayout.show(mainPanel, "DeliveryPriorities");
                            break;
                        case 5:
                            cardLayout.show(mainPanel, "Analytics");
                            break;
                        case 6:
                            cardLayout.show(mainPanel, "Finance");
                            break;
                    }
                });
                buttonsPanel.add(button);
            }

            panel.add(buttonsPanel, BorderLayout.CENTER);

            return panel;
        }

        private JPanel createProductsPanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // شريط العنوان
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel title = new JLabel("Product management");
            title.setForeground(Color.WHITE);
            title.setFont(HEADING_FONT);
            headerPanel.add(title, BorderLayout.WEST);

            JButton backButton = createStyledButton("Back to the previous list");
            backButton.setBackground(ACCENT_COLOR);
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
            headerPanel.add(backButton, BorderLayout.EAST);

            panel.add(headerPanel, BorderLayout.NORTH);

            // محتوى اللوحة
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(BACKGROUND_COLOR);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // اختيار نظام الشجرة
            JPanel treeSelectionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
            treeSelectionPanel.setBackground(BACKGROUND_COLOR);

            JButton bstButton = createStyledButton(" The regular tree (BST)");
            JButton avlButton = createStyledButton("The balanced tree (AVL)");

            bstButton.addActionListener(e -> currentProductSystem = regularSystem);
            avlButton.addActionListener(e -> currentProductSystem = avlSystem);

            treeSelectionPanel.add(bstButton);
            treeSelectionPanel.add(avlButton);

            contentPanel.add(treeSelectionPanel, BorderLayout.NORTH);

            // لوحة العمليات
            JPanel operationsPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            operationsPanel.setBackground(BACKGROUND_COLOR);
            operationsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

            String[] operations = {
                    "Add a product",
                    " Product search",
                    "Product update",
                    "Delete a product",
                    "View all products"
            };

            // منطقة الإخراج - خاصة بهذه اللوحة
            JTextArea productsOutputArea = new JTextArea();
            productsOutputArea.setEditable(false);
            productsOutputArea.setFont(NORMAL_FONT);
            productsOutputArea.setLineWrap(true);
            productsOutputArea.setWrapStyleWord(true);
            productsOutputArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ) );

            for (String op : operations) {
                JButton button = createStyledButton(op);
                button.addActionListener(e -> handleProductOperation(op, productsOutputArea));
                operationsPanel.add(button);
            }

            contentPanel.add(operationsPanel, BorderLayout.CENTER);



            // منطقة الإخراج
            JScrollPane scrollPane = new JScrollPane(productsOutputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Results"));
            contentPanel.add(scrollPane, BorderLayout.SOUTH);

            panel.add(contentPanel, BorderLayout.CENTER);

            return panel;
        }

        private void handleProductOperation(String operation, JTextArea outputArea) {
            if (currentProductSystem == null) {
                outputArea.setText("ًPlease select the system first (BST أو AVL)");
                return;
            }

            switch (operation) {
                case "Add a product":
                    addProduct(outputArea);
                    break;
                case " Product search":
                    searchProduct(outputArea);
                    break;
                case "Product update":
                    updateProduct(outputArea);
                    break;
                case "Delete a product":
                    deleteProduct(outputArea);
                    break;
                case  "View all products":
                    displayProducts(outputArea);
                    break;
            }
        }

        private void addProduct(JTextArea outputArea) {
            JPanel panel = new JPanel(new GridLayout(4, 2));
            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField priceField = new JTextField();
            JTextField quantityField = new JTextField();

            panel.add(new JLabel("Id"));
            panel.add(idField);
            panel.add(new JLabel("name"));
            panel.add(nameField);
            panel.add(new JLabel("price"));
            panel.add(priceField);
            panel.add(new JLabel("quantity"));
            panel.add(quantityField);

            int result = JOptionPane.showConfirmDialog(mainFrame, panel, "Add a product",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    double price = Double.parseDouble(priceField.getText());
                    int quantity = Integer.parseInt(quantityField.getText());

                    if (currentProductSystem instanceof Tree) {
                        ((Tree) currentProductSystem).add_Product(id, name, price, quantity);
                        outputArea.setText(" The product has been successfully added!");
                    } else if (currentProductSystem instanceof BalancedProduct) {
                        ((BalancedProduct) currentProductSystem).addProduct(id, name, price, quantity);
                        outputArea.setText(" The product has been successfully added!");
                    }
                } catch (NumberFormatException e) {
                    outputArea.setText("Input error!Please enter correct numeric values");
                }
            }
        }

        private void searchProduct(JTextArea outputArea) {
            String idStr = JOptionPane.showInputDialog(mainFrame, "Enter the product ID:");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    Product product = null;

                    if (currentProductSystem instanceof Tree) {
                        product = ((Tree) currentProductSystem).search_Product(id);
                    } else if (currentProductSystem instanceof BalancedProduct) {
                        product = ((BalancedProduct) currentProductSystem).searchProduct(id);
                    }

                    if (product != null) {
                        outputArea.setText("The product exist:\n" + product);
                    } else {
                        outputArea.setText("The product does not exist!");
                    }
                } catch (NumberFormatException e) {
                    outputArea.setText("Wrong!The identifier must be an integer.");
                }
            }
        }

        private void updateProduct(JTextArea outputArea) {
            JPanel panel = new JPanel(new GridLayout(3, 2));
            JTextField idField = new JTextField();
            JTextField priceField = new JTextField();
            JTextField quantityField = new JTextField();


            panel.add(new JLabel("product ID:"));
            panel.add(idField);
            panel.add(new JLabel("The new price"));
            panel.add(priceField);
            panel.add(new JLabel("The new quantity:"));
            panel.add(quantityField);

            int result = JOptionPane.showConfirmDialog(mainFrame, panel, "Product update",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    Double newPrice = null;
                    Integer newQuantity = null;

                    if (!priceField.getText().isEmpty()) {
                        newPrice = Double.parseDouble(priceField.getText());
                    }

                    if (!quantityField.getText().isEmpty()) {
                        newQuantity = Integer.parseInt(quantityField.getText());
                    }

                    if (currentProductSystem instanceof Tree) {
                        ((Tree) currentProductSystem).update_Product(id, newPrice, newQuantity);
                        outputArea.setText("The product has been successfully updated!!");
                    } else if (currentProductSystem instanceof BalancedProduct) {
                        ((BalancedProduct) currentProductSystem).updateProduct(id, newPrice, newQuantity);
                        outputArea.setText("The product has been successfully updated!!");
                    }
                } catch (NumberFormatException e) {
                    outputArea.setText(" Error in the input must be correct numeric values.");
                }
            }
        }

        private void deleteProduct(JTextArea outputArea) {
            String idStr = JOptionPane.showInputDialog(mainFrame, "Enter the product ID to delete:");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);

                    if (currentProductSystem instanceof Tree) {
                        ((Tree) currentProductSystem).delete_Product(id);
                        outputArea.setText("The product was successfully deleted!");
                    } else if (currentProductSystem instanceof BalancedProduct) {
                        outputArea.setText("The product was successfully deleted!");
                    }
                } catch (NumberFormatException e) {
                    outputArea.setText("Wrong!The identifier must be an integer");
                }
            }
        }

        private void displayProducts(JTextArea outputArea) {
            if (currentProductSystem instanceof Tree) {
                outputArea.setText(((Tree) currentProductSystem).printProducts());
            } else if (currentProductSystem instanceof BalancedProduct) {
                outputArea.setText(((BalancedProduct) currentProductSystem).printProducts());
            }
        }

        private JPanel createShipmentsPanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // شريط العنوان
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel title = new JLabel("Shipment management");
            title.setForeground(Color.WHITE);
            title.setFont(HEADING_FONT);
            headerPanel.add(title, BorderLayout.WEST);

            JButton backButton = createStyledButton("Back to the previous list");
            backButton.setBackground(ACCENT_COLOR);
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
            headerPanel.add(backButton, BorderLayout.EAST);

            panel.add(headerPanel, BorderLayout.NORTH);

            // محتوى اللوحة
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(BACKGROUND_COLOR);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


            // لوحة العمليات
            JPanel operationsPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            operationsPanel.setBackground(BACKGROUND_COLOR);
            operationsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

            String[] operations = {
                    "Add a shipment",
                    "Find the shipment",
                    "Update the delivery date",
                    "View all shipments",
                    "Delete a shipment"
            };

            // منطقة الإدخال
            JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
            inputPanel.setBackground(BACKGROUND_COLOR);
            inputPanel.setBorder(BorderFactory.createTitledBorder("The data shipment"));

            inputPanel.add(new JLabel("ID shipment:"));
            shipmentIdField = new JTextField();
            inputPanel.add(shipmentIdField);

            inputPanel.add(new JLabel("destination:"));
            destinationField = new JTextField();
            inputPanel.add(destinationField);

            inputPanel.add(new JLabel("The cost:"));
            costField = new JTextField();
            inputPanel.add(costField);

            inputPanel.add(new JLabel("(yyyy-MM-dd):Delivery data"));
            dateField = new JTextField();
            inputPanel.add(dateField);

            contentPanel.add(inputPanel, BorderLayout.NORTH);

            // منطقة الإخراج - خاصة بهذه اللوحة
            JTextArea shipmentsOutputArea = new JTextArea();
            shipmentsOutputArea.setEditable(false);
            shipmentsOutputArea.setFont(NORMAL_FONT);
            shipmentsOutputArea.setLineWrap(true);
            shipmentsOutputArea.setWrapStyleWord(true);
            shipmentsOutputArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            for (String op : operations) {
                JButton button = createStyledButton(op);
                button.addActionListener(e -> handleShipmentOperation(op, shipmentsOutputArea));
                operationsPanel.add(button);
            }

            contentPanel.add(operationsPanel, BorderLayout.CENTER);

            // منطقة الإخراج
            JScrollPane scrollPane = new JScrollPane(shipmentsOutputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Results"));
            contentPanel.add(scrollPane, BorderLayout.SOUTH);

            panel.add(contentPanel, BorderLayout.CENTER);

            return panel;
        }

        private void handleShipmentOperation(String operation, JTextArea outputArea) {
            switch (operation) {
                case "Add a shipment":
                    addShipment(outputArea);
                    break;
                case "Find the shipment":
                    searchShipment(outputArea);
                    break;
                case "Update the delivery date":
                    updateDeliveryDate(outputArea);
                    break;
                case "View all shipments":
                    displayAllShipments(outputArea);
                    break;
                case "Delete a shipment":
                    deleteShipment(outputArea);
                    break;
            }
        }

        private void addShipment(JTextArea outputArea) {
            try {
                int id = Integer.parseInt(shipmentIdField.getText());
                String destination = destinationField.getText();
                double cost = Double.parseDouble(costField.getText());
                LocalDate date = LocalDate.parse(dateField.getText());

                shipmentManager.addShipment(id, destination, cost, date);
                outputArea.setText("The shipment has been successfully added!");
            } catch (NumberFormatException e) {
                outputArea.setText("Wrong formatting of numbers!Make sure the data is correct..");
            } catch (DateTimeParseException e) {
                outputArea.setText("Date formatting error !Use the yyyy-MM-dd.");
            }
        }

        private void searchShipment(JTextArea outputArea) {
            try {

                int id = Integer.parseInt(shipmentIdField.getText());
                Shipment shipment = shipmentManager.findShipment(id);
                if (shipment != null) {
                    outputArea.setText("The shipment is there:\n" + shipment);
                } else {
                    outputArea.setText("The shipment does not exist!");
                }
            } catch (NumberFormatException e) {
                outputArea.setText(" Wrong!The identifier must be an integer.");
            }
        }

        private void updateDeliveryDate(JTextArea outputArea) {
            try {
                int id = Integer.parseInt(shipmentIdField.getText());
                LocalDate newDate = LocalDate.parse(dateField.getText());

                shipmentManager.updateDeliveryDate(id, newDate);
                outputArea.setText("The delivery date has been successfully updated!");
            } catch (NumberFormatException e) {
                outputArea.setText(" Wrong!The identifier must be an integer");
            } catch (DateTimeParseException e) {
                outputArea.setText("Date formatting error !Use the yyyy-MM-dd.");
            }
        }

        private void displayAllShipments(JTextArea outputArea) {
            List<Shipment> shipments = shipmentManager.getAllShipments();
            if (shipments.isEmpty()) {
                outputArea.setText("There are no shipments available");
            } else {
                StringBuilder sb = new StringBuilder("List of shipments:\n");
                for (Shipment shipment : shipments) {
                    sb.append(shipment).append("\n");
                }
                outputArea.setText(sb.toString());
            }
        }

        private void deleteShipment(JTextArea outputArea) {
            try {
                int id = Integer.parseInt(shipmentIdField.getText());
                shipmentManager.deleteShipment(id);
                outputArea.setText("The shipment was successfully deleted!");
            } catch (NumberFormatException e) {
                outputArea.setText(" Wrong!The identifier must be an integer");
            }
        }

        private JPanel createDeliveryPrioritiesPanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // شريط العنوان
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel title = new JLabel("Managing delivery priorities");
            title.setForeground(Color.WHITE);
            title.setFont(HEADING_FONT);
            headerPanel.add(title, BorderLayout.WEST);

            JButton backButton = createStyledButton("Back to the previous list");
            backButton.setBackground(ACCENT_COLOR);
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
            headerPanel.add(backButton, BorderLayout.EAST);

            panel.add(headerPanel, BorderLayout.NORTH);

            // محتوى اللوحة
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(BACKGROUND_COLOR);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // لوحة العمليات
            JPanel operationsPanel = new JPanel(new GridLayout(6, 1, 10, 10));
            operationsPanel.setBackground(BACKGROUND_COLOR);
            operationsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

            String[] operations = {
                    "Adding a new request",
                    "High priority order retrieval",
                    "Removing a high priority request",
                    "Update request priority",
                    "Update request cost",
                    "View all orders"
            };

            // منطقة الإخراج - خاصة بهذه اللوحة
            JTextArea prioritiesOutputArea = new JTextArea();
            prioritiesOutputArea.setEditable(false);
            prioritiesOutputArea.setFont(NORMAL_FONT);



            prioritiesOutputArea.setLineWrap(true);
            prioritiesOutputArea.setWrapStyleWord(true);
            prioritiesOutputArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            for (String op : operations) {
                JButton button = createStyledButton(op);
                button.addActionListener(e -> handleDeliveryOperation(op, prioritiesOutputArea));
                operationsPanel.add(button);
            }

            contentPanel.add(operationsPanel, BorderLayout.CENTER);

            // منطقة الإخراج
            JScrollPane scrollPane = new JScrollPane(prioritiesOutputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Result"));
            contentPanel.add(scrollPane, BorderLayout.SOUTH);

            panel.add(contentPanel, BorderLayout.CENTER);

            return panel;
        }

        private void handleDeliveryOperation(String operation, JTextArea outputArea) {
            switch (operation) {
                case "Adding a new request":
                    addDeliveryOrder(outputArea);
                    break;
                case "High priority order retrieval":
                    getHighestPriorityOrder(outputArea);
                    break;
                case "Removing a high priority request":
                    removeHighestPriorityOrder(outputArea);
                    break;
                case "Update request priority":
                    updateOrderPriority(outputArea);
                    break;
                case "Update request cost":
                    updateOrderCost(outputArea);
                    break;
                case "View all orders":
                    displayAllOrders(outputArea);
                    break;
            }
        }

        private void addDeliveryOrder(JTextArea outputArea) {
            JPanel panel = new JPanel(new GridLayout(5, 2));
            JTextField idField = new JTextField();
            JTextField priorityField = new JTextField();
            JTextField typeField = new JTextField();
            JTextField detailsField = new JTextField();
            JTextField costField = new JTextField();

            panel.add(new JLabel("Order ID:"));
            panel.add(idField);
            panel.add(new JLabel("Priority:"));
            panel.add(priorityField);
            panel.add(new JLabel("Type of customer:"));
            panel.add(typeField);
            panel.add(new JLabel("Details:"));
            panel.add(detailsField);
            panel.add(new JLabel("The cost:"));
            panel.add(costField);

            int result = JOptionPane.showConfirmDialog(mainFrame, panel, "Adding a new request",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    int priority = Integer.parseInt(priorityField.getText());
                    String type = typeField.getText();
                    String details = detailsField.getText();
                    double cost = Double.parseDouble(costField.getText());

                    DeliveryOrder order = new DeliveryOrder(id, priority, type, details, cost);
                    prioritySystem.addOrder(order);
                    outputArea.setText("The request has been successfully added");
                } catch (NumberFormatException e) {
                    outputArea.setText(" Input error !Please enter correct numeric values.");
                }
            }
        }

        private void getHighestPriorityOrder(JTextArea outputArea) {
            DeliveryOrder order = prioritySystem.getHighestPriority();
            if (order != null) {
                outputArea.setText("High priority demand:\n" + order);
            } else {
                outputArea.setText("There are no requests in the system");
            }
        }

        private void removeHighestPriorityOrder(JTextArea outputArea) {
            DeliveryOrder order = prioritySystem.removeHighestPriority();
            if (order != null) {
                outputArea.setText("The high priority request has been removed:\n" + order);
            } else {
                outputArea.setText("There are no requests in the system.");
            }
        }


        private void updateOrderPriority(JTextArea outputArea) {
            JPanel panel = new JPanel(new GridLayout(2, 2));
            JTextField idField = new JTextField();
            JTextField priorityField = new JTextField();

            panel.add(new JLabel("Order ID:"));
            panel.add(idField);
            panel.add(new JLabel("The new priority:"));
            panel.add(priorityField);

            int result = JOptionPane.showConfirmDialog(mainFrame, panel, "Update order priority",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    int newPriority = Integer.parseInt(priorityField.getText());

                    prioritySystem.updateOrderPriority(id, newPriority);
                    outputArea.setText(" Request priority has been successfully updated");
                } catch (NumberFormatException e) {
                    outputArea.setText(" Input error !Please enter correct numeric values.");
                }
            }
        }

        private void updateOrderCost(JTextArea outputArea) {
            JPanel panel = new JPanel(new GridLayout(2, 2));
            JTextField idField = new JTextField();
            JTextField costField = new JTextField();

            panel.add(new JLabel("Order ID"));
            panel.add(idField);
            panel.add(new JLabel("The new cost:"));
            panel.add(costField);

            int result = JOptionPane.showConfirmDialog(mainFrame, panel, "Update order cost",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    double newCost = Double.parseDouble(costField.getText());

                    prioritySystem.updateOrderCost(id, newCost);
                    outputArea.setText(" The cost of the order has been successfully updated!");
                } catch (NumberFormatException e) {
                    outputArea.setText("Input error !Please enter correct numeric values");
                }
            }
        }

        private void displayAllOrders(JTextArea outputArea) {
            DeliveryOrder[] orders = prioritySystem.getHeapArray();
            if (orders == null || orders.length == 0) {
                outputArea.setText(" There are no requests in the system.");
            } else {
                StringBuilder sb = new StringBuilder(" List of applications:\n");
                for (DeliveryOrder order : orders) {
                    if (order != null) {
                        sb.append(order).append("\n");
                    }
                }
                outputArea.setText(sb.toString());
            }
        }

        private JPanel createAnalyticsPanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // شريط العنوان
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel title = new JLabel("Analytical reports");
            title.setForeground(Color.WHITE);
            title.setFont(HEADING_FONT);
            headerPanel.add(title, BorderLayout.WEST);

            JButton backButton = createStyledButton("Back to the previous list");
            backButton.setBackground(ACCENT_COLOR);
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
            headerPanel.add(backButton, BorderLayout.EAST);

            panel.add(headerPanel, BorderLayout.NORTH);

            // محتوى اللوحة
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(BACKGROUND_COLOR);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // لوحة التقارير
            JPanel reportsPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            reportsPanel.setBackground(BACKGROUND_COLOR);
            reportsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));



            String[] reports = {
                    "Inventory value report",
                    "High cost shipments report",
                    "Delayed shipments report",
                    " Report the total cost of orders",
                    "Report high priority requests"
            };

            // منطقة الإخراج - خاصة بهذه اللوحة
            JTextArea analyticsOutputArea = new JTextArea();
            analyticsOutputArea.setEditable(false);
            analyticsOutputArea.setFont(NORMAL_FONT);
            analyticsOutputArea.setLineWrap(true);
            analyticsOutputArea.setWrapStyleWord(true);
            analyticsOutputArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            for (String report : reports) {
                JButton button = createStyledButton(report);
                button.addActionListener(e -> handleAnalyticsReport(report, analyticsOutputArea));
                reportsPanel.add(button);
            }

            contentPanel.add(reportsPanel, BorderLayout.CENTER);

            // منطقة الإخراج
            JScrollPane scrollPane = new JScrollPane(analyticsOutputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Result"));
            contentPanel.add(scrollPane, BorderLayout.SOUTH);

            panel.add(contentPanel, BorderLayout.CENTER);

            return panel;
        }

        private void handleAnalyticsReport(String report, JTextArea outputArea) {
            switch (report) {
                case "Inventory value report":
                    outputArea.setText(analyticsReporter.getInventoryValueReport(regularSystem, avlSystem));
                    break;
                case "High cost shipments report":
                    String thresholdStr = JOptionPane.showInputDialog(mainFrame, "Enter the cost threshold:");
                    if (thresholdStr != null && !thresholdStr.isEmpty()) {
                        try {
                            double threshold = Double.parseDouble(thresholdStr);
                            outputArea.setText(analyticsReporter.getHighCostShipmentsReport(shipmentManager, threshold));
                        } catch (NumberFormatException e) {
                            outputArea.setText("Input error !Please enter correct numeric values.");
                        }
                    }
                    break;
                case "Delayed shipments report":
                    outputArea.setText(analyticsReporter.getDelayedShipmentsReport(shipmentManager));
                    break;
                case " Report the total cost of orders":
                    outputArea.setText(analyticsReporter.getTotalOrdersCostReport(prioritySystem));
                    break;
                case "Report high priority requests":
                    String priorityStr = JOptionPane.showInputDialog(mainFrame, "Enter the priority threshold:");
                    if (priorityStr != null && !priorityStr.isEmpty()) {
                        try {
                            int priority = Integer.parseInt(priorityStr);
                            outputArea.setText(analyticsReporter.getHighPriorityOrdersReport(prioritySystem, priority));
                        } catch (NumberFormatException e) {
                            outputArea.setText("Input error !Please enter correct numeric values");
                        }
                    }
                    break;
            }
        }

        private JPanel createFinancePanel() {
            JPanel panel = new JPanel(new BorderLayout());
            panel.setBackground(BACKGROUND_COLOR);
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // شريط العنوان
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(PRIMARY_COLOR);
            headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

            JLabel title = new JLabel("Financial management");
            title.setForeground(Color.WHITE);
            title.setFont(HEADING_FONT);
            headerPanel.add(title, BorderLayout.WEST);



            JButton backButton = createStyledButton("Back to the previous list");
            backButton.setBackground(ACCENT_COLOR);
            backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));
            headerPanel.add(backButton, BorderLayout.EAST);

            panel.add(headerPanel, BorderLayout.NORTH);

            // محتوى اللوحة
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(BACKGROUND_COLOR);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // لوحة العمليات
            JPanel operationsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
            operationsPanel.setBackground(BACKGROUND_COLOR);
            operationsPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

            String[] operations = {
                    " Presentation of the financial report",
                    "Budget update",
                        "Add an expense" ,
                         "Removing an expense"
            };

            // لوحة الإدخال
            JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
            inputPanel.setBackground(BACKGROUND_COLOR);
            inputPanel.setBorder(BorderFactory.createTitledBorder("Financial statements"));

            JTextField amountField = new JTextField();
            JTextField descriptionField = new JTextField();

            inputPanel.add(new JLabel("The amount :"));
            inputPanel.add(amountField);
            inputPanel.add(new JLabel("Description"));
            inputPanel.add(descriptionField);

            contentPanel.add(inputPanel, BorderLayout.NORTH);

            // منطقة الإخراج - خاصة بهذه اللوحة
            JTextArea financeOutputArea = new JTextArea();
            financeOutputArea.setEditable(false);
            financeOutputArea.setFont(NORMAL_FONT);
            financeOutputArea.setLineWrap(true);
            financeOutputArea.setWrapStyleWord(true);
            financeOutputArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            for (String op : operations) {
                JButton button = createStyledButton(op);
                operationsPanel.add(button);
            }

            contentPanel.add(operationsPanel, BorderLayout.CENTER);

            // منطقة الإخراج
            JScrollPane scrollPane = new JScrollPane(financeOutputArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Result"));
            contentPanel.add(scrollPane, BorderLayout.SOUTH);

            panel.add(contentPanel, BorderLayout.CENTER);

            // إضافة مستمعات الأحداث
            Component[] components = operationsPanel.getComponents();
            JButton reportButton = (JButton) components[0];
            JButton updateBudgetButton = (JButton) components[1];
            JButton addExpenseButton = (JButton) components[2];
            JButton removeExpenseButton = (JButton) components[3];

            reportButton.addActionListener(e ->
                    financeOutputArea.setText(financialManager.getFinancialReport()));

            updateBudgetButton.addActionListener(e -> {
                String budgetStr = JOptionPane.showInputDialog(mainFrame, "Enter the new budget:");
                if (budgetStr != null && !budgetStr.isEmpty()) {
                    try {
                        double newBudget = Double.parseDouble(budgetStr);
                        financialManager.updateBudget(newBudget);
                        financeOutputArea.setText("The budget has been successfully updated!\n" + financialManager.getFinancialReport());
                    } catch (NumberFormatException ex) {
                        financeOutputArea.setText(" Wrong !Please enter correct numeric values.");
                    }
                }
            });

            addExpenseButton.addActionListener(e -> {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    financialManager.addExpense(amount);


                    financeOutputArea.setText("The expense has been successfully added!\n" + financialManager.getFinancialReport());
                } catch (NumberFormatException ex) {
                    financeOutputArea.setText("Wrong!Please enter correct numeric values.");
                }
            });

            removeExpenseButton.addActionListener(e -> {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    financialManager.removeExpense(amount);
                    financeOutputArea.setText(" The expense was successfully removed!\n" + financialManager.getFinancialReport());
                } catch (NumberFormatException ex) {
                    financeOutputArea.setText(" Wrong!Please enter correct numeric values");
                }
            });

            return panel;
        }

        private JButton createStyledButton(String text) {
            JButton button = new JButton(text);
            button.setFont(NORMAL_FONT);
            button.setBackground(SECONDARY_COLOR);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_COLOR.darker(), 1),
                    BorderFactory.createEmptyBorder(8, 15, 8, 15)
            ));
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setBackground(PRIMARY_COLOR);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    button.setBackground(SECONDARY_COLOR);
                }
            });

            return button;
        }
    }



