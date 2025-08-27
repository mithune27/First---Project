
	import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

// Customer class
class Customer {
    private String customerName;
    private String customerNumber;
    private String city;
    private String state;
    private String pincode;

    // Constructor
    public Customer(String customerName, String customerNumber, String city, String state, String pincode) {
        this.customerName = customerName;
        this.customerNumber = customerNumber;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getPincode() {
        return pincode;
    }

    @Override
    public String toString() {
        return "Customer Name: " + customerName + ", Customer Number: " + customerNumber +
               ", City: " + city + ", State: " + state + ", Pincode: " + pincode;
    }
}

// CustomerManagement class
class CustomerManagement {
    private ArrayList<Customer> customerList = new ArrayList<>();

    // Add customer
    public void addCustomer(Customer customer) {
        customerList.add(customer);
    }

    // Search customer
    public Customer searchCustomer(String customerNumber) {
        for (Customer customer : customerList) {
            if (customer.getCustomerNumber().equals(customerNumber)) {
                return customer;
            }
        }
        return null;
    }

    // Write customer name to a file
    public void writeCustomerNameToFile(String customerName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("customer.txt"))) {
            writer.write(customerName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Read customer name from a file
    public String readCustomerNameFromFile() {
        StringBuilder customerName = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader("customer.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                customerName.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return customerName.toString();
    }
}

// Swing Application
public class CustomerApp extends JFrame {
    private JTextField nameField, numberField, cityField, stateField, pincodeField, searchField;
    private JTextArea displayArea;
    private CustomerManagement customerManagement = new CustomerManagement();

    public CustomerApp() {
        setTitle("Customer Management");
        setLayout(new GridLayout(8, 2));

        add(new JLabel("Customer Name:"));
        nameField = new JTextField(20);
        add(nameField);

        add(new JLabel("Customer Number:"));
        numberField = new JTextField(20);
        add(numberField);

        add(new JLabel("City:"));
        cityField = new JTextField(20);
        add(cityField);

        add(new JLabel("State:"));
        stateField = new JTextField(20);
        add(stateField);

        add(new JLabel("Pincode:"));
        pincodeField = new JTextField(20);
        add(pincodeField);

        JButton addButton = new JButton("Add Customer");
        addButton.addActionListener(new AddCustomerListener());
        add(addButton);

        add(new JLabel("Search by Customer Number:"));
        searchField = new JTextField(20);
        add(searchField);

        JButton searchButton = new JButton("Search Customer");
        searchButton.addActionListener(new SearchCustomerListener());
        add(searchButton);

        JButton displayButton = new JButton("Display Customers");
        displayButton.addActionListener(new DisplayCustomerListener());
        add(displayButton);

        displayArea = new JTextArea(5, 20);
        add(new JScrollPane(displayArea));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setVisible(true);
    }

    private class AddCustomerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String number = numberField.getText();
            String city = cityField.getText();
            String state = stateField.getText();
            String pincode = pincodeField.getText();

            Customer customer = new Customer(name, number, city, state, pincode);
            customerManagement.addCustomer(customer);
            displayArea.setText("Customer added successfully!");
        }
    }

    private class SearchCustomerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String customerNumber = searchField.getText();
            Customer customer = customerManagement.searchCustomer(customerNumber);
            if (customer != null) {
                customerManagement.writeCustomerNameToFile(customer.getCustomerName());
                displayArea.setText("Customer found and saved to file.");
            } else {
                displayArea.setText("Customer not found.");
            }
        }
    }

    private class DisplayCustomerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String customerData = customerManagement.readCustomerNameFromFile();
            displayArea.setText(customerData.isEmpty() ? "No data to display." : customerData);
        }
    }

    public static void main(String[] args) {
        new CustomerApp();
    }
}