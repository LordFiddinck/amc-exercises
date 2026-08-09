package problem7package; 

import javax.swing.*; 
import java.awt.event.*; 
import java.awt.GridLayout; 

public class AulaP72 {


	// projeto precisamos de botton e text file
	//Jfilechoser
	// aplicação: Jpanel e um botão (JButton) que podemos carregar e e um Jlabel para mostrar quantas vezes clicamos

	private JLabel label = new JLabel("Celsius:0.0");
	private double cel=0.0;
	private JLabel label2=new JLabel("Fahrenheit: ");

	private JButton button = new JButton("converte");

	private JTextField textfield=new JTextField(10);


	public AulaP72() {
		JFrame.setDefaultLookAndFeelDecorated(false); //fica mais bonito
		JFrame frame = new JFrame("Contador de cliques");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JPanel p = new JPanel(); // criar o painel
		p.setLayout(new GridLayout(2,2));

		frame.setContentPane(p);
		textfield.setText("32.0");

		p.add(label2);
		p.add(textfield);
		p.add(label);
		p.add(button);


		//janela está em ciclo infinito à espera que haja um evento (ex. carregar no botão)

		button.addActionListener(new CarregaNB1()); // o que acontece quando carrego no botão
		frame.pack();//organiza no frame
		frame.setVisible(true);
	}


	private class CarregaNB1 implements ActionListener{

		public void actionPerformed(ActionEvent e) {

			String s=textfield.getText();
			double f=Double.parseDouble(s);
			cel=(f-32.0)/1.8;
			label.setText("Celsius:" + cel);
		}
	}



	public static void main(String[] args) {
		new AulaP72(); //abre uma janela
	}



}

