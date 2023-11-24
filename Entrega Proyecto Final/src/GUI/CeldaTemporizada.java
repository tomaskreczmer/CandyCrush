package GUI;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

import Animadores.AnimadorDeEntidades;
import Logica.EntidadLogica;

@SuppressWarnings("serial")
public class CeldaTemporizada extends Celda implements EntidadGraficaTemporizada
{
	public CeldaTemporizada(AnimadorDeEntidades a, EntidadLogica e, int s, ImagenesCelda imagenes)
	{
		super();
		animador = a;
		entidad_logica = e;
		size_label = s;
		
		this.imagenes = imagenes;
		
		setHorizontalAlignment(SwingConstants.CENTER);
		setVerticalAlignment(SwingConstants.CENTER);
		
		setBounds(e.getColumna()*size_label, e.getFila()*size_label, size_label, size_label);
		//setBounds((e.get_columna() * size_label) + (int) (size_label * 1.4f), (e.get_fila( ) *size_label) + (int) (size_label * 0.7f), size_label, size_label);
		setFont(new Font("System", Font.BOLD, 30));
		this.setForeground(Color.decode("#4de85a"));
		super.setText("");
	}

	@Override
	public void setFont(String nombre, int tipo, int tamaño)
	{
		setFont(new Font(nombre, tipo, tamaño));
	}
	
	@Override
	public void setText(String text)
	{
		super.setText(text);
	}

	@Override
	public void setColor(Color color)
	{
		this.setForeground(color);
	}


}
