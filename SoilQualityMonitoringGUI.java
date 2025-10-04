import javax.swing.*;
import java.awt.*;
import java.sql.*;

// Login Page for the Soil Quality Monitoring System
class LoginPage extends JFrame {

    public LoginPage() {
        setTitle("Soil Quality Monitoring System");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());

        // Title label at the top
        JLabel titleLabel = new JLabel("Soil Quality Monitoring System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 10, 20, 10));
        add(titleLabel, BorderLayout.CENTER);

        // Continue button to go to main GUI
        JButton continueButton = new JButton("Continue");
        continueButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        continueButton.setBackground(new Color(34, 139, 34)); // Green button
        continueButton.setForeground(Color.WHITE);
        continueButton.setFocusPainted(false);
        continueButton.setPreferredSize(new Dimension(150, 40));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(continueButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Action to open the main GUI and close login page
        continueButton.addActionListener(e -> {
            new SoilQualityMonitoringGUI().setVisible(true);
            dispose();
        });
    }
}

// Main GUI for soil data input and analysis
public class SoilQualityMonitoringGUI extends JFrame {

    // Database connection credentials
    private static final String URL = "jdbc:mysql://localhost:3306/soil_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Groot@12";

    // Input fields
    private JTextField idField, pHField, moistureField, nitrogenField, phosphorusField, potassiumField;
    private JTextArea resultArea;

    // Buttons
    private JButton analyzeButton, clearButton, viewButton, deleteButton;
    private JButton displayButton, updateButton, deleteRecordButton, recommendButton;

    public SoilQualityMonitoringGUI() {
        setTitle("Soil Quality Monitoring Tool");
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        Color backgroundColor = new Color(245, 245, 245); // Light background
        Color textColor = Color.BLACK;
        Color buttonColor = new Color(34, 139, 34); // Green buttons
        Color buttonTextColor = Color.WHITE;

        getContentPane().setBackground(backgroundColor);

        // Panel for input fields
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(textColor), "Enter Soil Data"));
        inputPanel.setBackground(backgroundColor);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);

        // Create input labels and text fields
        inputPanel.add(createLabel("Record ID (for update/delete/display):", labelFont, textColor));
        idField = createTextField(textColor, Color.WHITE);
        inputPanel.add(idField);

        inputPanel.add(createLabel("Soil pH:", labelFont, textColor));
        pHField = createTextField(textColor, Color.WHITE);
        inputPanel.add(pHField);

        inputPanel.add(createLabel("Moisture (%):", labelFont, textColor));
        moistureField = createTextField(textColor, Color.WHITE);
        inputPanel.add(moistureField);

        inputPanel.add(createLabel("Nitrogen (mg/kg):", labelFont, textColor));
        nitrogenField = createTextField(textColor, Color.WHITE);
        inputPanel.add(nitrogenField);

        inputPanel.add(createLabel("Phosphorus (mg/kg):", labelFont, textColor));
        phosphorusField = createTextField(textColor, Color.WHITE);
        inputPanel.add(phosphorusField);

        inputPanel.add(createLabel("Potassium (mg/kg):", labelFont, textColor));
        potassiumField = createTextField(textColor, Color.WHITE);
        inputPanel.add(potassiumField);

        add(inputPanel, BorderLayout.NORTH);

        // Panel for buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttonPanel.setBackground(backgroundColor);

        // Initialize all buttons
        analyzeButton = createButton("Analyze", buttonColor, buttonTextColor);
        clearButton = createButton("Clear Fields", buttonColor, buttonTextColor);
        viewButton = createButton("View Database", buttonColor, buttonTextColor);
        deleteButton = createButton("Delete All Data", buttonColor, buttonTextColor);
        displayButton = createButton("Display Record", buttonColor, buttonTextColor);
        updateButton = createButton("Update Record", buttonColor, buttonTextColor);
        deleteRecordButton = createButton("Delete Record", buttonColor, buttonTextColor);
        recommendButton = createButton("Crop Recommendations", buttonColor, buttonTextColor);

        // Add buttons to panel
        buttonPanel.add(analyzeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteRecordButton);
        buttonPanel.add(recommendButton);

        add(buttonPanel, BorderLayout.CENTER);

        // Result area at the bottom
        resultArea = new JTextArea(12, 60);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        resultArea.setForeground(textColor);
        resultArea.setBackground(Color.WHITE);
        resultArea.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(textColor), "Soil Analysis Report"));
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        // Button actions
        analyzeButton.addActionListener(e -> analyzeSoil());
        clearButton.addActionListener(e -> clearFields());
        viewButton.addActionListener(e -> viewDatabase());
        deleteButton.addActionListener(e -> deleteAllData());
        displayButton.addActionListener(e -> displayRecord());
        updateButton.addActionListener(e -> updateRecord());
        deleteRecordButton.addActionListener(e -> deleteRecord());

        // Open crop recommendation page
        recommendButton.addActionListener(e -> openCropRecommendationPage());
    }

    // Helper method to create labels
    private JLabel createLabel(String text, Font font, Color fg) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(fg);
        return label;
    }

    // Helper method to create text fields
    private JTextField createTextField(Color fg, Color bg) {
        JTextField tf = new JTextField();
        tf.setForeground(fg);
        tf.setBackground(bg);
        tf.setCaretColor(fg);
        return tf;
    }

    // Helper method to create buttons
    private JButton createButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return button;
    }

    // Database connection
    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Analyze soil input and generate simple advice
    private void analyzeSoil() {
        try {
            double pH = Double.parseDouble(pHField.getText());
            double moisture = Double.parseDouble(moistureField.getText());
            double nitrogen = Double.parseDouble(nitrogenField.getText());
            double phosphorus = Double.parseDouble(phosphorusField.getText());
            double potassium = Double.parseDouble(potassiumField.getText());

            StringBuilder report = new StringBuilder("Soil Analysis Report:\n\n");

            // Basic pH advice
            if (pH < 6.0) report.append("Soil is acidic → Add lime.\n");
            else if (pH > 7.5) report.append("Soil is alkaline → Use gypsum.\n");
            else report.append("pH is neutral.\n");

            // Moisture advice
            if (moisture < 30) report.append("Soil is dry → Use irrigation.\n");
            else if (moisture > 70) report.append("Soil is wet → Improve drainage.\n");
            else report.append("Moisture is optimal.\n");

            // Nutrient advice
            if (nitrogen < 50) report.append("Nitrogen low → Add compost.\n");
            if (phosphorus < 40) report.append("Phosphorus low → Add rock phosphate.\n");
            if (potassium < 40) report.append("Potassium low → Add organic potassium.\n");

            if (report.toString().equals("Soil Analysis Report:\n\n")) report.append("Soil quality is good.\n");

            resultArea.setText(report.toString());

            // Save data to database
            saveToDatabase(pH, moisture, nitrogen, phosphorus, potassium);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Save soil data to database
    private void saveToDatabase(double pH, double moisture, double nitrogen, double phosphorus, double potassium) {
        String sql = "INSERT INTO soil_data (pH, moisture, nitrogen, phosphorus, potassium) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, pH);
            pstmt.setDouble(2, moisture);
            pstmt.setDouble(3, nitrogen);
            pstmt.setDouble(4, phosphorus);
            pstmt.setDouble(5, potassium);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // View all database records
    private void viewDatabase() {
        String sql = "SELECT * FROM soil_data";
        StringBuilder sb = new StringBuilder("Database Records:\n\n");

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                        .append(", pH: ").append(rs.getDouble("pH"))
                        .append(", Moisture: ").append(rs.getDouble("moisture"))
                        .append(", Nitrogen: ").append(rs.getDouble("nitrogen"))
                        .append(", Phosphorus: ").append(rs.getDouble("phosphorus"))
                        .append(", Potassium: ").append(rs.getDouble("potassium"))
                        .append("\n");
            }
            resultArea.setText(sb.toString());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Delete all records in database
    private void deleteAllData() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete all data?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            int rowsDeleted = stmt.executeUpdate("DELETE FROM soil_data");
            JOptionPane.showMessageDialog(this, rowsDeleted + " rows deleted.");
            resultArea.setText("");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Display a specific record by ID
    private void displayRecord() {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Record ID to display.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            String sql = "SELECT * FROM soil_data WHERE id = ?";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Record ID: ").append(rs.getInt("id")).append("\n")
                            .append("pH: ").append(rs.getDouble("pH")).append("\n")
                            .append("Moisture: ").append(rs.getDouble("moisture")).append("\n")
                            .append("Nitrogen: ").append(rs.getDouble("nitrogen")).append("\n")
                            .append("Phosphorus: ").append(rs.getDouble("phosphorus")).append("\n")
                            .append("Potassium: ").append(rs.getDouble("potassium")).append("\n");
                    resultArea.setText(sb.toString());
                } else JOptionPane.showMessageDialog(this, "No record found with ID: " + id);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Record ID must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching record: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Update a record by ID
    private void updateRecord() {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Record ID to update.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            double pH = Double.parseDouble(pHField.getText());
            double moisture = Double.parseDouble(moistureField.getText());
            double nitrogen = Double.parseDouble(nitrogenField.getText());
            double phosphorus = Double.parseDouble(phosphorusField.getText());
            double potassium = Double.parseDouble(potassiumField.getText());

            String sql = "UPDATE soil_data SET pH = ?, moisture = ?, nitrogen = ?, phosphorus = ?, potassium = ? WHERE id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setDouble(1, pH);
                pstmt.setDouble(2, moisture);
                pstmt.setDouble(3, nitrogen);
                pstmt.setDouble(4, phosphorus);
                pstmt.setDouble(5, potassium);
                pstmt.setInt(6, id);

                int rows = pstmt.executeUpdate();
                if (rows > 0) JOptionPane.showMessageDialog(this, "Record updated successfully.");
                else JOptionPane.showMessageDialog(this, "No record found with ID: " + id);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers for all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating record: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Delete a record by ID
    private void deleteRecord() {
        String idText = idField.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Record ID to delete.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idText);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete record ID: " + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            String sql = "DELETE FROM soil_data WHERE id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                int rowsDeleted = pstmt.executeUpdate();
                if (rowsDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Record deleted successfully.");
                    resultArea.setText("");
                } else JOptionPane.showMessageDialog(this, "No record found with ID: " + id);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Record ID must be a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting record: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Clear all input fields
    private void clearFields() {
        idField.setText("");
        pHField.setText("");
        moistureField.setText("");
        nitrogenField.setText("");
        phosphorusField.setText("");
        potassiumField.setText("");
        resultArea.setText("");
    }

    // Open crop recommendation page
    private void openCropRecommendationPage() {
        try {
            double pH = Double.parseDouble(pHField.getText());
            double moisture = Double.parseDouble(moistureField.getText());
            double nitrogen = Double.parseDouble(nitrogenField.getText());
            double phosphorus = Double.parseDouble(phosphorusField.getText());
            double potassium = Double.parseDouble(potassiumField.getText());

            CropRecommendationPage cropPage = new CropRecommendationPage(pH, moisture, nitrogen, phosphorus, potassium, this);
            cropPage.setVisible(true);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers to get crop recommendations.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Launch the login page first
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }
}

// Crop Recommendation page
class CropRecommendationPage extends JFrame {

    private JTextArea recommendationArea;
    private JButton backButton;
    private JFrame parentGUI;

    public CropRecommendationPage(double pH, double moisture, double nitrogen, double phosphorus, double potassium, JFrame parent) {
        parentGUI = parent;

        setTitle("Crop Recommendations");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout(10, 10));

        // Title label
        JLabel titleLabel = new JLabel("Recommended Crops Based on Soil Data", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Area to display recommendations
        recommendationArea = new JTextArea();
        recommendationArea.setEditable(false);
        recommendationArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        recommendationArea.setForeground(Color.BLACK);
        recommendationArea.setBackground(Color.WHITE);
        recommendationArea.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), "Crop Suggestions"));
        add(new JScrollPane(recommendationArea), BorderLayout.CENTER);

        // Back button to return to previous page
        backButton = new JButton("Back");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backButton.setBackground(new Color(34, 139, 34));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        backButton.addActionListener(e -> {
            parentGUI.setVisible(true);
            dispose();
        });

        // Generate crop recommendations based on soil data
        generateRecommendations(pH, moisture, nitrogen, phosphorus, potassium);
    }

    // Simple logic to recommend crops
    private void generateRecommendations(double pH, double moisture, double nitrogen, double phosphorus, double potassium) {
        StringBuilder sb = new StringBuilder();

        if (pH >= 6.0 && pH <= 7.5) sb.append("Wheat: Thrives in neutral soil.\n");
        if (pH < 6.0) sb.append("Potatoes: Suitable for slightly acidic soil.\n");
        if (pH > 7.5) sb.append("Barley: Performs well in alkaline soil.\n");

        if (moisture < 30) sb.append("Millets: Can grow in drier soil.\n");
        if (moisture > 70) sb.append("Rice: Prefers high moisture.\n");

        if (nitrogen < 50) sb.append("Legumes (Beans, Peas): Fix nitrogen and improve soil.\n");
        if (phosphorus < 40) sb.append("Root Vegetables (Carrot, Beetroot): Tolerates lower phosphorus.\n");
        if (potassium < 40) sb.append("Banana / Sugarcane: Can grow with moderate potassium.\n");

        if (sb.length() == 0) sb.append("Soil is ideal; most common crops can grow well.");

        recommendationArea.setText(sb.toString());
    }
}
