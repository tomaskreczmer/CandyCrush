package GUI;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Logica.Juego;

import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Init extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Create the frame.
	 */
	public Init() {
		setTitle("Candy Crush");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 330);
		contentPane = new JPanel();
		contentPane.setBackground(Color.BLACK);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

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
				Juego.DOMINIO = "caramelos";
				Juego.empezar();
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
				Juego.DOMINIO = "alternativo";
				Juego.empezar();
				dispose();
			}
		});
		inicio_alternativo.setForeground(Color.WHITE);
		inicio_alternativo.setFont(new Font("Tahoma", Font.BOLD, 16));
		inicio_alternativo.setBackground(Color.BLACK);
		inicio_alternativo.setBounds(134, 134, 148, 63);
		contentPane.add(inicio_alternativo);
		
		JButton btnRanking = new JButton("RANKNG");
		btnRanking.setForeground(Color.WHITE);
		btnRanking.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnRanking.setBackground(Color.BLACK);
		btnRanking.setBounds(134, 208, 148, 63);
		btnRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VentanaRanking frame = new VentanaRanking(null);
				frame.setVisible(true);
			}
		});
		contentPane.add(btnRanking);
	}
}
