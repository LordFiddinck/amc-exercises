package problem7package; 

import javax.swing.*; 
import java.awt.event.*; 
import java.awt.GridLayout; 

public class AulaP71 { 


	// projeto precisamos de botton e text file
	//Jfilechoser
	// aplicação: Jpanel e um botão (JButton) que podemos carregar e e um Jlabel para mostrar quantas vezes clicamos

	private JLabel label = new JLabel("numero cliques");

	private JButton button = new JButton("clica-me");

	private int nclicks=0;


	public AulaP71() {
		JFrame.setDefaultLookAndFeelDecorated(false); //fica mais bonito
		JFrame frame = new JFrame("Contador de cliques");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel p = new JPanel(); // criar o painel

		frame.setContentPane(p);

		p.add(label);
		p.add(button);


		//janela está em ciclo infinito à espera que haja um evento (ex. carregar no botão)

		button.addActionListener(new CarregaNB1()); // o que acontece quando carrego no botão
		frame.pack();//organiza no frame
		frame.setVisible(true);
	}


	private class CarregaNB1 implements ActionListener{

		public void actionPerformed(ActionEvent e) {


			nclicks++;
			label.setText("Número de cliques:" + nclicks);
		}
	}



	public static void main(String[] args) {
		new AulaP71(); //abre uma janela
	} 
} 
