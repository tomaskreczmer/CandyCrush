package VentanasEmergentes;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import GUI.VentanaPrincipal;
import Logica.DescripcionNivel;

@SuppressWarnings("serial")
public class VentanaDescripcionNivel extends VentanaEmergente
{
	private JPanel contentPane;
	private JTextArea salida;

	protected VentanaDescripcionNivel(VentanaPrincipal ventana, CentralVentanasEmergentes central, DescripcionNivel descripcion) 
	{
		super(ventana, central);
		
		salida.append(descripcion.getDescripcionNivel());
		salida.setBounds(getBounds());
	}

	@Override
	protected void iniciarVentana() 
	{
		setTitle("Descripcion de nivel");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setFocusable(false);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setFocusable(false);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		
		  salida = new JTextArea();
		  salida.setEditable(false);
		  salida.setFont(new Font("Arial Black",Font.BOLD,16));
		  salida.setBackground(Color.BLACK);
		  salida.setForeground(Color.WHITE);
		  salida.setFocusable(false);		  
		  JScrollPane barraSalida = new JScrollPane(salida);
		  barraSalida.setFocusable(false);
		  barraSalida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		  barraSalida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		  salida.append("");
		  getContentPane().add(barraSalida);
	}

	@Override
	protected void notificarCierreDeVentana() 
	{
		ventanaPrincipal.notificarVentanaDescripcionCerrada();
		centralVentanas.notificarVentanaCerrada(this);
	}
}
