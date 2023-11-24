package GUI;

import java.awt.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;

import Animadores.CentralAnimaciones;
import Entidades.*;
import Input.InputJuego;
import Logica.*;
import VentanasEmergentes.*;
import javax.swing.*;


/**
 * Modela el comportamiento de la Ventana de la aplicación.
 * Ofrece servicios para comunicar los diferentes elementos que conforman la gráfica de la aplicación con la lógica de la misma.
 *
 */
@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame implements TableroGrafico
{		
	private Tablero tablero;
	private PartidaGrafica partidaGrafica;
	private CentralAnimaciones animador;
	private JPanel panelCeldas;
	private Pausador pausador;
	private Juego juego;
	
	protected static CentralVentanasEmergentes centralVentanas = null;
	protected static ImagenesJuego imagenesJuego = null;
	
	private LinkedList<Celda> listaCeldas;
	
	private int size_label = 60;
	
	/**
	 * constructor responsable de crear la ventana la primera vez que se ejecuta el programa.
	 * crea una central de ventanas si esta no se creo antes, ademas de agregar el input a la ventana.
	 */
	private VentanaPrincipal()
	{
		super();
		
		InputJuego input = InputJuego.getInstance();
		add(input);
		input.requestFocus();
		
		listaCeldas = new LinkedList<Celda>();
		
		if(centralVentanas == null)
			centralVentanas = new CentralVentanasEmergentes();
	}
	
	/**
	 * crea una ventana nueva dado un juego y partida grafica pasados por parametro, ademas de agregar el input a la ventana
	 */
	private VentanaPrincipal(Juego juego, PartidaGrafica partidaGrafica)
	{
		super();
		
		this.partidaGrafica = partidaGrafica;
		
		InputJuego input = InputJuego.getInstance();
		add(input);
		input.requestFocus();
		
		listaCeldas = new LinkedList<Celda>();
		
		this.juego = juego;
	}
	
	//------------------------------------------------------------------COMANDOS------------------------------------------------------------------//

	/**
	 * Inicia el proceso de creacion y visualizacion de la GUI, ademas se recibe un pausador por parametro el cual la ventana
	 * usara para pausar el estado del juego.
	 * al tablero pasado por parametro se le establese su tablero grafico.
	 */
	public void inicializar(int vidas, int filas, int columnas, Tablero tablero, Pausador pausador) 
	{
		this.tablero = tablero;
		this.pausador = pausador;
		
		//pausador.reiniciarEstado();
		
		animador = new CentralAnimaciones(this);		
		tablero.setTableroGrafico(this);		
		
		setTitle("Candy Crush");
		setSize(new Dimension(600, 538));
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		getContentPane().setLayout(new BorderLayout());		
		
		partidaGrafica.setFocusable(false);
		partidaGrafica.setBounds(size_label * columnas + 10,0, 150, 500);
		
		panelCeldas = new JPanel();
		panelCeldas.setSize(size_label * filas, size_label * columnas);
		panelCeldas.setLayout(null);
		panelCeldas.add(partidaGrafica);				
		panelCeldas.setFocusable(false);
		getContentPane().add(panelCeldas, BorderLayout.CENTER);
		
		JPanel panelR = new JPanel();
		getContentPane().add(panelR, BorderLayout.SOUTH);
		JButton btnRanking = new JButton("RANKING");
		
		btnRanking.setForeground(Color.WHITE);
		btnRanking.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnRanking.setBackground(Color.BLACK);
		btnRanking.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent arg0) 
			{
				abrirVentanaRanking();
			}
		});
		panelR.add(btnRanking);
		
		try
		{
			repaint();

		}
		catch(Exception e)
		{
			System.out.println("repint exception");
		}
		this.setLocationRelativeTo(null);
		setVisible(true);
	}
	
	@Override
	public synchronized void crearEntidadEspecial(Entidad e)
	{
		asociar_entidad_logica_grafica(e);
		tablero.notificarAnimacionesTerminadas();
	}
	
	/**
	 * Asocia todas las entidades lógicas contenidas en un tablero pasado por parametro, con las entidades gráficas que se deberan crear
	 * y visualizar gráficamente.
	 */
	public  void asociar_entidades_logicas_graficas(Tablero mi_tablero)
	{
		LinkedList<TDP2> listaTDP2 = mi_tablero.getListaTDP2();
		LinkedList<Modificador> listaModificadores = mi_tablero.getListaModificadores();
		
		for(Modificador m : listaModificadores)
		{
			asociarModificador(m);
		}
		
		for(TDP2 tdp2 : listaTDP2)
		{
			asociar_TDP2(tdp2, tdp2.getTiempoInicial());
		}		
		
		Entidad entidad;
		Celda entidadGrafica;
		
		for (int f = 0; f < mi_tablero.getCantidadFilas(); f++)
		{
			for (int c = 0; c < mi_tablero.getCantidadColumnas(); c++)
			{		
				entidad = mi_tablero.getEntidadEn(f, c);
				
				int distancia = (f * f + c * c) + 1;
				
				if(c < mi_tablero.getCantidadColumnas() / 2)
				{
					entidadGrafica = agregar_entidad(entidad, entidad.getColumna() - distancia, entidad.getFila() - distancia);
				}
				else
				{
					entidadGrafica = agregar_entidad(entidad, entidad.getColumna() + distancia, entidad.getFila() + distancia);
				}
				
				entidad.set_entidad_grafica(entidadGrafica);	
				
				animador.animarInicioNivel(entidadGrafica);
			}
		}	
		
	}
	
	private Celda agregar_entidad(Entidad entidad, int x, int y) 
	{
		Celda celda = new Celda(animador, entidad, size_label, imagenesJuego, x, y);
		panelCeldas.add(celda);
		listaCeldas.add(celda);
		return celda;
	}

	private synchronized void asociarModificador(Modificador m)
	{
		EntidadGrafica eg = agregar_entidad(m);
		m.set_entidad_grafica(eg);
		m.getEntGrafica().animarAparicion();
	}
		
	public void cargarDominioCaramelo() 
	{
		imagenesJuego = new ImagenesJuegoCaramelos();	
	}
	
	public void cargarDominioAlternativo() 
	{
		imagenesJuego = new ImagenesJuegoAlternativo();		
	}
	
	/**
	 * se crea y asocia una imagen en la ventana a la entidad pasada por parametro.
	 */
	public synchronized void asociar_entidad_logica_grafica(Entidad e)
	{
		EntidadGrafica eg;
		repaint();
		eg = agregar_entidad(e);
		e.set_entidad_grafica(eg);
	}
	
	/**
	 * se crea y asocia solo la parte logica de una imagen a una entidad pasada por parametro.
	 */
	public synchronized void asociar_entidad_logica_grafica_vacia(Entidad e)
	{
		EntidadGrafica eg;
		eg = new CeldaVacia();
		e.set_entidad_grafica(eg);
	}
	
	/**
	 * elimina de la ventana la imagen asociada a una entidad pasada por parametro.
	 */
	public synchronized void eliminar_entidad_grafica(Entidad e)
	{
		EntidadGrafica eg = e.getEntGrafica();
		eliminar_entidad((Celda) eg);
	}
	
	/**
	 * se se crea y asocia a una entidad de tipo tdp-2 su respectiva imagen en la ventana.
	 * @param tiempo tiempo del temporizador de la entidad.
	 */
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
	public synchronized EntidadGrafica agregar_entidad(Entidad e)
	{
		Celda celda = new Celda(animador, e, size_label, imagenesJuego);
		panelCeldas.add(celda);
		listaCeldas.add(celda);
		return celda;
	}
	
	public synchronized EntidadGrafica agregar_entidad(Modificador e)
	{
		Celda celda = new Celda(animador, e, size_label, imagenesJuego);
		panelCeldas.add(celda);
		listaCeldas.add(celda);
		celda.cambiar_imagen(imagenesJuego.getImagenesTransparente().getImagenDesenfocada());
		return celda;
	}
	
	public CeldaTemporizada agregarCeldaTemporizada(TDP2 e, int tiempo)
	{
		CeldaTemporizada celdaTemporizada = new CeldaTemporizada(animador, e, size_label, imagenesJuego.getImagenesTransparente());
		
		panelCeldas.add(celdaTemporizada);
		
		return celdaTemporizada;
	}
	
	public synchronized void eliminar_entidad(Celda e) 
	{
		
		
		try
		{
			repaint();
			panelCeldas.remove(e);
			listaCeldas.remove(e);
		}
		catch(Exception exc)
		{
			System.out.println("repint exception");
		}
	}
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args)
	{
		EventQueue.invokeLater(new Runnable()
		{
			public void run() 
			{
				try 
				{
					VentanaPrincipal instancia = new VentanaPrincipal();
					centralVentanas.abrirVentanaInicial(instancia);
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
				}
			}
		});
	}
	
	/**
	 * Método MAIN de lanzamiento de la APP.
	 * @param args
	 */
	public void empezar() 
	{
		EventQueue.invokeLater(new Runnable()
		{
            public void run() 
            {
                try 
                {
                	juego = new Juego();
                	empezarJuego();
                } 
                catch (Exception e) 
                {
                    e.printStackTrace();
                }
            }
        });
	}
	
	/**
	 * crea una nueva ventana, juego y partida grafica
	 * reinicia el puntaje acumulado y empieza un nuevo juego.
	 */
	public void reiniciarVentana()
	{
		dispose();
		PuntajePartida.getInstance().reiniciarPuntaje();
		VentanaPrincipal ventana = new VentanaPrincipal(new Juego(), new PartidaGrafica());
		ventana.empezarJuego();
	}
	
	public void empezarJuego()
	{
		partidaGrafica = new PartidaGrafica();
		
		juego.generarJuego(partidaGrafica, this, juego.getNivelActual());
	}
	
	public void notificarJuegoGenerado(int nivel)
	{
		centralVentanas.abrirVentanaDescripcionNivel(this, new DescripcionNivel(nivel));
	}
	
	public void siguienteNivel()
	{
		partidaGrafica = new PartidaGrafica();
		dispose();
		juego.generarJuego(partidaGrafica, new VentanaPrincipal(juego, partidaGrafica), juego.getNivelActual());
	}
		
	//------------------------------------------------------------------CONSULTAS------------------------------------------------------------------//

	public void notificarAnimacionesInicioFinalizadas()
	{
		juego.empezarJuego(partidaGrafica);
	}
	
	@Override
	public void notificarHistoria()
	{
		animador.notificarHistoria();
	}

	public void notificarVentanaCerrada(VentanaRanking v)
	{
		pausador.reanudar();
		InputJuego.getInstance().darFocus();
	}

	public void abrirVentanaNivelGanado() 
	{
		for(Celda celda : listaCeldas)
		{
			celda.notificarse_detonacion();
		}
		
		centralVentanas.abrirVentanaNivelGanado(this);
		pausador.pausar();
	}
	
	public void abrirVentanaRanking()
	{
		//bloquea la posibilidad de abrir ranking cuando hay otra ventana abierta.
		if(!pausador.estaPausado())
		{
			centralVentanas.abrirVentanaRanking(this);
			pausador.pausar();
		}
	}
	
	public void abrirVentanaNivelPerdido() 
	{
		for(Celda celda : listaCeldas)
		{
			celda.notificarse_detonacion();
		}
		
		centralVentanas.abrirVentanaNivelPerdido(this);
		pausador.pausar();
	}
	
	public void notificarVentanaDescripcionCerrada()
	{
		this.asociar_entidades_logicas_graficas(tablero);
	}
	
	public void abrirVentanaJuegoGanado()
	{
		for(Celda celda : listaCeldas)
		{
			celda.notificarse_detonacion();
		}
		
		centralVentanas.abrirVentanaJuegoGanado(this);
		pausador.pausar();
	}
	
	public void abrirVentanaJuegoPerdido()
	{
		for(Celda celda : listaCeldas)
		{
			celda.notificarse_detonacion();
		}
		
		centralVentanas.abrirVentanaJuegoPerdido(this);
		pausador.pausar();
	}
	
	public static ImagenesJuego getImagenesDelJuego()
	{
		return imagenesJuego;
	}
	

	public synchronized void notificarse_animacion_finalizada()
	{
		if(!pausador.estaPausado())
		{
			//InputJuego.getInstance().desbloquearInput();
			tablero.notificarAnimacionesTerminadas();
		}			
	}
}
