import javax.swing.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // ===== IMAGE =====
        ImageIcon icon = new ImageIcon("user.png"); // put image in project folder
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setBounds(350, 20, 100, 100);
        add(imageLabel);

        // ===== LABEL + TEXTFIELD =====
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 30, 100, 25);
        add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 30, 150, 25);
        add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 70, 100, 25);
        add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 70, 150, 25);
        add(emailField);

        // ===== TEXT AREA =====
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 110, 100, 25);
        add(addressLabel);

        JTextArea addressArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(addressArea);
        scrollPane.setBounds(150, 110, 200, 80);
        add(scrollPane);

        // ===== RADIO BUTTONS =====
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 210, 100, 25);
        add(genderLabel);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 210, 80, 25);
        add(male);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 210, 80, 25);
        add(female);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        // ===== CHECKBOX =====
        JLabel hobbyLabel = new JLabel("Hobbies:");
        hobbyLabel.setBounds(50, 250, 100, 25);
        add(hobbyLabel);

        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(150, 250, 100, 25);
        add(reading);

        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(250, 250, 100, 25);
        add(sports);

        // ===== BUTTON =====
        JButton submit = new JButton("Register");
        submit.setBounds(180, 320, 120, 30);
        add(submit);

        // ===== BUTTON ACTION =====
        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                String address = addressArea.getText();
                String gender = male.isSelected() ? "Male" : "Female";
                String hobbies = "";

                if (reading.isSelected()) hobbies += "Reading ";
                if (sports.isSelected()) hobbies += "Sports";

                JOptionPane.showMessageDialog(null,
                        "Registered Successfully!\nName: " + name +
                                "\nEmail: " + email +
                                "\nAddress: " + address +
                                "\nGender: " + gender +
                                "\nHobbies: " + hobbies);
            }
        });
    }

    public static void main(String[] args) {
        new RegistrationForm().setVisible(true);
    }
}
