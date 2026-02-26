import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChanger extends JFrame implements ActionListener {

    JList<String> colorList;
    JButton changeButton;
    JPanel panel;

    public ColorChanger() {
        setTitle("Color Changer");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Panel whose color will change
        panel = new JPanel();
        panel.setBounds(200, 30, 150, 150);
        panel.setBackground(Color.WHITE);
        add(panel);

        // List box with colors
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        JScrollPane sp = new JScrollPane(colorList);
        sp.setBounds(30, 30, 120, 100);
        add(sp);

        // Button
        changeButton = new JButton("Change Color");
        changeButton.setBounds(30, 150, 120, 30);
        add(changeButton);

        changeButton.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String selected = colorList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Please select a color");
            return;
        }

        switch (selected) {
            case "Red":
                panel.setBackground(Color.RED);
                break;
            case "Green":
                panel.setBackground(Color.GREEN);
                break;
            case "Blue":
                panel.setBackground(Color.BLUE);
                break;
            case "Yellow":
                panel.setBackground(Color.YELLOW);
                break;
        }
    }

    public static void main(String[] args) {
        new ColorChanger().setVisible(true);
    }
}
