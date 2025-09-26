package personapp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Main {

    private JFrame mainFrame;
    private JLabel headerLabel;
    private JLabel statusLabel;
    private JPanel controlPanel;
    private JPanel formPanel;

    public Main() {
        prepareBasicGUI();
    }

    private void prepareBasicGUI() {
        mainFrame = new JFrame("Person Info Entry");
        mainFrame.setSize(400, 400);
        mainFrame.setLayout(new GridLayout(4, 1));

        headerLabel = new JLabel("", JLabel.CENTER);
        statusLabel = new JLabel("", JLabel.CENTER);
        statusLabel.setSize(350, 100);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 2));

        mainFrame.add(headerLabel);    // Row 1
        mainFrame.add(controlPanel);   // Row 2
        mainFrame.add(formPanel);      // Row 3
        mainFrame.add(statusLabel);    // Row 4

        mainFrame.setVisible(true);
    }

    private void CreateImplementGUI() {
        headerLabel.setText("Person Info: Swing");

        // First Name
        JLabel lblFirstName = new JLabel("First Name: ");
        final JTextField txtFirstName = new JTextField(20);

        // Middle Name
        JLabel lblMiddleName = new JLabel("Middle Name: ");
        final JTextField txtMiddleName = new JTextField(20);

        // Last Name
        JLabel lblLastName = new JLabel("Last Name: ");
        final JTextField txtLastName = new JTextField(20);

        // Email
        JLabel lblEmail = new JLabel("Email: ");
        final JTextField txtEmail = new JTextField(20);

        // Submit Button
        JButton submitButton = new JButton("Submit");
        submitButton.setHorizontalAlignment(SwingConstants.CENTER);

        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Person temp = new Person();
                temp.setFirstName(txtFirstName.getText());
                temp.setMiddleName(txtMiddleName.getText());
                temp.setLastName(txtLastName.getText());
                temp.setEmail(txtEmail.getText());

                if (!temp.Feedback.contains("ERROR:")) {
                    String data = "Name: " + temp.getFirstName() + " " + temp.getMiddleName() + " " + temp.getLastName();
                    data += "\nEmail: " + temp.getEmail();
                    statusLabel.setText(data);
                } else {
                    statusLabel.setText(temp.Feedback);
                }
            }
        });

        // Good Sample Button
        JButton goodButton = new JButton("Good Sample");
        goodButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtFirstName.setText("Dalynn");
                txtMiddleName.setText("N/A");
                txtLastName.setText("Jacobs");
                txtEmail.setText("djacobs@ric.edu");
            }
        });

        // Bad Sample Button
        JButton badButton = new JButton("Bad Sample");
        badButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtFirstName.setText("poop");
                txtMiddleName.setText("bad");
                txtLastName.setText("stupid");
                txtEmail.setText("nope");
            }
        });

        // Add buttons to control panel
        controlPanel.add(goodButton);
        controlPanel.add(badButton);

        // Add form components to form panel
        formPanel.add(lblFirstName);
        formPanel.add(txtFirstName);
        formPanel.add(lblMiddleName);
        formPanel.add(txtMiddleName);
        formPanel.add(lblLastName);
        formPanel.add(txtLastName);
        formPanel.add(lblEmail);
        formPanel.add(txtEmail);
        formPanel.add(submitButton);

        // Ensure everything is visible
        mainFrame.setVisible(true);
    }

    public static void main(String[] args) {
        Main driver = new Main();
        driver.CreateImplementGUI();
    }
}