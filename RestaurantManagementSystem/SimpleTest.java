import javax.swing.*;
import java.awt.*;

public class SimpleTest extends JFrame {
    
    public SimpleTest() {
        setTitle("Restaurant Management System - Simple Test");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Restaurant Management System");
        label.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(label);
        
        JButton button = new JButton("Test Button");
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Hello! Java is working correctly!");
        });
        panel.add(button);
        
        setContentPane(panel);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleTest().setVisible(true);
        });
    }
} 