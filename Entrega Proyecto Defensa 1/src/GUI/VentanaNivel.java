package GUI;

import javax.swing.*;

import Logica.Juego;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


@SuppressWarnings("serial")
public class VentanaNivel extends JFrame {
	protected Juego mi_juego;
    public VentanaNivel(Juego j,final boolean nivelCompletado) {
    	mi_juego = j;
        setTitle("Nivel Completado");

        // Configurar el tamaño de la ventana
        setSize(400, 200);

        // Configurar el diseño de la ventana
        getContentPane().setLayout(new BorderLayout());

        // Crear un panel para colocar el mensaje y los botones en el centro
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Crear el mensaje de nivel completado o perdido
        JLabel mensaje = new JLabel(nivelCompletado ? "Nivel Completado" : "Nivel Perdido");
        mensaje.setFont(new Font("Arial Black", Font.PLAIN, 23));
        mensaje.setForeground(Color.WHITE);
        mensaje.setBackground(Color.BLACK);
        mensaje.setHorizontalAlignment(JLabel.CENTER);
        panel.add(mensaje, BorderLayout.CENTER);

        // Crear los botones "Avanzar al Siguiente" y "Reintentar Nivel"
        JButton botonAvanzar = new JButton(nivelCompletado ? "Avanzar al Siguiente" : "Reintentar Nivel");
        botonAvanzar.setFont(new Font("Tahoma", Font.PLAIN, 16));
        botonAvanzar.setForeground(Color.WHITE);
        botonAvanzar.setBackground(Color.BLACK);
        botonAvanzar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Aquí puedes agregar la lógica para avanzar al siguiente nivel o reintentar el nivel
                // Por ejemplo, puedes cerrar esta ventana y realizar las acciones necesarias en tu juego.
            	if(nivelCompletado) {mi_juego.siguienteNivel();}
            	else {mi_juego.resetarNivel();}
                dispose(); // Cierra la ventana actual
            }
        });
        panel.add(botonAvanzar, BorderLayout.SOUTH);

        // Agregar el panel al centro de la ventana
        getContentPane().add(panel, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
        // Centrar la ventana en la pantalla
        setLocationRelativeTo(null);
    }
}