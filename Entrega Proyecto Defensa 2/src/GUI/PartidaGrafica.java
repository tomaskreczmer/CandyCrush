package GUI;

import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.util.LinkedList;

import javax.swing.*;
import javax.swing.border.MatteBorder;

import Objetivo.Objetivo;

@SuppressWarnings("serial")
public class PartidaGrafica extends JPanel
{
	private LinkedList<JLabel> labels;
	
	private JLabel Tiempo;
	private JLabel Movimientos;
	private JLabel Puntos;
	private JLabel Vidas;
	
	//tamaño de la imagen del label vida
	private final int SIZE_VIDA = 30;
	// para separar un poco el texto de la imagen.
	public String spacing = " ";
	//para cambiar de fuente de manera rapida.
	private String fontName = "System";
	
	public PartidaGrafica()
	{
		super();
		labels = new LinkedList<JLabel>();
		
		setBackground(java.awt.Color.GRAY);	
		//layout capaz de mover cosas si quedan afuera de la ventana
		setLayout(new FlowLayout(FlowLayout.CENTER,5,5));
		
		Movimientos = new JLabel();
		Tiempo = new JLabel();
		Puntos = new JLabel();
		Vidas = new JLabel();
		
		Tiempo.setFont(new Font(fontName, Font.PLAIN, 20));
		Tiempo.setText("Tiempo: ");
		
		Movimientos.setFont(new Font(fontName, Font.PLAIN, 20));
		Movimientos.setText("Movimentos: 0");
		
		Puntos.setFont(new Font(fontName, Font.PLAIN, 20));
		Puntos.setText("Puntos: 0");
		
		Vidas.setFont(new Font(fontName, Font.PLAIN, 30));
		Vidas.setText("Vidas");
		
		add(Vidas);
		add(Tiempo);
		add(Movimientos);
		add(Puntos);
		
		asociarImagenVida();		
	}
	
	public void eliminarLabel(JLabel label)
	{
		labels.remove(label);
		remove(label);
		
		//el borde queda feo si queda uno solo
		if(labels.size() == 1)
		{
			labels.getFirst().setBorder(null);
		}
	}
	
	public void setVidas(int v)
	{
		Vidas.setText(spacing + Integer.toString(v));
	}
	
	public void setMovimientos(int m)
	{
		Movimientos.setText("Movimientos: " + Integer.toString(m));
	}
	
	public void setPuntos(int p)
	{
		Puntos.setText("Puntos: " + p);
	}
	
	public void setTiempo(int t)
	{
		Tiempo.setText("Tiempo: " + Integer.toString(t));
	}
	
	public void setText(JLabel label, String text)
	{
		label.setText(spacing + text);
		revalidate();
	}
	
	private void asociarImagenVida()
	{
		ImageIcon imgIcon = new ImageIcon(this.getClass().getResource("/imagenes/vida.png"));
		Image imgEscalada = imgIcon.getImage().getScaledInstance(SIZE_VIDA, SIZE_VIDA, Image.SCALE_SMOOTH);
		Icon iconoEscalado = new ImageIcon(imgEscalada);
		Vidas.setIcon(iconoEscalado);
	}
	
	public JLabel crearLabel(Objetivo o)
	{
		JLabel label = new JLabel();
		
		ImageIcon imgIcon = o.getImagenObjetivo();
		Image imgEscalada = imgIcon.getImage().getScaledInstance(o.getSize(), o.getSize(), Image.SCALE_SMOOTH);
		Icon iconoEscalado = new ImageIcon(imgEscalada);
		label.setIcon(iconoEscalado);
		
		label.setFont(new Font(fontName, Font.BOLD, 30));
		label.setText(spacing + o.getCantidad());
		//borde gris porque si :P
		label.setBorder(new MatteBorder(1,1,1,1,java.awt.Color.LIGHT_GRAY));
		labels.add(label);
		add(label);
		
		revalidate();
		
		return label;
	}
}
