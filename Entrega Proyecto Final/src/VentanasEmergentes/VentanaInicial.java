package VentanasEmergentes;

import javax.swing.*;

import GUI.VentanaPrincipal;
import Logica.Ranking;

import java.awt.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class VentanaInicial extends VentanaConRanking
{
	private JPanel contentPane;
	private boolean textoModificado = false;
	
	public VentanaInicial(VentanaPrincipal ventana, CentralVentanasEmergentes central) 
	{
		super(ventana, central);
	}

	@Override
	protected void iniciarVentana() 
	{
		setTitle("Candy Crush");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 330);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		this.setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel title = new JLabel("Candy Crush");
		title.setBounds(154, 10, 127, 25);
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Lucida Bright", Font.PLAIN, 20));
		contentPane.add(title);		
		
		final JTextField texto = new JTextField("  Ingrese su nombre  ");
		texto.setFont(new Font("Lucida Bright", Font.PLAIN, 20));
		texto.setBounds(108, 54, 221, 31);
		texto.setHorizontalAlignment(JTextField.CENTER);
		texto.setFocusable(false);
		getContentPane().add(texto);
		
		//listener para texto
		texto.addMouseListener(new MouseAdapter()
		{
			@Override
            public void mouseClicked(MouseEvent e)
			{
				if(!textoModificado)
				{
					texto.setFocusable(true);
					texto.requestFocus();
					texto.setText("");
	            	textoModificado = true;
				}            	
			}
		});
		
		JButton inicio_caramelo = new JButton("Caramelos");
		inicio_caramelo.setFont(new Font("Tahoma", Font.BOLD, 16));
		inicio_caramelo.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				if(!estaRankingAbierto() && textoEsValido(texto) && textoModificado)
				{
					ventanaPrincipal.cargarDominioCaramelo();
					cargarNombreJugador(texto.getText().trim());
					dispose();
				}				
			}
		});
		inicio_caramelo.setForeground(Color.WHITE);
		inicio_caramelo.setBackground(Color.BLACK);
		inicio_caramelo.setBounds(154, 96, 136, 48);
		contentPane.add(inicio_caramelo);
		
		JButton inicio_alternativo = new JButton("Alternativo");
		inicio_alternativo.addActionListener(new ActionListener() 
		{
			public void actionPerformed(ActionEvent arg0)
			{
				if(!estaRankingAbierto() && textoEsValido(texto) && textoModificado)
				{
					ventanaPrincipal.cargarDominioAlternativo();
					cargarNombreJugador(texto.getText().trim());
					dispose();
				}
			}
		});
		inicio_alternativo.setForeground(Color.WHITE);
		inicio_alternativo.setFont(new Font("Tahoma", Font.BOLD, 16));
		inicio_alternativo.setBackground(Color.BLACK);
		inicio_alternativo.setBounds(154, 155, 136, 48);
		contentPane.add(inicio_alternativo);
		
		JButton button = super.generarBotonRanking();
		button.setBounds(154, 214, 136, 48);
		contentPane.add(button);
	}
	
	private void cargarNombreJugador(String nombre) 
	{
		Ranking.getInstance().setNombreJugador(nombre);
	}

	private boolean textoEsValido(JTextField texto) 
	{
		boolean valido = true;
		
		if(texto.getText().trim().compareTo("") == 0)
		{
			System.out.println("invalido");
			valido = false;
		}
		
		return valido;
	}

	@Override
	public void dispose()
	{
		notificarCierreDeVentana();
		super.dispose();
	}

	@Override
	protected void notificarCierreDeVentana() 
	{
		centralVentanas.notificarVentanaCerrada(this);
		ventanaPrincipal.empezar();
	}
}
