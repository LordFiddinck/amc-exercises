import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Demo2 {

	private JFrame frame;
	Amostra A;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Demo2 window = new Demo2();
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
	public Demo2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	
	static boolean equalQ(int a[],int b[]) {
		boolean r=a.length==b.length;
		for(int i=0; r && i<a.length; i++) r=r&&(a[i]==b[i]);
		return r;
	}
	
	static boolean contains(Amostra A, int a[]) {
		boolean r=false;
		for(int[] e: A.getList()) r=r||equalQ(e,a);
		return r;
	}
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(195, 38, 200, 20);
		frame.getContentPane().add(textArea);
		
		JFileChooser fileChooser = new JFileChooser();
		
		JButton btnNewButton = new JButton("Read Amostra");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 fileChooser.showOpenDialog(fileChooser);
				 
				 
				try {
					FileInputStream streamIn = new FileInputStream(fileChooser.getSelectedFile().getAbsolutePath());
					ObjectInputStream objectinputstream = new ObjectInputStream(streamIn);
				     //MyClass readCase = (MyClass) objectinputstream.readObject();
					A = (Amostra) objectinputstream.readObject();
					objectinputstream.close();
					streamIn.close();
					System.out.println(A);
					textArea.setText("Amostra read successfully!");
					
				
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			     
				
			}
		});
		btnNewButton.setBounds(29, 38, 133, 25);
		frame.getContentPane().add(btnNewButton);
		
		textField = new JTextField();
		textField.setBounds(48, 134, 226, 19);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		JButton btnCheck = new JButton("Check");
		btnCheck.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String line = textField.getText();
				//System.out.println(line);
				String cvsSplitBy = ",";
				String[] country     = line.split(cvsSplitBy);
				int[] stringToIntVec = new int[country.length];
				for (int i = 0; i < country.length; i++)
					stringToIntVec[i] = Integer.parseInt(country[i]);
				//System.out.println(Arrays.toString(stringToIntVec));
				if(contains(A,stringToIntVec))textArea.setText("pertence");
				else textArea.setText(" não pertence");
 				
			}
		});
		btnCheck.setBounds(48, 198, 117, 25);
		frame.getContentPane().add(btnCheck);
		

	}
}
