package Logica;

import java.util.LinkedList;
import java.util.Random;

import Entidades.*;
import GUI.*;
import Input.InputJuego;

/**
 * Modela el tablero de la aplicación. 
 * Mantiene control sobre las entidades, y provee acceso a ellas.
 * Se responsabiliza por desatar los intercambios entre entidades, y retrotrae los mismos cuando estos no provocan matchs. 
 *
 */
public class Tablero implements TableroDetonable, TableroInteraccionable, ObjetoPausable
{	
	protected Nivel nivel;
	protected TableroGrafico tableroGrafico;
	
	protected boolean[] columnasParaCheckear; 
	
	protected LinkedList<TDP2> ListaTDP2;
	protected LinkedList<Glaseado> listaGlaseados;
	protected LinkedList<Entidad> EntidadesParaCrear;
	protected LinkedList<Entidad> EntidadesParaEliminar;
	
	protected Entidad [][] entidades;
	protected Gelatina[][] gelatinas;
	

	//probabiilidad medido en porcentaje
	private int PROBABILIDAD_TDP1 = 5;
	
	public static final int CREAR_ENVUELTO = 50001;
	public static final int CREAR_RAYADO_VERTICAL = 50002;
	public static final int CREAR_RAYADO_HORIZONTAL = 50003;

	protected int filas;
	protected int columnas;	
	protected int cantidadCascadas;
	
	
	protected Formas formas;	
	
	Random random = new Random();
	
	protected int pos_f_jugador;
	protected int pos_c_jugador;
	
	public Tablero(int nivel)
	{
		filas = 0;
		columnas = 0;
		
		InputJuego.getInstance().setTableroInteraccionable(this);
		Pausador.agregarObjeto(this);
		
		EntidadesParaEliminar = new LinkedList<Entidad>();
		EntidadesParaCrear = new LinkedList<Entidad>();
		listaGlaseados = new LinkedList<Glaseado>();
		ListaTDP2 = new LinkedList<TDP2>();		
		
		formas = new Formas(nivel);		
	}
	
	public void setTableroGrafico(TableroGrafico t)
	{
		tableroGrafico = t;
	}
	
	public void setNivel(Nivel n)
	{
		nivel = n;
	}
	
	public void setProbabilidadTDP1(int p)
	{
		PROBABILIDAD_TDP1 = p;
	}
	
	public int get_filas() {
		return filas;
	}
	
	public int get_columnas() {
		return columnas;
	}
	
	public void agregarGelatina(int f, int c)
	{
		Gelatina g = new GelatinaActivada(f, c, this);
		gelatinas[f][c] = g;
	}
	
	public Entidad get_entidad(int f, int c)
	{
		return entidades[f][c];
	}
	
	public Gelatina getGelatina(int f, int c)
	{
		return gelatinas[f][c];
	}
	
	public void agregarTDP2(int f, int c, int tiempo)
	{
		TDP2 e = new TDP2(f, c, this, tiempo);
		entidades[f][c] = e;
		ListaTDP2.add(e);
	}
	
	public LinkedList<TDP2> ListaTPD2()
	{
		return ListaTDP2;
	}
	
	/**
	 * Se eliminan las entidades y gelatinas de este tablero y se especifica su nuevo tamaño.
	 * @param f Numero de filas que este tablero pasara a tener.
	 * @param c Numero de columnas que este tablero pasara a tener.
	 */
	public void resetar_tablero(int f, int c)
	{
		filas = f;
		columnas = c;
		pos_f_jugador = 0;
		pos_c_jugador = 0;
		entidades = new Entidad[f][c];
		gelatinas = new Gelatina[f][c];
		columnasParaCheckear = new boolean[c];
		
		for(int i = 0; i < filas; i++)
		{
			for(int j = 0; j < columnas; j++)
			{
				gelatinas[i][j] = new GelatinaDesactivada(i, j, this);
			}
		}
	}
	
	public void agregar_entidad(Entidad e) {
		entidades[e.get_fila()][e.get_columna()] = e;
	}
	
	public void agregarGlaseado(Glaseado g)
	{
		agregar_entidad(g);
		listaGlaseados.add(g);
	}
	
	/**
	 * La entidad que este en la fila y columna pasados por parametros pasara a estar enfocada, desenfocando la anterior.
	 * @param f Fila de la entidad que se quiere enfocar.
	 * @param c Columna de la entidad que se quiere enfocar.
	 */
	public void fijar_jugador(int f, int c) {
		entidades[f][c].enfocar();
		entidades[pos_f_jugador][pos_c_jugador].desenfocar();
		pos_f_jugador = f;
		pos_c_jugador = c;
	}
	
	@Override
	public void mover_jugador(int d)
	{		
		switch(d) 
		{
			case Juego.ABAJO:
				mover_jugador_auxiliar(pos_f_jugador + 1, pos_c_jugador);		
			break;
			case Juego.ARRIBA:
				mover_jugador_auxiliar(pos_f_jugador - 1, pos_c_jugador);	
			break;
			case Juego.IZQUIERDA:
				mover_jugador_auxiliar(pos_f_jugador, pos_c_jugador - 1);	
			break;
			case Juego.DERECHA:
				mover_jugador_auxiliar(pos_f_jugador, pos_c_jugador + 1);			
			break;
		}
	}
	
	@Override
	public void intercambiar(int d) 
	{
		switch(d) 
		{
			case Juego.ABAJO:
				intercambiar_auxiliar(pos_f_jugador + 1, pos_c_jugador, d);		
			break;
			case Juego.ARRIBA:
				intercambiar_auxiliar(pos_f_jugador - 1, pos_c_jugador, d);		
			break;
			case Juego.IZQUIERDA:
				intercambiar_auxiliar(pos_f_jugador, pos_c_jugador - 1, d);		
			break;
			case Juego.DERECHA:
				intercambiar_auxiliar(pos_f_jugador, pos_c_jugador + 1, d);		
			break;
		}
	}

	public void mover_jugador_auxiliar(int nf, int nc)
	{		
		if (inBounds(nf,nc))
		{
			entidades[nf][nc].enfocar();
			entidades[pos_f_jugador][pos_c_jugador].desenfocar();
			pos_f_jugador = nf;
			pos_c_jugador = nc;
		}
	}
	
	/**
	 * metodo que se encarga de la cascada de entidades y gelatinas en un punto dado del tablero.
	 * @param f fila que se quiere hacer cascada.
	 * @param c columna que se quiere hacer cascada.
	 */
	private void actualizarTableroH(int f, int c)
	{	
		if(!entidades[f][c].estaDetonada())
		{
			return;
		}
		
		for (int fila = f; fila >0; fila--)
		{			
			entidades[fila][c] = entidades[fila -1][c];
			entidades[fila-1][c].cambiar_posicion(fila,c);
		}
		
		int randomParaTDP1 = random.nextInt(100);
		int numeroAleatorio = random.nextInt(5) + 1;
		
		if(randomParaTDP1 < PROBABILIDAD_TDP1)
		{
			entidades[0][c] = new TDP1(-1,c,numeroAleatorio, this);
			tableroGrafico.asociar_entidad_logica_grafica(entidades[0][c]);
			entidades[0][c].crearCascada();	
		}
		else
		{
			entidades[0][c] = new Caramelo(-1,c,numeroAleatorio, this);
			tableroGrafico.asociar_entidad_logica_grafica(entidades[0][c]);
			entidades[0][c].crearCascada();			
		}
	}
	
	/**
	 * este metodo se encarga de crear una entidad especial en una posicion dada.
	 * @param f fila de la entidad a crear
	 * @param c columna de la entidad a crear
	 * @param col color de la entidad a crear
	 * @param entidadParaCrear tipo de entidad a crear
	 */
	private void crearEntidadEspecial(int f, int c, int col,int entidadParaCrear)
	{	
		switch(entidadParaCrear)
		{
			case CREAR_ENVUELTO:
				entidades[f][c] = new Envuelto(f,c,col, this);
			break;
			case CREAR_RAYADO_HORIZONTAL:
				entidades[f][c] = new RayadoHorizontal(f,c,col, this);
			break;
			case CREAR_RAYADO_VERTICAL:
				entidades[f][c] = new RayadoVertical(f, c, col, this);
			break;
		}
		
		tableroGrafico.asociar_entidad_logica_grafica_vacia(entidades[f][c]);
		EntidadesParaCrear.add(entidades[f][c]);
	}
	
	/**
	 * verifica si existe match en una fiila y columna dada.
	 * @param fila
	 * @param columna
	 * @param considerarIntercambiado si se quiere hacer match solo con la entidad que fue intercambiada.
	 * @return
	 */
	private synchronized int check_match(int fila, int columna, boolean considerarIntercambiado)
	{		
		LinkedList<Entidad> listaCoincidencias = new LinkedList<Entidad>();
		listaCoincidencias.add(entidades[fila][columna]);		

		check_match_rec(null, entidades[fila][columna] , listaCoincidencias);	
		
		int resultado = formas.chequear_Forma(listaCoincidencias, considerarIntercambiado);	
				
		if(resultado != -1)
		{
			//creo nueva lista a eliminar ya que puede estar con entidades del anterior checkeo.
			//EntidadesParaEliminar.clear();
			
			//hubo match y cada caramelo pasara a ser detonado segun corresponda.
			for(Entidad e : listaCoincidencias)
			{
				e.detonar();
			}
						
			//cascada y creacion de especial.
			explotar(listaCoincidencias.peekFirst().get_fila(), listaCoincidencias.peekFirst().get_columna(), resultado);
		}
		return resultado;
	}
	
	/**
	 * llena una lista la cual esta poblada de las entidades que hacen match.
	 * @param anterior entidad anterior sirve para no hacer bucle infinito.
	 * @param actual
	 * @param parametros
	 */
	private void check_match_rec(Entidad anterior, Entidad actual, LinkedList<Entidad> lista)
	{
		int pos_actual_f = actual.get_fila();
		int pos_actual_c = actual.get_columna();
		
		//arriba
		if(inBounds(pos_actual_f - 1,pos_actual_c) && entidades[pos_actual_f - 1][pos_actual_c] != anterior)
		{
			Entidad entidadArriba = entidades[pos_actual_f - 1][pos_actual_c];
			
			if(entidadArriba.machea(actual) && !estaCheckeado(lista, entidadArriba))
			{
				lista.add(entidadArriba);
				
				check_match_rec(actual, entidadArriba, lista);
			}
		}
		
		//abajo
		if(inBounds(pos_actual_f + 1,pos_actual_c) && entidades[pos_actual_f + 1][pos_actual_c] != anterior)
		{
			Entidad entidadAbajo = entidades[pos_actual_f + 1][pos_actual_c];

			if(entidadAbajo.machea(actual) && !estaCheckeado(lista, entidadAbajo))
			{
				lista.add(entidadAbajo);
				
				check_match_rec(actual, entidadAbajo, lista);
			}
		}
		
		//izquierda
		if(inBounds(pos_actual_f,pos_actual_c - 1) && entidades[pos_actual_f][pos_actual_c - 1] != anterior)
		{
			Entidad entidadIzquierda = entidades[pos_actual_f][pos_actual_c - 1];

			if(entidadIzquierda.machea(actual) && !estaCheckeado(lista, entidadIzquierda))
			{
				lista.add(entidadIzquierda);
				
				check_match_rec(actual, entidadIzquierda, lista);
			}
		}

		//derecha
		if(inBounds(pos_actual_f,pos_actual_c + 1) && entidades[pos_actual_f][pos_actual_c + 1] != anterior)
		{
			Entidad entidadDerecha = entidades[pos_actual_f][pos_actual_c + 1];

			if(entidadDerecha.machea(actual) && !estaCheckeado(lista, entidadDerecha))
			{
				lista.add(entidadDerecha);
				
				check_match_rec(actual, entidadDerecha, lista);
			}
		}		
	}
	
	@Override
	public synchronized void ejecutarSiguienteCascada()
	{	
		entidades[pos_f_jugador][pos_c_jugador].desenfocar();
		
		cantidadCascadas++;
		
		boolean exploto = false;
		
		for(int c = 0; c < columnasParaCheckear.length && !exploto && cantidadCascadas == 1; c++)
		{
			for(int f = 0; f < filas && !exploto; f++)
			{
				int resultado = check_match(f, c, false);
				
				exploto = resultado >= 0;
			}
			
			columnasParaCheckear[c] = false;
		}
		
		cantidadCascadas--;
		
		if(cantidadCascadas == 0)
		{
			entidades[pos_f_jugador][pos_c_jugador].enfocar();
		}
	}
	
	private boolean existeDetonableEnIntercambio(int filaActual, int columnaActual, int filaDesplazado, int columnaDesplazado)
	{
		boolean existe = false;
		
		existe = entidades[filaActual][columnaActual].esDetonableEnIntercambio() || entidades[filaDesplazado][columnaDesplazado].esDetonableEnIntercambio();
		
		return existe;
	}
	
	/**
	 * extension de intercambiar() donde se llaman a metodos para verificar si hay match.
	 * @param nf
	 * @param nc
	 * @param dir
	 */
	private void intercambiar_auxiliar(int nf, int nc, int dir)
	{	
		EntidadesParaEliminar.clear();
		
		int filaActual = pos_f_jugador;
		int columnaActual = pos_c_jugador;
		
		if (inBounds(nf, nc))
		{	
			if (entidades[filaActual][columnaActual].es_posible_intercambiar( entidades[nf][nc]))
			{
				boolean explotaEnIntercambio = existeDetonableEnIntercambio(filaActual, columnaActual, nf, nc);
				
				// Anima el posible intercambio de entidades
				aplicar_intercambio(filaActual, columnaActual, nf, nc);
				
				if(explotaEnIntercambio && entidades[filaActual][columnaActual].machea(entidades[nf][nc]))
				{
					EntidadesParaEliminar.clear();
					
					entidades[filaActual][columnaActual].detonar();
					entidades[nf][nc].detonar();
					
					explotar(filaActual, columnaActual, 0);
					
					nivel.notificarMovimiento();
										
					pos_f_jugador = nf;
					pos_c_jugador = nc;
				}
				else
				{
					int resultadoA = check_match(nf, nc, true);				
					int resultadoB = -1;

					if(resultadoA == -1)
					{
						resultadoB = check_match(filaActual, columnaActual, true);	
					}
					
					if(resultadoA == -1 && resultadoB == -1)
					{
						//revierto intercambio
						aplicar_intercambio(nf, nc, filaActual, columnaActual);
					}
					else
					{					
						nivel.notificarMovimiento();
											
						pos_f_jugador = nf;
						pos_c_jugador = nc;
					}
				}				
			}
		}
	}
	
	/**
	 * aplica el intercambio tanto logico como grafico.
	 * @param af fila anterior
	 * @param ac columna anterior
	 * @param nf fila siguiente
	 * @param nc columna siguiente
	 */
	private void aplicar_intercambio(int af, int ac, int nf, int nc) {
		Entidad entidad_aux = entidades[af][ac];
		
		entidades[af][ac].intercambiar(nf, nc);
		entidades[nf][nc].intercambiar(af, ac);
		
		entidades[af][ac] = entidades[nf][nc];
		entidades[nf][nc] = entidad_aux;
		
		pos_f_jugador = nf;
		pos_c_jugador = nc;
		
		tableroGrafico.notificarHistoria();
	}
	
	/**
	 * cheqea si una entidad ya esta considerada para eliminar
	 * @param entidades
	 * @param entidad
	 * @return
	 */
	private boolean estaCheckeado(LinkedList<Entidad> entidades, Entidad entidad)
	{
		return entidades.contains(entidad);
	}
	
	/**
	 * chequea si la posicion pasada por parametro esta adentro de los limites del tablero.
	 * @param nf
	 * @param nc
	 * @return
	 */
	private boolean inBounds(int nf, int nc)
	{
		return ((0 <= nf) && (nf < filas) && (0 <= nc) && (nc < columnas));
	}
	
	/**
	 * este metodo se encarga de llamar a crearEntidadEspecial() y de llamar a actualizarTableroH() con los parametros que sean correctos.
	 * @param nf
	 * @param nc
	 * @param entidadParaCrear
	 */
	private void explotar(int nf, int nc, int entidadParaCrear)
	{
		if(entidadParaCrear > 0 && !entidades[nf][nc].esDetonableEnIntercambio() && !EntidadesParaEliminar.isEmpty())
		{				
			//se crea entidad
			crearEntidadEspecial(nf, nc, EntidadesParaEliminar.peekFirst().get_color(), entidadParaCrear);
			
			//se elimina el primero de la lista ya que existe entidad.		
			EntidadesParaEliminar.removeFirst();
		}
		/*
		for(Entidad e : EntidadesParaEliminar)
		{
			int fila = e.get_fila();
			int columna = e.get_columna();
			
			actualizarTableroH(fila,columna);
		}
		*/
		
		while(!EntidadesParaEliminar.isEmpty())
		{
			Entidad e = EntidadesParaEliminar.removeFirst();
			
			int fila = e.get_fila();
			int columna = e.get_columna();
			
			actualizarTableroH(fila,columna);
		}
		
	}
	
	private boolean existeGlaseadoEn(int fila, int columna)
	{
		boolean existe = false;
		
		for(Glaseado g : listaGlaseados)	
		{
			if(g.get_fila() == fila && g.get_columna() == columna)
			{
				existe = true;
				break;
			}
		}
		
		return existe;
	}
	
	public void detonarGlaseados(int f, int c)
	{
		//arriba
		if(inBounds(f - 1, c) && existeGlaseadoEn(f - 1, c))
		{
			entidades[f - 1][c].detonar();
		}
		
		//abajo
		if(inBounds(f + 1, c) && existeGlaseadoEn(f + 1, c))
		{
			entidades[f + 1][c].detonar();
		}
		
		//izquierda
		if(inBounds(f, c - 1) && existeGlaseadoEn(f, c - 1))
		{
			entidades[f][c - 1].detonar();
		}
		
		//derecha
		if(inBounds(f, c + 1) && existeGlaseadoEn(f, c + 1))
		{
			entidades[f][c + 1].detonar();
		}
	}
			
	@Override
	public void detonarUnidad(Entidad e)
	{		
		EntidadesParaEliminar.add(e);
		
		detonarGeltina(e.get_fila(), e.get_columna());
		detonarGlaseados(e.get_fila(), e.get_columna());
		
		columnasParaCheckear[e.get_columna()] = true;
	}

	@Override
	public void detonarFila(Entidad e)
	{	
		detonarUnidad(e);
		
		for(int i = 0; i < filas; i++)
		{
			if(!entidades[i][e.get_columna()].estaDetonada())
			{
				entidades[i][e.get_columna()].detonar();
			}
		}
		
		columnasParaCheckear[e.get_columna()] = true;
	}

	@Override
	public void detonarColumna(Entidad e)
	{		
		detonarUnidad(e);

		for(int j = 0; j < columnas; j++)
		{
			columnasParaCheckear[j] = true;

			if(! entidades[e.get_fila()][j].estaDetonada())
			{
				entidades[e.get_fila()][j].detonar();
			}
		}
	}

	@Override
	public void detonarAlrededor(Entidad e, int distancia)
	{		
		detonarUnidad(e);

		//checkeo que este dentro del tablero.
		int filaEmpiezo = distancia > e.get_fila() ? 0 : e.get_fila() - distancia;
		int columnaEmpiezo = distancia > e.get_columna() ? 0 : e.get_columna() - distancia;
		int filaFinal = e.get_fila() + distancia >= filas ? filas - 1 : e.get_fila() + distancia;
		int columnaFinal = e.get_columna() + distancia >= columnas ? columnas - 1 : e.get_columna() + distancia;
		
		for(int i = filaEmpiezo; i <= filaFinal; i++)
		{			
			for(int j = columnaEmpiezo; j <= columnaFinal; j++)
			{
				columnasParaCheckear[j] = true;
				
				if(!entidades[i][j].estaDetonada())
				{
					entidades[i][j].detonar();
				}
			}
		}
	}
	
	private void detonarGeltina(int f, int c)
	{		
		gelatinas[f][c].detonar();
	}

	private void detonarGlaseado(Glaseado g)
	{		
		if(!g.estaDetonada())
		{
			EntidadesParaEliminar.add(g);	
			listaGlaseados.remove(g);
						
			detonarGeltina(g.get_fila(), g.get_columna());
			
			columnasParaCheckear[g.get_columna()] = true;
		}
	}

	@Override
	public void explotarTDP2(TDP2 e)
	{
		ListaTDP2.remove(e);
		nivel.notificarExplosionTDP2();
	}

	@Override
	public void seDetono(Caramelo c)
	{
		nivel.seDetono(c);
	}
	
	@Override
	public void seDetono(Envuelto e)
	{
		nivel.seDetono(e);
	}

	@Override
	public void seDetono(Gelatina g)
	{
		//detonarGelatina(g);
		gelatinas[g.get_fila()][g.get_columna()] = new GelatinaDesactivada(g.get_fila(), g.get_columna(), this);
		nivel.seDetono(g);
	}

	@Override
	public void seDetono(TDP1 t)
	{
		nivel.seDetono(t);
	}

	@Override
	public void seDetono(TDP2 t)
	{
		nivel.seDetono(t);
	}

	@Override
	public void seDetono(Glaseado g)
	{
		detonarGlaseado(g);
		nivel.seDetono(g);
	}

	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		nivel.seDetono(r);
	}

	@Override
	public void seDetono(RayadoVertical r)
	{
		nivel.seDetono(r);		
	}

	@Override
	public void mostrarEntidadesCreadas()
	{
		if(!EntidadesParaCrear.isEmpty())
		{
			tableroGrafico.asociar_entidad_logica_grafica(EntidadesParaCrear.poll());
		}
	}


	@Override
	public void pausar() 
	{
		cantidadCascadas = 100;
		
		for(TDP2 t : ListaTDP2)
		{
			t.detenerTemporizador();
		}
	}
	

	@Override
	public void reanudar()
	{
		cantidadCascadas = 0;
		ejecutarSiguienteCascada();
		
		for(TDP2 t : ListaTDP2)
		{
			t.reanudarTemporizador();
		}
	}	
}
