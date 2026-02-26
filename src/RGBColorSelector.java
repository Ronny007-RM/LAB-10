import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorSelector extends JFrame implements ActionListener {

    JComboBox<Integer> redBox, greenBox, blueBox;
    JButton showButton;
    JPanel colorPanel;

    public RGBColorSelector() {
        setTitle("RGB Color Selector");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel to display color
        colorPanel = new JPanel();
        colorPanel.setBounds(200, 30, 150, 150);
        colorPanel.setBackground(Color.WHITE);
        add(colorPanel);

        // Values 0–255
        Integer[] values = new Integer[256];
        for (int i = 0; i <= 255; i++) values[i] = i;

        // Labels
        JLabel redLabel = new JLabel("Red");
        redLabel.setBounds(30, 30, 50, 25);
        add(redLabel);

        JLabel greenLabel = new JLabel("Green");
        greenLabel.setBounds(30, 70, 50, 25);
        add(greenLabel);

        JLabel blueLabel = new JLabel("Blue");
        blueLabel.setBounds(30, 110, 50, 25);
        add(blueLabel);

        // Combo Boxes
        redBox = new JComboBox<>(values);
        redBox.setBounds(90, 30, 80, 25);
        add(redBox);

        greenBox = new JComboBox<>(values);
        greenBox.setBounds(90, 70, 80, 25);
        add(greenBox);

        blueBox = new JComboBox<>(values);
        blueBox.setBounds(90, 110, 80, 25);
        add(blueBox);

        // Button
        showButton = new JButton("Show Output");
        showButton.setBounds(60, 160, 120, 30);
        add(showButton);

        showButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        int r = (Integer) redBox.getSelectedItem();
        int g = (Integer) greenBox.getSelectedItem();
        int b = (Integer) blueBox.getSelectedItem();

        Color selectedColor = new Color(r, g, b);
        colorPanel.setBackground(selectedColor);
    }

    public static void main(String[] args) {
        new RGBColorSelector().setVisible(true);
    }
}
