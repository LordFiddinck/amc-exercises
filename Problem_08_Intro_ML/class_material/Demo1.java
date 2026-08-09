import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class Demo1 {

	private JFrame frame;
	Amostra A;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Demo1 window = new Demo1();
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
	public Demo1() {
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
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(283, 39, 153, 203);
		//frame.getContentPane().add(textArea);
		
		JScrollPane scroll = new JScrollPane(textArea);
		scroll.setBounds(283, 39, 153, 203);
		frame.getContentPane().add(scroll);
		
		JFileChooser fileChooser = new JFileChooser();
		
		JButton btnNewButton = new JButton("Browse CSV File");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				fileChooser.showOpenDialog(fileChooser);
				//System.out.println(fileChooser.getSelectedFile());
				A = new Amostra(fileChooser.getSelectedFile().getAbsolutePath());
				//System.out.println(A);
				textArea.setText(A.toString());
				
			}
		});
		
		
		btnNewButton.setBounds(46, 34, 147, 25);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnDumpAmostra = new JButton("Dump Amostra");
		btnDumpAmostra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				FileOutputStream fout;
				try {
					fout = new FileOutputStream
							(fileChooser.getSelectedFile().getAbsolutePath() + ".ser", true);
					ObjectOutputStream oos = new ObjectOutputStream(fout);
					oos.writeObject(A);
					oos.close();
					fout.close();
				
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
					
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			    
			}
		});
		btnDumpAmostra.setBounds(40, 194, 153, 25);
		frame.getContentPane().add(btnDumpAmostra);
		

	}
}
