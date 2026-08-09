import java.awt.Component;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.awt.event.ActionEvent;

public class Gui2 {
	Amostra A;
	private JFrame frame;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Gui2 window = new Gui2();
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
	public Gui2() {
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
		JLabel lblNewLabel = new JLabel("");

		JButton btnNewButton = new JButton("Read Object");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser fileChooser2 = new JFileChooser();
				fileChooser2.setDialogTitle("Object to open");   

				int userSelection = fileChooser2.showOpenDialog((Component)e.getSource());

				if (userSelection == JFileChooser.APPROVE_OPTION) {
					File fileToSave = fileChooser2.getSelectedFile();
					FileInputStream fileIn;
					try {
						fileIn = new FileInputStream(fileToSave);
						ObjectInputStream objectIn = new ObjectInputStream(fileIn);
						A = (Amostra)objectIn.readObject();
						objectIn.close();
						fileIn.close();

					} catch (IOException | ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					lblNewLabel.setText("Sucess");
				}
				else lblNewLabel.setText("Error");
			}
		});
		btnNewButton.setBounds(26, 29, 117, 29);
		frame.getContentPane().add(btnNewButton);

		textField = new JTextField();
		textField.setBounds(26, 87, 395, 61);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		JButton btnNewButton_1 = new JButton("MemberQ");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String [] sl = textField.getText().split(",");
				int a[] = new int[sl.length];
				for (int i = 0; i < a.length; i++)
					a[i]=Integer.parseInt(sl[i]);
				boolean r = A.MemberQ(a);
				lblNewLabel.setText(""+r);
			}
		});
		btnNewButton_1.setBounds(304, 168, 117, 29);
		frame.getContentPane().add(btnNewButton_1);


		lblNewLabel.setBounds(314, 209, 61, 16);
		frame.getContentPane().add(lblNewLabel);
	}

}
