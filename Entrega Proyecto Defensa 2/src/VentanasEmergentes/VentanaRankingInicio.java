package VentanasEmergentes;

import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import Logica.PuntajesManager;
import java.awt.Color;

@SuppressWarnings("serial")
public class VentanaRankingInicio extends VentanaEmergente
{
	private JPanel contentPane;
	private VentanaInicial ventana;

	protected VentanaRankingInicio(VentanaInicial ventana)
	{
		super(null, null);
		this.ventana = ventana;
	}
	
	@Override
	protected void iniciarVentana() 
	{
		setTitle("Ranking");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setFocusable(false);
		this.setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setFocusable(false);
		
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
		ventana.notificarRankingCerrado();
	}

}
