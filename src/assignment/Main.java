package assignment;
import javax.swing.*;
import java.awt.*;
public class Main {

	    public static void main(String[] args) {
	        // Ensure the UI is created on the Event Dispatch Thread (EDT)
	        SwingUtilities.invokeLater(() -> {
	            JFrame frame = new JFrame("My First UI");
	            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	            frame.setSize(400, 300);
	            
	            // Create a layout manager
	            frame.setLayout(new FlowLayout());
	            
	            // Add components
	            JButton button = new JButton("Click Me");
	            JLabel label = new JLabel("Hello, Thida!");
	            
	            frame.add(label);
	            frame.add(button);
	            
	            // Make it visible
	            frame.setLocationRelativeTo(null); // Centers the window
	            frame.setVisible(true);
	        });
	    }
	}

