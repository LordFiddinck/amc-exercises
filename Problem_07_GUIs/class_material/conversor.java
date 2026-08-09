import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class conversor {

	private JFrame frame;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					conversor window = new conversor();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public conversor() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("ºC to ºF");

		btnNewButton.setBounds(275, 41, 151, 40);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnfToc = new JButton("ºF to ºC");
		btnfToc.setBounds(275, 93, 151, 40);
		frame.getContentPane().add(btnfToc);
		
		textField = new JTextField();
		textField.setText("0");
		textField.setBounds(27, 47, 215, 63);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(30, 188, 215, 63);
		frame.getContentPane().add(lblNewLabel);
		
		JButton btnReset = new JButton("RESET");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textField.setText("0");
				lblNewLabel.setText(null);
			}
		});
		btnReset.setBounds(275, 149, 151, 40);
		frame.getContentPane().add(btnReset);
		
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double temp = Double.parseDouble(textField.getText());
				lblNewLabel.setText(String.format("%.2f",(temp * 1.8000 + 32.00))+"ºF");
			}
		});
		
		btnfToc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double temp = Double.parseDouble(textField.getText());
				lblNewLabel.setText(String.format("%.2f",((temp - 32.00) / 1.8000))+"ºC");
			}
		});
	}
}
