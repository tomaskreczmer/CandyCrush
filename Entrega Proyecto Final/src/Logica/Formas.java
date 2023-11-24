package Logica;

import java.io.File;
import java.io.FileNotFoundException;

import java.util.LinkedList;
import java.util.Scanner;

import Entidades.Entidad;
import Entidades.Envuelto;
import Entidades.Potenciador;
import Entidades.RayadoHorizontal;
import Entidades.RayadoVertical;
import Logica.Constantes.CrearEntidad;

public class Formas
{
	//variable de debug
	public static boolean PRINT_MATCH = false;
	
	private static class Par
	{
		int fila;
		int columna;
		
		public Par(int fila, int columna)
		{
			this.fila = fila;
			this.columna = columna;
		}
		
		public Par()
		{
			fila = 0;
			columna = 0;
		}
		
		public String toString()
		{
			String a = "("+fila+", "+columna+")";
			return a;
		}
		
		public boolean equals(Par p)
		{
			return (fila == p.getFila()) && (columna == p.getColumna());
		}
		
		public Par clone()
		{
			return new Par(fila, columna);
		}
		
		public int getFila() 
		{
			return fila;
		}
		
		public void setFila(int fila) 
		{
			this.fila = fila;
		}
		
		public int getColumna()
		{
			return columna;
		}
		
		public void setColumna(int columna) 
		{
			this.columna = columna;
		}
	}
	
	private static class Forma
	{
		private CrearEntidad entidadQueCrea;
		private LinkedList<Par> Forma;

		public Forma(LinkedList<Par> forma, CrearEntidad c)
		{
			entidadQueCrea = c;
			Forma = forma;
		}

		public CrearEntidad getEntidadQueCrea()
		{
			return entidadQueCrea;
		}

		public LinkedList<Par> getForma()
		{
			return Forma;
		}
	}

	private static LinkedList<Forma> reglasActuales;
	
	private LinkedList<Entidad> listaEntidadesActuales;
	private LinkedList<Entidad> listaEntidadesReducida;
	
	private CrearEntidad resultado;
	
	private boolean seConsideroDesplazado;
	
	public Formas()
	{
		listaEntidadesActuales = new LinkedList<Entidad>();
		listaEntidadesReducida = new LinkedList<Entidad>();
		resultado = CrearEntidad.UNDEFINED;
	}
	
	public void prepararParaSiguienteMatch()
	{
		listaEntidadesActuales.clear();
		listaEntidadesReducida.clear();
		resultado = CrearEntidad.UNDEFINED;
	}
	
	public void agregarEntidad(Entidad entidad)
	{
		listaEntidadesActuales.add(entidad);
	}
	
	public boolean hayMatch(boolean considerarDesplazado)
	{
		return calcularFormaReducida(considerarDesplazado);
	}
	
	public LinkedList<Entidad> getListaEntidadesReducida()
	{
		return listaEntidadesReducida;
	}
	
	public boolean seCreaEspecial()
	{
		return resultado != CrearEntidad.NO_CREAR && resultado != CrearEntidad.UNDEFINED;
	}
	
	public boolean entidadEstaConsiderada(Entidad entidad)
	{
		return listaEntidadesActuales.contains(entidad);
	}
	
	@SuppressWarnings("incomplete-switch")
	public void generarEntidadEspecial(Tablero tablero)
	{
		Potenciador entidadCreada = null;
				
		int fila;
		int columna;
		Constantes.Color color;
		
		if(seConsideroDesplazado)
		{
			fila = listaEntidadesActuales.peekFirst().getFila();
			columna = listaEntidadesActuales.peekFirst().getColumna();
			color = listaEntidadesActuales.peekFirst().get_color();
		}
		else
		{
			fila = listaEntidadesReducida.peekFirst().getFila();
			columna = listaEntidadesReducida.peekFirst().getColumna();
			color = listaEntidadesReducida.peekFirst().get_color();
		}
		
		switch(resultado)
		{
			case CREAR_ENVUELTO: entidadCreada = new Envuelto(fila,columna,color, tablero); break;
			case CREAR_RAYADO_HORIZONTAL: entidadCreada = new RayadoHorizontal(fila,columna,color, tablero); break;
			case CREAR_RAYADO_VERTICAL: entidadCreada = new RayadoVertical(fila, columna, color, tablero); break;			
		}
				
		if(entidadCreada != null)
			tablero.agregarEntidadDeMatch(entidadCreada);
	}
	
	private boolean calcularFormaReducida(boolean considerarDesplazado)
	{
		LinkedList<Par> listaPares = crearListaDePares(listaEntidadesActuales);
		
		for(Forma forma : reglasActuales)
		{			
			if(listaPares.size() >= forma.getForma().size() && resultado == CrearEntidad.UNDEFINED)
			{
				Par desplazado = existeSubconjunto(listaPares, forma.getForma(), considerarDesplazado, listaEntidadesActuales);
				if(desplazado != null)
				{
					if(PRINT_MATCH)
					{
						System.out.println("falta definir comportamiento de debug-- creacion en: ("+listaEntidadesActuales.getFirst().getFila()+","+listaEntidadesActuales.getFirst().getColumna()+")");
					}
					Subdividir(forma.getForma(), listaPares, desplazado);
					resultado = forma.getEntidadQueCrea();
					break;
				}
			}
		}
		
		if(existeEntidadesDetonablesEnIntercambio(listaEntidadesActuales) && resultado != CrearEntidad.UNDEFINED)
		{
			resultado = CrearEntidad.NO_CREAR;
		}
				
		return resultado != CrearEntidad.UNDEFINED;
	}
	
	private boolean existeEntidadesDetonablesEnIntercambio(LinkedList<Entidad> lista)
	{
		boolean existe = false;
		
		for(Entidad e : lista)
		{
			if(e.esDetonableEnIntercambio())
			{
				existe = true;
				break;
			}
		}
		
		return existe;
	}
		
	private void Subdividir(LinkedList<Par> forma, LinkedList<Par> lista, Par offset)
	{
		int filaMenor = filaMenor(listaEntidadesActuales);
		int columnaMenor = columnaMenor(listaEntidadesActuales);
				
		for(Entidad e : listaEntidadesActuales)
		{
			Par parEntidadReducido = new Par(e.getFila() - filaMenor - offset.getFila(), e.getColumna() - columnaMenor - offset.getColumna());
			
			if(contienePar(forma, parEntidadReducido))
			{
				listaEntidadesReducida.add(e);
			}
		}
	}
	
	private int filaMenor(LinkedList<Entidad> entidades)
	{
		int menor = entidades.getFirst().getFila();
		
		for(Entidad e : entidades)
		{
			if(menor > e.getFila())
			{
				menor = e.getFila();
			}
		}
		
		return menor;
	}
	
	private int columnaMenor(LinkedList<Entidad> entidades)
	{
		int menor = entidades.getFirst().getColumna();
		
		for(Entidad e : entidades)
		{
			if(menor > e.getColumna())
			{
				menor = e.getColumna();
			}
		}
		
		return menor;
	}
	
	private Par existeSubconjunto(LinkedList<Par> lista, LinkedList<Par> forma, boolean considerarDesplazado, LinkedList<Entidad> entidades)
	{		
		Par desplazado = null;
		boolean esSubconjunto = false;
		
		int listaFila = filaMayor(lista);
		int listaColumna = columnaMayor(lista);
		int formaFila = filaMayor(forma);
		int formaColumna = columnaMayor(forma);
		
		int desplazamientoFila = listaFila - formaFila;
		int desplazamientoColumna = listaColumna - formaColumna;
						
		for(int offsetF = 0; offsetF <= desplazamientoFila && !esSubconjunto; offsetF++)
		{
			for(int offsetC = 0; offsetC <= desplazamientoColumna && !esSubconjunto; offsetC++)
			{
				LinkedList<Par> listaDesplazada = dezplazarLista(lista, offsetF, offsetC);
				
				esSubconjunto = esSubconjunto(listaDesplazada, forma);
								
				if(considerarDesplazado && esSubconjunto)
				{
					Par primero = new Par(entidades.getFirst().getFila(), entidades.getFirst().getColumna());
					Par reducido = new Par(primero.getFila() - filaMenor(entidades) - offsetF, primero.getColumna() - columnaMenor(entidades) - offsetC);
					
					esSubconjunto = contienePar(forma, reducido);
				}
				
				if(esSubconjunto)
				{
					desplazado = new Par(offsetF, offsetC);
				}
			}
		}
		
		return desplazado;
	}
	
	private boolean esSubconjunto(LinkedList<Par> lista, LinkedList<Par> forma)
	{
		boolean esSubconjunto = true;
		
		if(lista.size() < forma.size())
		{
			esSubconjunto = false;
		}
		else
		{
			for(Par p : forma)
			{
				if(!contienePar(lista, p))
				{
					esSubconjunto = false;
					break;
				}
			}
		}
		
		return esSubconjunto;
	}
	
	private LinkedList<Par> dezplazarLista(LinkedList<Par> lista, int offsetF, int offsetC)
	{
		LinkedList<Par> listaDesplazada = new LinkedList<Par>();
		LinkedList<Par> aEliminar = new LinkedList<Par>();
		
		clonarLista(lista, listaDesplazada);
		
		for(Par p : listaDesplazada)
		{
			p.setFila(p.getFila() - offsetF);
			p.setColumna(p.getColumna() - offsetC);
			
			if(p.getFila() < 0 || p.getColumna() < 0)
			{
				aEliminar.add(p);
			}
		}		
		
		for(Par p : aEliminar)
		{
			listaDesplazada.remove(p);
		}
		
		return listaDesplazada;
	}
	
	private void clonarLista(LinkedList<Par> origen, LinkedList<Par> destino)
	{
		for(Par p : origen)
		{
			destino.add(p.clone());
		}
	}
	
	private int columnaMayor(LinkedList<Par> lista)
	{
		int mayor = 0;
		
		for(Par p : lista)
		{
			if(p.getColumna() > mayor)
			{
				mayor = p.getColumna();
			}
		}
		
		return mayor;
	}
	
	private int filaMayor(LinkedList<Par> lista)
	{
		int mayor = 0;
		
		for(Par p : lista)
		{
			if(p.getFila() > mayor)
			{
				mayor = p.getFila();
			}
		}
		
		return mayor;
	}
	
	private boolean contienePar(LinkedList<Par> lista, Par par)
	{
		boolean esta = false;
		
		for(Par p : lista)
		{
			if(p.equals(par))
			{
				esta = true;
				break;
			}
		}
		
		return esta;
	}

	private LinkedList<Par> crearListaDePares(LinkedList<Entidad> entidades)
	{
		Par[] arreglo = new Par[entidades.size()];
		
		//inicializo arreglo.
		for(int i = 0; i < entidades.size(); i++)
		{
			arreglo[i] = new Par();
		}
		
		//pasar lista de entidades a arreglo de pares.
		int offset = 0;
		for(Entidad e : entidades)
		{
			arreglo[offset].setFila(e.getFila());
			arreglo[offset].setColumna(e.getColumna());
			offset++;
		}
		
		//normalizar hacia cero la fila
		int menor = arreglo[0].getFila();
		for(int i = 0; i < arreglo.length; i++)
		{
			if(arreglo[i].getFila() < menor)
			{
				menor = arreglo[i].getFila();
			}
		}
		
		for(int i = 0; i < arreglo.length; i++)
		{
			arreglo[i].setFila(arreglo[i].getFila() - menor);
		}
		
		//normalizar hacia cero la columna.
		menor = arreglo[0].getColumna();
		for(int i = 0; i < arreglo.length; i++)
		{
			if(arreglo[i].getColumna() < menor)
			{
				menor = arreglo[i].getColumna();
			}
		}
		
		for(int i = 0; i < arreglo.length; i++)
		{
			arreglo[i].setColumna(arreglo[i].getColumna() - menor);
		}		
		
		//pasar arreglo a lista de pares.
		LinkedList<Par> pares = new LinkedList<Par>();
		
		for(int i = 0; i < arreglo.length; i++)
		{
			pares.add(arreglo[i]);
		}		
		
		return pares;
	}
	
	public static void cargarReglasDeNivel(int nivel)
	{
		try
		{
			File file = new File("src/TXT/Formas/" + nivel + ".txt");
			Scanner scanner = new Scanner(file);	
			reglasActuales = new LinkedList<Forma>();
			
			generarLista(scanner, reglasActuales);
			
			scanner.close();
		}
		catch (FileNotFoundException e)
		{
			System.out.println("No se encontro el archivo: " + "src/Formas/" + nivel + ".txt");
			e.printStackTrace();
		}
	}
	
	private static void generarLista(Scanner scanner, LinkedList<Forma> listaFormas)
	{
		//se puede emprolijar este metodo.
		String etiqueta = "//FORMAS";
		String leido = "";
		scanner.useDelimiter(etiqueta);
		
		//salta comentarios arriba de la etiqueta.
		while(leido.compareTo(etiqueta) != 0)
		{			
			leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
		}
		
		leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
		
		while(leido.compareTo(etiqueta) != 0)
		{
			leido =  leido.replaceAll("(\n|\r|[^0-9,=])", "").trim();
			
			int tipoCreacion = 0;
			String Snumero = "";
			int i = 0;
			
			//leo primer digito el cual el tipo de creacion.
			while(i < leido.length() && esNumero(leido.charAt(i)))
			{
				Snumero += leido.charAt(i);
				
				i++;
			}
			
			i++;
			tipoCreacion = Integer.parseInt(Snumero);
			Formas.Forma forma = new Formas.Forma(new LinkedList<Par>(), Constantes.codificaUn(tipoCreacion));
			Snumero = "";
			
			while(i < leido.length())
			{
				int fila;
				int columna;
				
				while(i < leido.length() && esNumero(leido.charAt(i)))
				{
					Snumero += leido.charAt(i);
					
					i++;
				}
				
				
				fila = Integer.parseInt(Snumero);
				i++;
				Snumero = "";
				
				while(i < leido.length() && esNumero(leido.charAt(i)))
				{
					Snumero += leido.charAt(i);
					
					i++;
				}
				

				columna = Integer.parseInt(Snumero);
				i++;
				Snumero = "";
				
				forma.getForma().add(new Par(fila, columna));
			}
			
			listaFormas.add(forma);

			leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
		}		
	}
	
	private static boolean esNumero(char c)
	{
		return Character.isDigit(c);
	}
}
