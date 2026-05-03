import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

// Class to store patient details
class Patient {
    int id;
    String name;
    int age;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Disease: " + disease;
    }
}

// Main GUI class
public class HospitalManagementSystemGUI extends JFrame implements ActionListener {

    // GUI components
    JTextField idField, nameField, ageField, diseaseField;
    JTextArea outputArea;
    JButton addButton, viewButton, clearButton, searchButton;

    // Data storage
    ArrayList<Patient> patients = new ArrayList<>();

    // Constructor
    HospitalManagementSystemGUI() {
        setTitle("Hospital Management System");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top panel for input
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Patient Information"));

        inputPanel.add(new JLabel("Patient ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Disease:"));
        diseaseField = new JTextField();
        inputPanel.add(diseaseField);

        // Buttons
        addButton = new JButton("Add Patient");
        viewButton = new JButton("View All Patients");
        searchButton = new JButton("Search by ID");
        clearButton = new JButton("Clear");

        inputPanel.add(addButton);
        inputPanel.add(viewButton);
        inputPanel.add(searchButton);
        inputPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);

        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Add listeners
        addButton.addActionListener(this);
        viewButton.addActionListener(this);
        clearButton.addActionListener(this);
        searchButton.addActionListener(this);

        setVisible(true);
    }

    // Handle button clicks
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String disease = diseaseField.getText();

                patients.add(new Patient(id, name, age, disease));
                outputArea.append("Patient added successfully!\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid data.");
            }

        } else if (e.getSource() == viewButton) {
            outputArea.setText("List of Patients:\n");
            for (Patient p : patients) {
                outputArea.append(p + "\n");
            }

        } else if (e.getSource() == searchButton) {
            try {
                int searchId = Integer.parseInt(
                        JOptionPane.showInputDialog(this, "Enter Patient ID to search:"));
                boolean found = false;
                for (Patient p : patients) {
                    if (p.id == searchId) {
                        outputArea.setText("Patient Found:\n" + p + "\n");
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    outputArea.setText("No patient found with ID " + searchId + "\n");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }

        } else if (e.getSource() == clearButton) {
            idField.setText("");
            nameField.setText("");
            ageField.setText("");
            diseaseField.setText("");
            outputArea.setText("");
        }
    }

    // Main method
    public static void main(String[] args) {
        new HospitalManagementSystemGUI();
    }
}
