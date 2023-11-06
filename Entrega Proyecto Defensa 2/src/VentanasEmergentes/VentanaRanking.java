package VentanasEmergentes;

import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import GUI.VentanaPrincipal;
import Logica.PuntajesManager;
import java.awt.Color;

@SuppressWarnings("serial")
public class VentanaRanking extends VentanaEmergente
{
	private JPanel contentPane;
	
	protected VentanaRanking(VentanaPrincipal ventana, CentralVentanasEmergentes central) 
	{
		super(ventana, central);
	}
	
	@Override
	protected void iniciarVentana() 
	{
		setTitle("RANKING");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setFocusable(false);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setFocusable(false);
		this.setLocationRelativeTo(null);
		
		  JTextArea salida = new JTextArea();
		  salida.setEditable(false);
		  salida.setFont(new Font("Arial Black",Font.BOLD,16));
		  salida.setBackground(Color.BLACK);
		  salida.setForeground(Color.WHITE);
		  salida.setFocusable(false);

		  JScrollPane barraSalida = new JScrollPane(salida);
		  barraSalida.setFocusable(false);
		  barraSalida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		  barraSalida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		  salida.append("");
		  getContentPane().add(barraSalida);
		  PuntajesManager.getInstance().mostrarPuntajes(salida);
	}


	@Override
	protected void notificarCierreDeVentana() 
	{
		ventanaPrincipal.notificarVentanaCerrada(this);  
		centralVentanas.notificarVentanaCerrada(this);
	}

}
