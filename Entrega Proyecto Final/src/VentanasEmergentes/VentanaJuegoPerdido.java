package VentanasEmergentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import GUI.VentanaPrincipal;

@SuppressWarnings("serial")
public class VentanaJuegoPerdido extends VentanaConRanking
{

	protected VentanaJuegoPerdido(VentanaPrincipal ventana, CentralVentanasEmergentes central)
	{
		super(ventana, central);
	}

	@Override
	protected void iniciarVentana()
	{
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
        resultadoLabel.setText("¡Has Perdido el juego!");

        
        JButton botonReiniciar = new JButton("Comenzar de nuevo");
        botonReiniciar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent arg0) 
        	{
        		if(!estaRankingAbierto())
        		{
            		dispose();
            		notificarCierreDeVentana();
    				ventanaPrincipal.reiniciarVentana();
        		}
        	}
        });
        
        botonReiniciar.setForeground(Color.WHITE);
        botonReiniciar.setFont(new Font("Tahoma", Font.BOLD, 16));
        botonReiniciar.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(0, 1, 0, 0));
        panel.add(resultadoLabel);
        panel.add(botonReiniciar);
        getContentPane().add(panel);	
        
        panel.add(super.generarBotonRanking());
	}

	@Override
	protected void notificarCierreDeVentana()
	{
		centralVentanas.notificarVentanaCerrada(this);
	}

}
