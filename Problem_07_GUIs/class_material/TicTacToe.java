import java.awt.EventQueue;
import java.awt.Graphics;

import javax.swing.JFrame;
import java.awt.GridBagLayout;
import javax.swing.JTable;
import java.awt.Canvas;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Label;
import javax.swing.JTextPane;
import javax.swing.text.StyledEditorKit.ForegroundAction;

import java.awt.Button;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.awt.event.ActionEvent;
import java.awt.Font;

public class TicTacToe {

	private JFrame frame;
	private int playerX=0,playerO=0, whoIs = 0, win = 0;
	private int vals[][] = new int[3][3];
	
	public static int[] check(int[][] A) {
		int [] res = new int[2];
		res[0] = -1;
		res[1] = -1;
		if (A[0][0] == A[0][1] && A[0][1] == A[0][2]) {	
			if(A[0][0]>=0) {
				res[0] = A[0][0];
				res[1] = 0;
			}
		} if (A[1][0] == A[1][1] && A[1][1] == A[1][2]) {
			if(A[1][0]>=0) {
				res[0] = A[1][0];
				res[1] = 1;
			}
		} if (A[2][0] == A[2][1] && A[2][1] == A[2][2]) {	
			if(A[2][0]>=0) {
				res[0] = A[2][0];
				res[1] = 2;
			}
		} if (A[0][0] == A[1][0] && A[1][0] == A[2][0]) {
			if(A[0][0]>=0) {
				res[0] = A[0][0];
				res[1] = 3;
			}
		} if (A[0][1] == A[1][1] && A[1][1] == A[2][1]) {	
			if(A[0][1]>=0) {
				res[0] = A[0][1];
				res[1] = 4;
			}		
		} if (A[0][2] == A[1][2] && A[1][2] == A[2][2]) {
			if(A[0][2]>=0) {
				res[0] = A[0][2];
				res[1] = 5;
			}	
		} if (A[0][2] == A[1][1] && A[1][1] == A[2][0]) {	
			if(A[1][1]>=0) {
				res[0] = A[1][1];
				res[1] = 7;
			}	
		} if (A[0][0] == A[1][1] && A[1][1] == A[2][2]) {	
			if(A[1][1]>=0) {
				res[0] = A[1][1];
				res[1] = 6;
			}	
		}
		return res;
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TicTacToe window = new TicTacToe();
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
	public TicTacToe() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 750, 450);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		for(int i=0; i<3; i++)
			for(int j=0; j<3; j++)
				vals[i][j] = -1;
		
		
		JButton btnNewButton = new JButton("");
		JButton button = new JButton("");
		button.setBackground(new Color(255, 255, 255));
		JButton button_1 = new JButton("");
		button_1.setBackground(new Color(255, 255, 255));
		JButton button_2 = new JButton("");
		JButton button_3 = new JButton("");
		button_3.setBackground(new Color(255, 255, 255));
		JButton button_4 = new JButton("");
		button_4.setBackground(new Color(255, 255, 255));
		JButton button_5 = new JButton("");
		JButton button_6 = new JButton("");
		button_6.setBackground(new Color(255, 255, 255));
		JButton button_7 = new JButton("");
		button_7.setBackground(new Color(255, 255, 255));

		
		Label label = new Label("Player X");
		label.setBounds(439, 20, 283, 36);
		frame.getContentPane().add(label);
		
		JTextPane textPane = new JTextPane();
		textPane.setBounds(439, 57, 283, 47);
		frame.getContentPane().add(textPane);
		textPane.setText(""+0);
		
		JTextPane textPane_1 = new JTextPane();
		textPane_1.setBounds(439, 152, 283, 47);
		frame.getContentPane().add(textPane_1);
		textPane_1.setText(""+0);
		
		btnNewButton.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (btnNewButton.getText() == "" && win == 0) {
					btnNewButton.setText(whoIs == 0 ? "X" : "O");
					vals[0][0] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		btnNewButton.setBackground(new Color(255, 255, 255));
		btnNewButton.setForeground(new Color(0, 0, 0));
		btnNewButton.setBounds(22, 20, 117, 110);
		frame.getContentPane().add(btnNewButton);
		

		button.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button.setBounds(139, 20, 117, 110);
		frame.getContentPane().add(button);
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button.getText() == ""  && win == 0) {
					button.setText(whoIs == 0 ? "X" : "O");
					vals[0][1] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		
		button_1.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_1.setBounds(257, 20, 117, 110);
		frame.getContentPane().add(button_1);
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_1.getText() == "" && win == 0) {
					button_1.setText(whoIs == 0 ? "X" : "O");
					vals[0][2] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});
		
		
		button_2.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_2.setForeground(new Color(0, 0, 0));
		button_2.setBackground(new Color(255, 255, 255));
		button_2.setBounds(22, 133, 117, 110);
		frame.getContentPane().add(button_2);
		button_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_2.getText() == "" && win == 0) {
					button_2.setText(whoIs == 0 ? "X" : "O");
					vals[1][0] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});
		
		button_3.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_3.setBounds(139, 133, 117, 110);
		frame.getContentPane().add(button_3);
		button_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_3.getText() == "" && win == 0) {
					button_3.setText(whoIs == 0 ? "X" : "O");
					vals[1][1] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		button_4.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_4.setBounds(257, 133, 117, 110);
		frame.getContentPane().add(button_4);
		button_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_4.getText() == "" && win == 0) {
					button_4.setText(whoIs == 0 ? "X" : "O");
					vals[1][2] = whoIs;
					
					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		button_5.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_5.setForeground(new Color(0, 0, 0));
		button_5.setBackground(new Color(255, 255, 255));
		button_5.setBounds(22, 248, 117, 110);
		frame.getContentPane().add(button_5);
		button_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_5.getText() == "" && win == 0) {
					button_5.setText(whoIs == 0 ? "X" : "O");
					vals[2][0]= whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		button_6.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_6.setBounds(139, 248, 117, 110);
		frame.getContentPane().add(button_6);
		button_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_6.getText() == "" && win == 0) {
					button_6.setText(whoIs == 0 ? "X" : "O");
					vals[2][1] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		button_7.setFont(new Font("Lucida Grande", Font.PLAIN, 40));
		button_7.setBounds(257, 248, 117, 110);
		frame.getContentPane().add(button_7);
		button_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (button_7.getText() == "" && win == 0) {
					button_7.setText(whoIs == 0 ? "X" : "O");
					vals[2][2] = whoIs;

					whoIs = 1 - whoIs;
					int r[] = check(vals);
					if(r[0]>=0) {
						win = 1;
						if(r[0] == 0)
							playerX++;
						else
							playerO++;
						textPane.setText(""+playerX);
						textPane_1.setText(""+playerO);
						if (r[1] == 0) {
							btnNewButton.setForeground(Color.RED);
							button.setForeground(Color.RED);
							button_1.setForeground(Color.RED);
						}
						if(r[1] == 1) {
							button_2.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
						}
						if(r[1] == 2) {
							button_5.setForeground(Color.RED);
							button_6.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 3) {
							btnNewButton.setForeground(Color.RED);
							button_2.setForeground(Color.RED);
							button_5.setForeground(Color.RED);		
						}
						if(r[1] == 4) {
							button.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_6.setForeground(Color.RED);						}
						}
						if(r[1] == 5) {
							button_1.setForeground(Color.RED);
							button_4.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 6) {
							btnNewButton.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_7.setForeground(Color.RED);	
						}
						if(r[1] == 7) {
							button_1.setForeground(Color.RED);
							button_3.setForeground(Color.RED);
							button_5.setForeground(Color.RED);	
						}
					}
				}
			});

		
		Label label_1 = new Label("Player O");
		label_1.setBounds(439, 110, 283, 36);
		frame.getContentPane().add(label_1);
		
		Button button_8 = new Button("Play again");
		button_8.setBounds(436, 311, 142, 36);
		frame.getContentPane().add(button_8);
		button_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnNewButton.setText("");
				button.setText("");
				button_1.setText("");
				button_2.setText("");
				button_3.setText("");
				button_4.setText("");
				button_5.setText("");
				button_6.setText("");
				button_7.setText("");
				
				btnNewButton.setForeground(Color.BLACK);
				button.setForeground(Color.BLACK);
				button_1.setForeground(Color.BLACK);
				button_2.setForeground(Color.BLACK);
				button_3.setForeground(Color.BLACK);	
				button_4.setForeground(Color.BLACK);	
				button_5.setForeground(Color.BLACK);	
				button_6.setForeground(Color.BLACK);	
				button_7.setForeground(Color.BLACK);	
				whoIs = 1 - whoIs;
				win = 0;
				for(int i=0; i<3; i++)
					for(int j=0; j<3; j++)
						vals[i][j] = -1;
			}
		});

		
		Button button_9 = new Button("Reset");
		button_9.setBounds(584, 311, 142, 36);
		frame.getContentPane().add(button_9);
		button_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnNewButton.setText("");
				button.setText("");
				button_1.setText("");
				button_2.setText("");
				button_3.setText("");
				button_4.setText("");
				button_5.setText("");
				button_6.setText("");
				button_7.setText("");
				
				btnNewButton.setForeground(Color.BLACK);
				button.setForeground(Color.BLACK);
				button_1.setForeground(Color.BLACK);
				button_2.setForeground(Color.BLACK);
				button_3.setForeground(Color.BLACK);	
				button_4.setForeground(Color.BLACK);	
				button_5.setForeground(Color.BLACK);	
				button_6.setForeground(Color.BLACK);	
				button_7.setForeground(Color.BLACK);
				playerX = 0;
				playerO = 0;
				win = 0;
				whoIs = 1 - whoIs;
				textPane.setText("" + playerX);
				textPane_1.setText("" + playerO);
				for(int i=0; i<3; i++)
					for(int j=0; j<3; j++)
						vals[i][j] = -1;
			}
		});
		
		
	}
}
