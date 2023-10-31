package GUI;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Logica.Juego;

import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.SwingConstants;

public class VentanaFinJuego extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;


	/**
	 * Create the frame.
	 */
	public VentanaFinJuego(boolean gano, Juego juego) {
		setTitle("Fin del juego");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 0, 0));
        JLabel resultadoLabel = new JLabel("");
        resultadoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultadoLabel.setForeground(new Color(255, 255, 255));
        resultadoLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        resultadoLabel.setBackground(Color.WHITE);
        if (gano) {
            resultadoLabel.setText("¡Has ganado el juego!");
        } else {
            resultadoLabel.setText("¡Has perdido el juego!");
        }
        
        JButton botonReiniciar = new JButton("Comenzar de nuevo");
        botonReiniciar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) {
        		dispose();
				juego.iniciarDeNuevo();
        	}
        });
        
        botonReiniciar.setForeground(Color.WHITE);
        botonReiniciar.setFont(new Font("Tahoma", Font.BOLD, 16));
        botonReiniciar.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(0, 1, 0, 0));
        panel.add(resultadoLabel);
        panel.add(botonReiniciar);
        getContentPane().add(panel);
    }
}
