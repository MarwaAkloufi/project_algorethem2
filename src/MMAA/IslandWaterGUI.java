package MMAA;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;
import java.util.Random;
import  java.util.Queue;
public class IslandWaterGUI  extends JFrame{
        private int m = 5, n = 5;
        private int[] heightsArray = {1, 2, 2, 3, 5, 3, 2, 3, 4, 4, 2, 4, 5, 3, 1, 6, 7, 1, 4, 5, 5, 1, 1, 2, 4};
        private JLabel[][] gridLabels;
        private HashSet<Integer> rivers; // تخزن مؤشرات الخلايا التي تحتوي على تيارات
        private HashSet<Integer> deserts; // تخزن مؤشرات الخلايا الصحراوية
        private JPanel controlPanel; // لوحة التحكم بالميزات الإضافية

        public IslandWaterGUI() {
            setTitle("Island Rainwater Flow");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(800, 700);
            setLayout(new BorderLayout());

            // Initialize rivers and deserts
            rivers = new HashSet<>();
            deserts = new HashSet<>();

            // Create title label
            JLabel titleLabel = new JLabel("Rainwater flow island", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
            titleLabel.setOpaque(true);
            titleLabel.setBackground(new Color(70, 130, 180));
            titleLabel.setForeground(Color.WHITE);
            add(titleLabel, BorderLayout.NORTH);

            // Create main panel
            JPanel mainPanel = new JPanel(new BorderLayout());

            // Create grid panel
            JPanel gridPanel = new JPanel();
            gridPanel.setLayout(new GridLayout(m, n));
            gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            gridLabels = new JLabel[m][n];

            // Initialize grid cells
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int index = i * n + j;
                    JLabel label = new JLabel(String.valueOf(heightsArray[index]), SwingConstants.CENTER);
                    label.setOpaque(true);
                    label.setBackground(Color.WHITE);
                    label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    label.setFont(new Font("Arial", Font.BOLD, 18));
                    gridLabels[i][j] = label;
                    gridPanel.add(label);
                }
            }

            mainPanel.add(gridPanel, BorderLayout.CENTER);

            // Create control panel for additional features
            controlPanel = new JPanel();
            controlPanel.setLayout(new GridLayout(1, 3));
            controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Add River button
            JButton addRiverButton = new JButton("Add Random River");
            addRiverButton.setFont(new Font("Arial", Font.PLAIN, 14));
            addRiverButton.setBackground(new Color(100, 149, 237));
            addRiverButton.setForeground(Color.WHITE);
            addRiverButton.addActionListener(e -> addRandomRiver());

            // Add Desert button
            JButton addDesertButton = new JButton("Add Random Desert");
            addDesertButton.setFont(new Font("Arial", Font.PLAIN, 14));
            addDesertButton.setBackground(new Color(210, 180, 140));
            addDesertButton.setForeground(Color.WHITE);
            addDesertButton.addActionListener(e -> addRandomDesert());

            // Clear Features button
            JButton clearFeaturesButton = new JButton("Clear All Features");
            clearFeaturesButton.setFont(new Font("Arial", Font.PLAIN, 14));
            clearFeaturesButton.setBackground(new Color(220, 20, 60));
            clearFeaturesButton.setForeground(Color.WHITE);
            clearFeaturesButton.addActionListener(e -> clearAllFeatures());

            controlPanel.add(addRiverButton);
            controlPanel.add(addDesertButton);
            controlPanel.add(clearFeaturesButton);

            // Create button panel for main algorithm


            JPanel buttonPanel = new JPanel();
            JButton runButton = new JButton("Run Algorithm");
            runButton.setFont(new Font("Arial", Font.BOLD, 18));
            runButton.setBackground(new Color(34, 139, 34));
            runButton.setForeground(Color.WHITE);
            runButton.addActionListener(e -> runAlgorithm());
            runButton.setFocusPainted(false);
            buttonPanel.add(runButton);

            // Add components to frame
            add(mainPanel, BorderLayout.CENTER);
            add(controlPanel, BorderLayout.NORTH);
            add(buttonPanel, BorderLayout.SOUTH);

        }
    // Method to add a random river cell
    private void addRandomRiver() {
        Random rand = new Random();
        int index = rand.nextInt(m * n);

        // Make sure it's not already a river or desert
        while (rivers.contains(index)){
            index = rand.nextInt(m * n);
        }

        rivers.add(index);
        updateCellAppearance(index, Color.CYAN, "River");
    }

    // Method to add a random desert cell
    private void addRandomDesert() {
        Random rand = new Random();
        int index = rand.nextInt(m * n);

        // Make sure it's not already a desert or river
        while (deserts.contains(index)) {
            index = rand.nextInt(m * n);
        }

        deserts.add(index);
        updateCellAppearance(index, Color.ORANGE, "Desert");
    }

    // Method to clear all special features
    private void clearAllFeatures() {
        // Reset rivers
        for (int index : rivers) {
            updateCellAppearance(index, Color.WHITE, String.valueOf(heightsArray[index]));
        }
        rivers.clear();

        // Reset deserts
        for (int index : deserts) {
            updateCellAppearance(index, Color.WHITE, String.valueOf(heightsArray[index]));
        }
        deserts.clear();
    }

    // Helper method to update cell appearance
    private void updateCellAppearance(int index, Color color, String text) {
        int i = index / n;
        int j = index % n;
        gridLabels[i][j].setBackground(color);
        gridLabels[i][j].setText(text);
    }

    private void runAlgorithm() {
        List<int[]> result = pacificAtlantic(heightsArray, m, n);

        // Reset all cells to white (except rivers and deserts)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int index = i * n + j;
                if (!rivers.contains(index) && !deserts.contains(index)) {
                    gridLabels[i][j].setBackground(Color.WHITE);
                }
            }
        }

        // Color result cells yellow (if not river or desert)
        for (int[] cell : result) {
            int r = cell[0], c = cell[1];
            int index = r * n + c;
            if (!rivers.contains(index) && !deserts.contains(index)) {
                gridLabels[r][c].setBackground(Color.YELLOW);
            }
        }

        // Display result coordinates
        StringBuilder sb = new StringBuilder("Output: [");
        for (int i = 0; i < result.size(); i++) {
            int[] cell = result.get(i);
            sb.append(cell[0]).append(", ").append(cell[1]);
            if (i < result.size() - 1) sb.append("], [");
        }
        sb.append("]");
        JOptionPane.showMessageDialog(this, sb.toString(), "Result", JOptionPane.INFORMATION_MESSAGE);
    }

    private List<int[]> pacificAtlantic(int[] heights, int m, int n) {
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = heights[i * n + j];
            }
        }

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        Queue<int[]> pQueue = new LinkedList<>();
        Queue<int[]> aQueue = new LinkedList<>();

// Initialize Pacific Ocean access
        for (int j = 0; j < n; j++) {
            pacific[0][j] = true;
            pQueue.add(new int[]{0, j});
        }
        for (int i = 0; i < m; i++) {
            pacific[i][0] = true;
            pQueue.add(new int[]{i, 0});
        }

        // Initialize Atlantic Ocean access
        for (int j = 0; j < n; j++) {
            atlantic[m - 1][j] = true;
            aQueue.add(new int[]{m - 1, j});
        }
        for (int i = 0; i < m; i++) {
            atlantic[i][n - 1] = true;
            aQueue.add(new int[]{i, n - 1});
        }

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        // BFS for Pacific with additional features
        while (!pQueue.isEmpty()) {
            int[] cell = pQueue.poll();
            int i = cell[0], j = cell[1];
            for (int[] d : dirs) {
                int ni = i + d[0], nj = j + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && !pacific[ni][nj]) {
                    int currentIndex = i * n + j;
                    int neighborIndex = ni * n + nj;

                    // Check if current cell is a desert (no flow from deserts)
                    if (deserts.contains(currentIndex)) continue;

                    // Normal flow condition or river flow (can flow to same level)
                    if (grid[ni][nj] >= grid[i][j] ||
                            (rivers.contains(currentIndex) && grid[ni][nj] == grid[i][j])) {
                        pacific[ni][nj] = true;
                        pQueue.add(new int[]{ni, nj});
                    }
                }
            }
        }

        // BFS for Atlantic with additional features
        while (!aQueue.isEmpty()) {
            int[] cell = aQueue.poll();
            int i = cell[0], j = cell[1];
            for (int[] d : dirs) {
                int ni = i + d[0], nj = j + d[1];
                if (ni >= 0 && ni < m && nj >= 0 && nj < n && !atlantic[ni][nj]) {
                    int currentIndex = i * n + j;
                    int neighborIndex = ni * n + nj;

                    // Check if current cell is a desert (no flow from deserts)
                    if (deserts.contains(currentIndex)) continue;

                    // Normal flow condition or river flow (can flow to same level)
                    if (grid[ni][nj] >= grid[i][j] ||
                            (rivers.contains(currentIndex) && grid[ni][nj] == grid[i][j])) {
                        atlantic[ni][nj] = true;
                        aQueue.add(new int[]{ni, nj});
                    }
                }
            }
        }

        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(new int[]{i, j});
                }
            }
        }
        return result;


    }
}




