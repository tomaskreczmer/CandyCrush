package VentanasEmergentes;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import GUI.VentanaPrincipal;

import java.awt.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class VentanaInicial extends VentanaEmergente
{
	private JPanel contentPane;
	private static VentanaRankingInicio ranking = null;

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
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel title = new JLabel("Candy Crush");
		title.setBounds(140, 11, 127, 25);
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Lucida Bright", Font.PLAIN, 20));
		contentPane.add(title);
		
		JButton inicio_caramelo = new JButton("Caramelos");
		inicio_caramelo.setFont(new Font("Tahoma", Font.BOLD, 16));
		inicio_caramelo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ventanaPrincipal.cargarDominioCaramelo();
				dispose();
			}
		});
		inicio_caramelo.setForeground(Color.WHITE);
		inicio_caramelo.setBackground(Color.BLACK);
		inicio_caramelo.setBounds(134, 60, 148, 63);
		contentPane.add(inicio_caramelo);
		
		JButton inicio_alternativo = new JButton("Alternativo");
		inicio_alternativo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				ventanaPrincipal.cargarDominioAlternativo();
				dispose();
			}
		});
		inicio_alternativo.setForeground(Color.WHITE);
		inicio_alternativo.setFont(new Font("Tahoma", Font.BOLD, 16));
		inicio_alternativo.setBackground(Color.BLACK);
		inicio_alternativo.setBounds(134, 134, 148, 63);
		contentPane.add(inicio_alternativo);
		
		VentanaInicial instancia = this;
		JButton btnRanking = new JButton("Ranking");
		btnRanking.setForeground(Color.WHITE);
		btnRanking.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnRanking.setBackground(Color.BLACK);
		btnRanking.setBounds(134, 208, 148, 63);
		btnRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0)
			{
				if(ranking == null)
				{
					ranking = new VentanaRankingInicio(instancia);
					ranking.setVisible(true);
				}
			}
		});
		contentPane.add(btnRanking);
	}
	
	@Override
	public void dispose()
	{
		notificarCierreDeVentana();
		super.dispose();
	}
	
	public void notificarRankingCerrado()
	{
		ranking = null;
	}

	@Override
	protected void notificarCierreDeVentana() 
	{
		centralVentanas.notificarVentanaCerrada(this);
		ventanaPrincipal.empezar();
	}
}
