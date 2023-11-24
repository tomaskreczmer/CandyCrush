package Logica;

import java.util.*;
import Entidades.*;
import GUI.*;
import Input.InputJuego;

public class Tablero implements TableroDetonable, TableroInteraccionable, ObjetoPausable
{	
	private Nivel nivel;
	private Formas formas;
	private TableroGrafico tableroGrafico;
	
	private boolean[] columnasParaCheckear; 
	
	private LinkedList<TDP2> listaTDP2;
	private LinkedList<Glaseado> listaGlaseados;
	private LinkedList<Entidad> entidadesParaEliminar;
	private LinkedList<Modificador> listaModificadores;
	private LinkedList<Potenciador> listaPotenciadores;

	
	private Entidad [][] entidades;
	
	private Entidad entidadIntercambiada;
	private Entidad entidadDesplazada;
	
	private enum Estado {Estable, Inestable, Intercambio, Detonacion, Cascada};
	private Estado estadoActual;	

	//probabiilidad medido en porcentaje
	private int PROBABILIDAD_TDP1 = 5;

	private int filas;
	private int columnas;	
	
	private boolean tableroPausado = false;
	
	private int filaSeleccionada;
	private int columnaSeleccionada;
	
	public Tablero(int nivel)
	{
		filas = 0;
		columnas = 0;
		
		formas = new Formas();
		
		InputJuego.getInstance().setTableroInteraccionable(this);
		Pausador.agregarObjeto(this);
		Formas.cargarReglasDeNivel(nivel);
		
		entidadesParaEliminar = new LinkedList<Entidad>();
		listaPotenciadores = new LinkedList<Potenciador>();
		listaModificadores = new LinkedList<Modificador>();
		listaGlaseados = new LinkedList<Glaseado>();
		listaTDP2 = new LinkedList<TDP2>();		
		
		estadoActual = Estado.Estable;
	}		

	public void establecerTamañoTablero(int cantidadFilas, int cantidadColumnas)
	{
		filas = cantidadFilas;
		columnas = cantidadColumnas;
		
		entidades = new Entidad[cantidadFilas][cantidadColumnas];
		columnasParaCheckear = new boolean[cantidadColumnas];
	}
	
	private boolean estaDentroDelTablero(int fila, int columna)
	{
		return ((0 <= fila) && (fila < filas) && (0 <= columna) && (columna < columnas));
	}
	
	//------------------------------------------------------Ejecuciones y cambios de estado------------------------------------------------------//
	
	@Override
	public void notificarAnimacionesTerminadas() 
	{
		switch(estadoActual)
		{
			case Cascada: caerEntidades(); break;
			case Detonacion: ejecutarCreacionDeEspeciales(); break;
			case Estable: InputJuego.getInstance().desbloquearInput(); break;
			case Intercambio: detonarIntercambio(); break;
			case Inestable: ejecutarSiguienteCascada(); break;
		}
	}
	
	private void caerEntidadesArribaDe(int fila, int columna)
	{		
		for (int f = fila; f >0; f--)
		{			
			entidades[f][columna] = entidades[f - 1][columna];
			entidades[f - 1][columna].cambiarPosicionLogica(f,columna);
		}
		
		for (int f = fila; f >= 0; f--)
		{			
			entidades[f][columna].getEntGrafica().notificarse_cambio_posicion();
		}
		
		generarEntidadEnCaida(columna);
	}
	
	private void generarEntidadEnCaida(int columna)
	{
		Random random = new Random();
		int randomParaTDP1 = random.nextInt(100);
		
		if(randomParaTDP1 < PROBABILIDAD_TDP1)
		{
			entidades[0][columna] = new TDP1(-1,columna,Constantes.generarColorAleatorio(), this);
			tableroGrafico.asociar_entidad_logica_grafica(entidades[0][columna]);
			entidades[0][columna].crearCascada();	
		}
		else
		{
			entidades[0][columna] = new Caramelo(-1,columna,Constantes.generarColorAleatorio(), this);
			tableroGrafico.asociar_entidad_logica_grafica(entidades[0][columna]);
			entidades[0][columna].crearCascada();			
		}
	}	
	
	private void ejecutarIntercambioFallido()
	{
		estadoActual = Estado.Estable;
		intercambioLogicoGrafico(entidadDesplazada.getFila(), entidadDesplazada.getColumna(), entidadIntercambiada.getFila(), entidadIntercambiada.getColumna());
		entidades[filaSeleccionada][columnaSeleccionada].enfocar();
	}
	
	private void detonarIntercambio()
	{
		boolean explotaEnIntercambio = detonaEnIntercambio();
		
		if(explotaEnIntercambio)
		{
			entidadesParaEliminar.clear();
			nivel.notificarMovimiento();

			entidadIntercambiada.detonar();
			entidadDesplazada.detonar();
			
			estadoActual = Estado.Detonacion;
		}
		else
		{
			boolean matchEnIntercambiado = ejecutarMatch(entidadIntercambiada.getFila(), entidadIntercambiada.getColumna(), true);				
			boolean matchEnDesplazado = false;

			if(!matchEnIntercambiado)
			{
				matchEnDesplazado = ejecutarMatch(entidadDesplazada.getFila(), entidadDesplazada.getColumna(), true);	
				
				if(matchEnDesplazado)
				{
					filaSeleccionada = entidadIntercambiada.getFila();
					columnaSeleccionada = entidadIntercambiada.getColumna();
				}
			}
			
			if(!matchEnIntercambiado && !matchEnDesplazado)
			{
				ejecutarIntercambioFallido();
			}
			else
			{					
				nivel.notificarMovimiento();
			}
		}
	}
	
	public void agregarEntidadDeMatch(Potenciador entidad)
	{
		agregarEntidad(entidad);
		tableroGrafico.asociar_entidad_logica_grafica(entidad);
	}

	private synchronized boolean ejecutarMatch(int fila, int columna, boolean considerarIntercambiado)
	{		
		formas.prepararParaSiguienteMatch();		
		formas.agregarEntidad(entidades[fila][columna]);		

		recorrerTablero(null, entidades[fila][columna] , formas);	
		
		boolean hayMatch = formas.hayMatch(considerarIntercambiado);		
		if(hayMatch)
		{			
			estadoActual = Estado.Detonacion;
			
			for(Entidad e : formas.getListaEntidadesReducida())
			{
				e.detonar();
			}	
			
			if(formas.seCreaEspecial())
			{
				entidadesParaEliminar.removeFirst();
			}			
		}

		return hayMatch;
	}
	
	private void recorrerTablero(Entidad anterior, Entidad actual, Formas formas)
	{
		int pos_actual_f = actual.getFila();
		int pos_actual_c = actual.getColumna();
		
		//arriba
		if(estaDentroDelTablero(pos_actual_f - 1,pos_actual_c) && entidades[pos_actual_f - 1][pos_actual_c] != anterior)
		{
			Entidad entidadArriba = entidades[pos_actual_f - 1][pos_actual_c];
			
			if(entidadArriba.machea(actual) && !formas.entidadEstaConsiderada(entidadArriba))
			{
				formas.agregarEntidad(entidadArriba);
				
				recorrerTablero(actual, entidadArriba, formas);
			}
		}
		
		//abajo
		if(estaDentroDelTablero(pos_actual_f + 1,pos_actual_c) && entidades[pos_actual_f + 1][pos_actual_c] != anterior)
		{
			Entidad entidadAbajo = entidades[pos_actual_f + 1][pos_actual_c];

			if(entidadAbajo.machea(actual) && !formas.entidadEstaConsiderada(entidadAbajo))
			{
				formas.agregarEntidad(entidadAbajo);
				
				recorrerTablero(actual, entidadAbajo, formas);
			}
		}
		
		//izquierda
		if(estaDentroDelTablero(pos_actual_f,pos_actual_c - 1) && entidades[pos_actual_f][pos_actual_c - 1] != anterior)
		{
			Entidad entidadIzquierda = entidades[pos_actual_f][pos_actual_c - 1];

			if(entidadIzquierda.machea(actual) && !formas.entidadEstaConsiderada(entidadIzquierda))
			{
				formas.agregarEntidad(entidadIzquierda);
				
				recorrerTablero(actual, entidadIzquierda, formas);
			}
		}

		//derecha
		if(estaDentroDelTablero(pos_actual_f,pos_actual_c + 1) && entidades[pos_actual_f][pos_actual_c + 1] != anterior)
		{
			Entidad entidadDerecha = entidades[pos_actual_f][pos_actual_c + 1];

			if(entidadDerecha.machea(actual) && !formas.entidadEstaConsiderada(entidadDerecha))
			{
				formas.agregarEntidad(entidadDerecha);
				
				recorrerTablero(actual, entidadDerecha, formas);
			}
		}		
	}
	
	@Override
	public synchronized void ejecutarSiguienteCascada()
	{	
		entidades[filaSeleccionada][columnaSeleccionada].desenfocar();
				
		boolean exploto = false;
		
		for(int columna = 0; columna < columnasParaCheckear.length && !exploto && !tableroPausado; columna++)
		{
			for(int fila = 0; fila < filas && !exploto; fila++)
			{				
				exploto = ejecutarMatch(fila, columna, false);
			}
			
			columnasParaCheckear[columna] = false;
		}	
		
		if(!exploto)
		{			
			nivel.notificarTableroEstable();
			entidades[filaSeleccionada][columnaSeleccionada].enfocar();
			estadoActual = Estado.Estable;
			InputJuego.getInstance().desbloquearInput();
		}
	}
	
	/*
	 * consulta si ocurre la detonacion.
	 */
	private boolean detonaEnIntercambio()
	{
		return existeDetonableEnIntercambio() && entidadIntercambiada.machea(entidadDesplazada) || potenciadoresIntercambiados();
	}
	
	/*
	 * consulta si es posible la detonacion.
	 */
	private boolean existeDetonableEnIntercambio()
	{
		return entidadIntercambiada.esDetonableEnIntercambio() || entidadDesplazada.esDetonableEnIntercambio();
	}
	
	private boolean potenciadoresIntercambiados()
	{
		return listaPotenciadores.contains(entidadDesplazada) && listaPotenciadores.contains(entidadIntercambiada);
	}
	
	private void ejecutarIntercambio(int nuevaFila, int nuevaColumna)
	{		
		if (estaDentroDelTablero(nuevaFila, nuevaColumna))
		{	
			if (entidades[filaSeleccionada][columnaSeleccionada].es_posible_intercambiar(entidades[nuevaFila][nuevaColumna]))
			{		
				InputJuego.getInstance().bloquearInput();
				entidades[filaSeleccionada][columnaSeleccionada].desenfocar();
				estadoActual = Estado.Intercambio;
				intercambioLogicoGrafico(filaSeleccionada, columnaSeleccionada, nuevaFila, nuevaColumna);				
			}
		}
	}
	
	private void intercambioLogicoGrafico(int filaActual, int columnaActual, int nuevaFila, int nuevaColumna) 
	{
		Entidad entidadAuxiliar = entidades[filaActual][columnaActual];
		
		entidades[filaActual][columnaActual].intercambiar(nuevaFila, nuevaColumna);
		entidades[nuevaFila][nuevaColumna].intercambiar(filaActual, columnaActual);
		
		entidades[filaActual][columnaActual] = entidades[nuevaFila][nuevaColumna];
		entidades[nuevaFila][nuevaColumna] = entidadAuxiliar;
		
		entidadIntercambiada = entidades[nuevaFila][nuevaColumna];
		entidadDesplazada = entidades[filaActual][columnaActual];
		
		tableroGrafico.notificarHistoria();
	}
	
	private void caerEntidades()
	{		
		while(!entidadesParaEliminar.isEmpty())
		{
			Entidad entidad = entidadesParaEliminar.removeFirst();
			
			int fila = entidad.getFila();
			int columna = entidad.getColumna();
			
			caerEntidadesArribaDe(fila,columna);
		}		
		
		estadoActual = Estado.Inestable;
	}
	
	private void ejecutarCreacionDeEspeciales()
	{
		estadoActual = Estado.Cascada;
		
		if(formas.seCreaEspecial())
			formas.generarEntidadEspecial(this);

		caerEntidades();		
	}
	
	//-----------------------------------------------------------TableroInteraccionable-----------------------------------------------------------//

	public void enfocarPosicion(int fila, int columna)
	{
		if (estaDentroDelTablero(fila,columna))
		{
			entidades[fila][columna].enfocar();
			entidades[filaSeleccionada][columnaSeleccionada].desenfocar();
			
			filaSeleccionada = fila;
			columnaSeleccionada = columna;
		}
	}
	
	@Override
	public void moverPosicionEnfocada(Constantes.Direccion d)
	{		
		switch(d) 
		{
			case ABAJO: enfocarPosicion(filaSeleccionada + 1, columnaSeleccionada);	break;
			case ARRIBA: enfocarPosicion(filaSeleccionada - 1, columnaSeleccionada); break;
			case IZQUIERDA: enfocarPosicion(filaSeleccionada, columnaSeleccionada - 1);	break;
			case DERECHA: enfocarPosicion(filaSeleccionada, columnaSeleccionada + 1); break;
		}
	}
	
	@Override
	public void intercambiar(Constantes.Direccion d) 
	{
		switch(d) 
		{
			case ABAJO: ejecutarIntercambio(filaSeleccionada + 1, columnaSeleccionada); break;
			case ARRIBA: ejecutarIntercambio(filaSeleccionada - 1, columnaSeleccionada); break;
			case IZQUIERDA: ejecutarIntercambio(filaSeleccionada, columnaSeleccionada - 1); break;
			case DERECHA: ejecutarIntercambio(filaSeleccionada, columnaSeleccionada + 1);	break;
		}
	}

	//-----------------------------------------------------------TableroDetonable-----------------------------------------------------------//
	
	private <E extends Entidad> void detonarAlrededor(LinkedList<E> lista, int fila, int columna)
	{
		//arriba
		if(estaDentroDelTablero(fila - 1, columna) && existeEntidadEnlista(lista, fila - 1, columna))
		{
			entidades[fila - 1][columna].detonar();
		}
		
		//abajo
		if(estaDentroDelTablero(fila + 1, columna) && existeEntidadEnlista(lista, fila + 1, columna))
		{
			entidades[fila + 1][columna].detonar();
		}
		
		//izquierda
		if(estaDentroDelTablero(fila, columna - 1) && existeEntidadEnlista(lista, fila, columna - 1))
		{
			entidades[fila][columna - 1].detonar();
		}
		
		//derecha
		if(estaDentroDelTablero(fila, columna + 1) && existeEntidadEnlista(lista, fila, columna + 1))
		{
			entidades[fila][columna + 1].detonar();
		}
	}
	
	private <E extends Entidad> boolean existeEntidadEnlista(LinkedList<E> lista, int fila, int columna)
	{
		boolean existe = false;
		
		for(E entidad : lista)	
		{
			if(entidad.getFila() == fila && entidad.getColumna() == columna)
			{
				existe = true;
				break;
			}
		}
		
		return existe;
	}
	
	@Override
	public void detonarUnidad(Entidad entidad)
	{		
		if(!entidadesParaEliminar.contains(entidad))
			entidadesParaEliminar.add(entidad);
		
		detonarGeltina(entidad.getFila(), entidad.getColumna());
		detonarAlrededor(listaTDP2, entidad.getFila(), entidad.getColumna());
		detonarAlrededor(listaGlaseados, entidad.getFila(), entidad.getColumna());		
		columnasParaCheckear[entidad.getColumna()] = true;
	}

	@Override
	public void detonarFila(Entidad entidad)
	{	
		detonarUnidad(entidad);
		
		for(int fila = 0; fila < filas; fila++)
		{
			if(!entidades[fila][entidad.getColumna()].estaDetonada())
			{
				entidades[fila][entidad.getColumna()].detonar();
			}
		}
		
		columnasParaCheckear[entidad.getColumna()] = true;
	}

	@Override
	public void detonarColumna(Entidad entidad)
	{		
		detonarUnidad(entidad);

		for(int columna = 0; columna < columnas; columna++)
		{
			columnasParaCheckear[columna] = true;

			if(! entidades[entidad.getFila()][columna].estaDetonada())
			{
				entidades[entidad.getFila()][columna].detonar();
			}
		}
	}

	@Override
	public void detonarAlrededor(Entidad entidad, int distancia)
	{		
		detonarUnidad(entidad);

		//checkeo que este dentro del tablero.
		int filaEmpiezo = distancia > entidad.getFila() ? 0 : entidad.getFila() - distancia;
		int columnaEmpiezo = distancia > entidad.getColumna() ? 0 : entidad.getColumna() - distancia;
		int filaFinal = entidad.getFila() + distancia >= filas ? filas - 1 : entidad.getFila() + distancia;
		int columnaFinal = entidad.getColumna() + distancia >= columnas ? columnas - 1 : entidad.getColumna() + distancia;
		
		for(int fila = filaEmpiezo; fila <= filaFinal; fila++)
		{			
			for(int columna = columnaEmpiezo; columna <= columnaFinal; columna++)
			{
				columnasParaCheckear[columna] = true;
				
				if(!entidades[fila][columna].estaDetonada())
				{
					entidades[fila][columna].detonar();
				}
			}
		}
	}
	
	private boolean existeModificadorEn(int fila, int columna)
	{
		boolean existe = false;
		
		for(Modificador modificador : listaModificadores)	
		{
			if(modificador.getFila() == fila && modificador.getColumna() == columna)
			{
				existe = true;
				break;
			}
		}
		
		return existe;
	}
	
	private void detonarGeltina(int fila, int columna)
	{		
		if(existeModificadorEn(fila, columna))
		{
			detonarModificadorEn(fila,columna);
		}
	}
	
	private void detonarModificadorEn(int fila, int columna)
	{
		for(Modificador modificador : listaModificadores)	
		{
			if(modificador.getFila() == fila && modificador.getColumna() == columna)
			{
				modificador.detonar();
				break;
			}
		}
	}

	private void detonarGlaseado(Glaseado glaseado)
	{		
		if(!glaseado.estaDetonada())
		{
			entidadesParaEliminar.add(glaseado);	
			listaGlaseados.remove(glaseado);
						
			detonarGeltina(glaseado.getFila(), glaseado.getColumna());
			
			columnasParaCheckear[glaseado.getColumna()] = true;
		}
	}

	@Override
	public void explotarTDP2(TDP2 e)
	{
		listaTDP2.remove(e);
		nivel.notificarExplosionTDP2();
	}
	
	//-----------------------------------------------------------ObservadorDeDetonacion-----------------------------------------------------------//

	@Override
	public void seDetono(Caramelo c)
	{
		nivel.seDetono(c);
	}
	
	@Override
	public void seDetono(Envuelto e)
	{
		nivel.seDetono(e);
		listaPotenciadores.remove(e);
	}

	@Override
	public void seDetono(Gelatina g)
	{
		nivel.seDetono(g);
	}

	@Override
	public void seDetono(TDP1 t)
	{
		nivel.seDetono(t);
		listaPotenciadores.remove(t);
	}

	@Override
	public void seDetono(TDP2 t)
	{
		listaTDP2.remove(t);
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
		listaPotenciadores.remove(r);
	}

	@Override
	public void seDetono(RayadoVertical r)
	{
		nivel.seDetono(r);
		listaPotenciadores.remove(r);
	}

	//---------------------------------------------------------------ObjetoPausable---------------------------------------------------------------//
	
	@Override
	public void pausar() 
	{
		tableroPausado = true;
		pausarTemporizadores();
	}
	
	public void pausarTemporizadores()
	{
		for(TDP2 t : listaTDP2)
		{
			t.detenerTemporizador();
		}
	}	

	@Override
	public void reanudar()
	{
		tableroPausado = false;
		notificarAnimacionesTerminadas();
		for(TDP2 t : listaTDP2)
		{
			t.reanudarTemporizador();
		}
	}

	//------------------------------------------------------------------GETTERS------------------------------------------------------------------//
	
	public LinkedList<Modificador> getListaModificadores()
	{
		return listaModificadores;
	}
	
	public int getCantidadFilas() 
	{
		return filas;
	}
	
	public int getCantidadColumnas() 
	{
		return columnas;
	}
	
	public Entidad getEntidadEn(int f, int c)
	{
		return entidades[f][c];
	}
	
	public LinkedList<TDP2> getListaTDP2()
	{
		return listaTDP2;
	}
	
	//------------------------------------------------------------------SETTERS------------------------------------------------------------------//

	public void setTableroGrafico(TableroGrafico t)
	{
		tableroGrafico = t;
	}
	
	public void setNivel(Nivel n)
	{
		nivel = n;
	}
	
	public void setProbabilidadTDP1(int probabilidad)
	{
		PROBABILIDAD_TDP1 = probabilidad;
	}
	
	//-------------------------------------------------------------agregarEntidad()-------------------------------------------------------------//
	
	public void agregarEntidad(TDP2 t)
	{
		agregarEntidad((Entidad) t);
		listaTDP2.add(t);
	}	
	
	public void agregarEntidad(Gelatina g)
	{
		agregarEntidad((Entidad) g);
		listaModificadores.add(g);
	}
	
	public void agregarEntidad(Entidad e) 
	{
		entidades[e.getFila()][e.getColumna()] = e;
	}
	
	public void agregarEntidad(Potenciador e) 
	{
		agregarEntidad((Entidad) e);
		listaPotenciadores.add(e);
	}
	
	public void agregarEntidad(Glaseado g)
	{
		agregarEntidad((Entidad) g);
		listaGlaseados.add(g);
	}
}