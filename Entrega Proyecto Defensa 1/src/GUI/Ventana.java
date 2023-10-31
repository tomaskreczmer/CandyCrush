package GUI;

import java.awt.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.LinkedList;

import Animadores.CentralAnimaciones;
import Entidades.*;
import Logica.*;

import javax.swing.*;


/**
 * Modela el comportamiento de la Ventana de la aplicación.
 * Ofrece servicios para comunicar los diferentes elementos que conforman la gráfica de la aplicación con la lógica de la misma.
 *
 */
@SuppressWarnings("serial")
public class Ventana extends JFrame implements VentanaNotificable, TableroGrafico, ObjetivoGrafico
{	
	protected TableroInteraccionable tablero;
	
	protected CentralAnimaciones mi_animador;
	
	protected int filas;
	protected int columnas;
	
	private boolean bloquearInput = false;
	
	protected int animaciones_pendientes;
	protected boolean bloquear_intercambios;
	
	protected JPanel panel_principal;
	private int size_label = 60;
	
	protected Juego juego;
	
	protected JLabel cantMovimientos;
	protected JLabel cantGlaseados;
	protected JLabel cantAzules;
	protected JLabel cantRojos;
	protected JLabel cantVerdes;
	protected JLabel cantNaranjas;
	protected JLabel cantGelatinas;
	protected JLabel cantRayados;
	protected JLabel cantEnvueltos;
	protected JLabel tiempo;
	protected JLabel cantVioletas;
	protected JLabel puntos;
	
	/**
	 * Inicializa la ventana asociada al juego en progreso, considerando
	 * @param j El juego que controlará la lógica de la aplicación, y con quien comunicará los movimientos del jugador.
	 * @param f La cantidad de filas del tablero.
	 * @param c La cantidad de columnas del tablero.
	 */
	public Ventana(int vidas,  int f, int c,Objetivo obj, Tablero t, int puntaje, Juego j)
	{
		mi_animador = new CentralAnimaciones(this);
		
		filas = f;
		columnas = c;

		animaciones_pendientes = 0;
		bloquear_intercambios = false;
		
		juego = j;
		
		inicializar(vidas, puntaje);		
		tablero = t;
		t.setTableroGrafico(this);
		obj.setObjetivoGrafico(this);
	}
	
	/**
	 * Asocia todas las entidades lógicas creadas a partir del generador de nivel, con las entidades gráficas que deberá crear la ventana
	 * y visualizar gráficamente.
	 */
	public void asociar_entidades_logicas_graficas(Tablero mi_tablero)
	{
		LinkedList<TDP2> listaTDP2 = mi_tablero.ListaTPD2();
		
		for(TDP2 tdp2 : listaTDP2)
		{
			asociar_TDP2(tdp2, tdp2.getTiempoInicial());
		}
		
		Entidad e;
		EntidadGrafica eg;
		Gelatina g;
		
		for (int f = 0; f < mi_tablero.get_filas(); f++)
		{
			for (int c = 0; c < mi_tablero.get_columnas(); c++)
			{		
				g = mi_tablero.getGelatina(f, c);
				e = mi_tablero.get_entidad(f, c);
				
				eg = agregar_entidad(g);
				g.set_entidad_grafica(eg);
				
				eg = agregar_entidad(e);
				e.set_entidad_grafica(eg);			
			}
		}
		
		setVisible(true);
	}
	
	public synchronized void asociar_entidad_logica_grafica(Entidad e)
	{
		EntidadGrafica eg;
		eg = agregar_entidad(e);
		e.set_entidad_grafica(eg);
		repaint();
	}
	
	public void asociar_entidad_logica_grafica_vacia(Entidad e) {
		EntidadGrafica eg;
		eg = new CeldaVacia();
		e.set_entidad_grafica(eg);
	}
	
	public void cambiar_entidad_logica_grafica(Entidad e) {
		EntidadGrafica eg = e.getEntGrafica();
		eliminar_entidad((Celda) eg);
	}
	
	private void asociar_TDP2(TDP2 e, int tiempo)
	{
		CeldaTemporizada eg;
		eg = agregarCeldaTemporizada(e, tiempo);
		e.setTemporizadorGrafico(eg);
	}
	
	/**
	 * Crea una nueva celda, que quedará asociada a la entidad lógica parametrizada, a partir de la ubicación de esta.
	 * Agrega y deja visible la celda creada, por sobre la pantalla.
	 * @param e Entidad lógica con la que quedará asociada la celda.
	 * @return La entidad gráfica creada.
	 */
	public EntidadGrafica agregar_entidad(EntidadLogica e)
	{
		Celda celda = new Celda(mi_animador, e, size_label);
		panel_principal.add(celda);
		return celda;
	}
	
	public CeldaTemporizada agregarCeldaTemporizada(TDP2 e, int tiempo)
	{
		CeldaTemporizada celdaTemporizada = new CeldaTemporizada(mi_animador, e, size_label);
		
		panel_principal.add(celdaTemporizada);
		
		panel_principal.add(celdaTemporizada);
		
		return celdaTemporizada;
	}
	
	public void eliminar_entidad(Celda e) {
		panel_principal.remove(e);
		panel_principal.repaint();
	}
	@Override
	public synchronized void notificarse_animacion_en_progreso()
	{
		bloquear_intercambios = true;		
	}
	
	public void setBloquearInput(boolean b)
	{
		bloquearInput = b;
	}
	
	@Override
	public synchronized void notificarse_animacion_finalizada()
	{
		bloquear_intercambios = false;	
		tablero.ejecutarSiguienteCascada();
		
	}
	
	protected void inicializar(int vidaInicial, int puntaje) {
		setTitle("Candy Crush");
		setSize(new Dimension(700, 538));
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());
		
		
		panel_principal = new JPanel();
		panel_principal.setSize(size_label * filas, size_label * columnas);
		panel_principal.setLayout(null);
		panel_principal.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {	
				switch(e.getKeyCode()) {
					case KeyEvent.VK_LEFT: 	{ if(!bloquear_intercambios && !bloquearInput) tablero.mover_jugador(Juego.IZQUIERDA); break; }
					case KeyEvent.VK_RIGHT: { if(!bloquear_intercambios && !bloquearInput) tablero.mover_jugador(Juego.DERECHA); break; }
					case KeyEvent.VK_UP: 	{ if(!bloquear_intercambios && !bloquearInput) tablero.mover_jugador(Juego.ARRIBA);break; }
					case KeyEvent.VK_DOWN: 	{ if(!bloquear_intercambios && !bloquearInput) tablero.mover_jugador(Juego.ABAJO); break; }
					case KeyEvent.VK_W:		{ if(!bloquear_intercambios && !bloquearInput) tablero.intercambiar(Juego.ARRIBA); break; }
					case KeyEvent.VK_S:		{ if(!bloquear_intercambios && !bloquearInput) tablero.intercambiar(Juego.ABAJO); break; }
					case KeyEvent.VK_A:		{ if(!bloquear_intercambios && !bloquearInput) tablero.intercambiar(Juego.IZQUIERDA); break; }
					case KeyEvent.VK_D:		{ if(!bloquear_intercambios && !bloquearInput) tablero.intercambiar(Juego.DERECHA); break; } 
				}
			}
		});
		
		getContentPane().add(panel_principal, BorderLayout.CENTER);
		
		panel_principal.setFocusable(true);
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.EAST);
		panel.setLayout(new GridLayout(0, 1));
		
		JLabel vida = new JLabel("");
		panel.add(vida);
		vida.setText(Integer.toString(vidaInicial));
		JLabel azules = new JLabel("Cantidad de azules: ");
		panel.add(azules);
		cantAzules = new JLabel("");
		panel.add(cantAzules);
		
		JLabel verdes = new JLabel("Cantidad de verdes: ");
		panel.add(verdes);
		cantVerdes = new JLabel("");
		panel.add(cantVerdes);
		
		JLabel naranjas = new JLabel("Cantidad de naranjas: ");
		panel.add(naranjas);
		cantNaranjas = new JLabel("");
		panel.add(cantNaranjas);
		
		JLabel violeta = new JLabel("Cantidad de violetas: ");
		panel.add(violeta);
		cantVioletas = new JLabel("");
		panel.add(cantVioletas);
		
		JLabel rojos = new JLabel("Cantidad de rojos: ");
		panel.add(rojos);
		cantRojos = new JLabel("");
		panel.add(cantRojos);
		
		JLabel movimientos = new JLabel("Cantidad de movimientos: ");
		panel.add(movimientos);
		cantMovimientos = new JLabel("");
		panel.add(cantMovimientos);

		JLabel gelatinas = new JLabel("Cantidad de Gelatinas: ");
		panel.add(gelatinas);
		cantGelatinas = new JLabel("");
		panel.add(cantGelatinas);
		
		
		JLabel envueltos = new JLabel("Cantidad de Envueltos: ");
		panel.add(envueltos);
		cantEnvueltos = new JLabel("");
		panel.add(cantEnvueltos);
		
		JLabel rayados = new JLabel("Cantidad de Rayados: ");
		panel.add(rayados);
		cantRayados = new JLabel("");
		panel.add(cantRayados);
		
		JLabel glaseados = new JLabel("Cantidad de Glaseados: ");
		panel.add(glaseados);
		
		
		cantGlaseados = new JLabel("");
		panel.add(cantGlaseados);
		
		tiempo = new JLabel("");
		panel.add(tiempo);
		tiempo.setText(String.valueOf(0));
		
		JLabel puntuacion = new JLabel("Puntos:");
		panel.add(puntuacion);
		puntos = new JLabel(Integer.toString(puntaje));
		panel.add(puntos);
		
		
		
		JPanel panelR = new JPanel();
		getContentPane().add(panelR, BorderLayout.SOUTH);
		JButton btnRanking = new JButton("RANKING");
		btnRanking.setForeground(Color.WHITE);
		btnRanking.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnRanking.setBackground(Color.BLACK);
		btnRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				VentanaRanking frame = new VentanaRanking(juego);
				frame.setVisible(true);
				juego.pausarJuego();
			}
		});
		panelR.add(btnRanking);
	}
	
	@Override
	public void notificarHistoria()
	{
		mi_animador.notificarHistoria();
	}

	@Override
	public JLabel getTiempoLabel()
	{
		return tiempo;
	}

	@Override
	public JLabel getColorLabel(int c)
	{
		switch(c)
		{
			case(1):
				return cantAzules;
			case(2):
				return cantVerdes;
			case(3):
				return cantNaranjas;
			case(4):
				return cantVioletas;
			case(5):
				return cantRojos;	
		}
		
		return null;
	}

	@Override
	public JLabel getMovimientosLabel()
	{
		return cantMovimientos;
	}

	@Override
	public JLabel getGlaseadosLabel()
	{
		return cantGlaseados;
	}

	@Override
	public JLabel getGelatinasLabel()
	{
		return cantGelatinas;
	}

	@Override
	public JLabel getRayadosLabel()
	{
		return cantRayados;
	}

	@Override
	public JLabel getEnvueltosLabel()
	{
		return cantEnvueltos;
	}

	@Override
	public JLabel getPuntosLabel()
	{
		return puntos;
	}
	
	@Override
	public void requestFocus()
	{
		super.requestFocus();
		panel_principal.requestFocus();
	}
}
