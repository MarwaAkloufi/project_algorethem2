package MMAA;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
    public class MainMenuGUI {

        public void createAndShowGUI() {
            JFrame frame = new JFrame( "Algorithms Project 2");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLayout(new GridLayout(3, 1, 10, 10)); // 3 صفوف، عمود واحد


            JLabel titleLabel = new JLabel("Algorithms Project 2", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

            JButton problem1Button = new JButton("The first issue");
            JButton problem2Button = new JButton("The second issue");


            problem1Button.addActionListener(e -> {
                frame.dispose(); // إغلاق القائمة الرئيسية
                SwingUtilities.invokeLater(() -> {
                    new Main_GUI().createAndShowGUI(); // افتح واجهة المسألة الأولى
                });
            });

            problem2Button.addActionListener(e -> {
                frame.dispose(); // إغلاق القائمة الرئيسية
                SwingUtilities.invokeLater(() -> {
                    IslandWaterGUI gui = new IslandWaterGUI(); // افتح واجهة المسألة الثانية
                    gui.setLocationRelativeTo(null);
                    gui.setVisible(true);
                });
            });

            // إضافة المكونات للإطار
            frame.add(titleLabel);
            frame.add(problem1Button);
            frame.add(problem2Button);

            // تنسيق الإطار
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
    }