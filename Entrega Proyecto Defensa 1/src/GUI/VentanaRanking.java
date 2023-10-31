package GUI;

import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import Logica.Juego;

import java.awt.Color;
import javax.swing.JTextPane;

public class VentanaRanking extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;


	public VentanaRanking(Juego j) {
		setTitle("RANKING");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		  JTextArea salida = new JTextArea();
		  salida.setEditable(false);
		  salida.setFont(new Font("Arial Black",Font.BOLD,16));
		  salida.setBackground(Color.BLACK);
		  salida.setForeground(Color.WHITE);

		  JScrollPane barraSalida = new JScrollPane(salida);
		  barraSalida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		  barraSalida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		  salida.append("Puedes agregar texto aquí.\n\n\n\n\n\n\n\n as \n\n\n\n\n\n\n\n\n\nsa");
		  getContentPane().add(barraSalida);
		  
		  this.addWindowListener(new java.awt.event.WindowAdapter()
		  {
			    @Override
			    public void windowClosing(java.awt.event.WindowEvent windowEvent)
			    {
			    	if(j != null)
			    		j.reanudarJuego();        
			    }
			});
	}

}
