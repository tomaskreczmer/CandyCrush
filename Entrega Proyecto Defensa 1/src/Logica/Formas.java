package Logica;

import java.io.File;
import java.io.FileNotFoundException;

import java.util.LinkedList;
import java.util.Scanner;

import Entidades.Entidad;
import TDA.TDADiccionario.*;

/**
 * Clase responsable de verificar si existe un match en una lista de entidades.
 * Las formas que van a ser verificadas se codifican en un txt.
 * 
 */
public class Formas
{
	//variable de debug
	public static boolean PRINT_MATCH = false;
	
	private class Par
	{
		int fila;
		int columna;
		
		public Par(int F, int C)
		{
			fila = F;
			columna = C;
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
			return (fila == p.get_fila()) && (columna == p.get_columna());
		}
		
		public Par clone()
		{
			return new Par(fila, columna);
		}
		
		public int get_fila() {
			return fila;
		}
		public void setFila(int fila) {
			this.fila = fila;
		}
		public int get_columna() {
			return columna;
		}
		public void setColumna(int columna) {
			this.columna = columna;
		}
	}
	
	private class Forma
	{
		private int EntidadCreada;
		private LinkedList<Par> Forma;

		public Forma(LinkedList<Par> forma, int c)
		{
			EntidadCreada = c;
			Forma = forma;
		}

		public int getEntidadCreada()
		{
			return EntidadCreada;
		}

		public LinkedList<Par> getForma()
		{
			return Forma;
		}
	}

	private LinkedList<Forma> reglasActuales;
	
	public Formas(int nivel)
	{
		reglasActuales = new LinkedList<Forma>();
		cargarReglasDeNivel(nivel);
	}
	
	/**
	 * Chequea si existe un match dada una lista de entidades pasada por parametro.
	 * @param entidades Lista de entidades a chequar.
	 * @param coincidenciasV sin uso
	 * @param coincidenciasH sin uso
	 * @param considerarDesplazado Si es verdadero SOLO se chequea formas que contienen a la entidad que fue intercambiada, si es asi la 
	 * entidad intercambiada DEBE ser la primera de la lista de entidades.
	 * @return -1 si no hay match, valor mayor a 0 indicando el tipo de match.
	 */
	public int chequear_Forma(LinkedList<Entidad> entidades, boolean considerarDesplazado)
	{
		LinkedList<Par> listaPares = crearListaDePares(entidades);
		int resultado = -1;
		
		//envuelto
		for(Forma forma : reglasActuales)
		{
			if(listaPares.size() >= forma.getForma().size() && resultado == -1)
			{
				Par desplazado = existeSubconjunto(listaPares, forma.getForma(), considerarDesplazado, entidades);
				if(desplazado != null)
				{
					if(PRINT_MATCH)
					{
						System.out.println("falta definir comportamiento de debug-- creacion en: ("+entidades.getFirst().get_fila()+","+entidades.getFirst().get_columna()+")");
					}
					Subdividir(forma.getForma(), entidades, listaPares, desplazado);
					resultado = forma.getEntidadCreada();
					break;
				}
			}
		}
		
		if(existeEntidadesDetonablesEnIntercambio(entidades) && resultado != -1)
		{
			resultado = 0;
		}
		
		return resultado;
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
		
	/**
	 * elimina entidades que no forman parte de la forma pasada por parametro.
	 * @param forma
	 * @param entidades
	 * @param lista 
	 * @param offset
	 */
	private void Subdividir(LinkedList<Par> forma, LinkedList<Entidad> entidades, LinkedList<Par> lista, Par offset)
	{
		int filaMenor = filaMenor(entidades);
		int columnaMenor = columnaMenor(entidades);
		
		LinkedList<Entidad> aEliminar = new LinkedList<Entidad>();
		
		for(Entidad e : entidades)
		{
			//Par parForma = new Par(p.get_fila() + filaMenor + offset.get_fila(), p.get_columna() + columnaMenor + offset.get_columna());
			Par parEntidadReducido = new Par(e.get_fila() - filaMenor - offset.get_fila(), e.get_columna() - columnaMenor - offset.get_columna());
			
			if(!contienePar(forma, parEntidadReducido))
			{
				aEliminar.add(e);
			}
		}
		
		for(Entidad e : aEliminar)
		{
			entidades.remove(e);
		}
	}
	
	/**
	 * retorn la fila menor de una lista de entidades
	 * @param entidades
	 * @return
	 */
	private int filaMenor(LinkedList<Entidad> entidades)
	{
		int menor = entidades.getFirst().get_fila();
		
		for(Entidad e : entidades)
		{
			if(menor > e.get_fila())
			{
				menor = e.get_fila();
			}
		}
		
		return menor;
	}
	
	/**
	 * retorna la columna menor de una lista de entidades
	 * @param entidades
	 * @return
	 */
	private int columnaMenor(LinkedList<Entidad> entidades)
	{
		int menor = entidades.getFirst().get_columna();
		
		for(Entidad e : entidades)
		{
			if(menor > e.get_columna())
			{
				menor = e.get_columna();
			}
		}
		
		return menor;
	}
	
	/**
	 * determina si existe una forma como subconjunto de una lista.
	 * @param lista
	 * @param forma 
	 * @param considerarDesplazado
	 * @param entidades
	 * @return
	 */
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
					Par primero = new Par(entidades.getFirst().get_fila(), entidades.getFirst().get_columna());
					Par reducido = new Par(primero.get_fila() - filaMenor(entidades) - offsetF, primero.get_columna() - columnaMenor(entidades) - offsetC);
					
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
	
	/**
	 * determina si todos los pares de una forma esta en la lista.
	 * @param lista
	 * @param forma
	 * @return
	 */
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
	
	/*desplaza una lista segun el offset pasado por parametro
	 * si existen pares invalidos estos se eliminan.
	 * 
	 * el offset indica un desplazamiento hacia arriba y/o hacia izquierda.
	 */
	private LinkedList<Par> dezplazarLista(LinkedList<Par> lista, int offsetF, int offsetC)
	{
		LinkedList<Par> listaDesplazada = new LinkedList<Par>();
		LinkedList<Par> aEliminar = new LinkedList<Par>();
		
		clonarLista(lista, listaDesplazada);
		
		for(Par p : listaDesplazada)
		{
			p.setFila(p.get_fila() - offsetF);
			p.setColumna(p.get_columna() - offsetC);
			
			if(p.get_fila() < 0 || p.get_columna() < 0)
			{
				aEliminar.add(p);
			}
		}		
		
		for(Par p : aEliminar)
		{
			listaDesplazada.remove(p);
		}
		
		//printPares(lista);
		//printPares(listaDesplazada);
		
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
			if(p.get_columna() > mayor)
			{
				mayor = p.get_columna();
			}
		}
		
		return mayor;
	}
	
	private int filaMayor(LinkedList<Par> lista)
	{
		int mayor = 0;
		
		for(Par p : lista)
		{
			if(p.get_fila() > mayor)
			{
				mayor = p.get_fila();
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
	
	/**
	 * pasa de lista entidades a lista de pares.
	 * @param entidades
	 * @return
	 */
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
			arreglo[offset].setFila(e.get_fila());
			arreglo[offset].setColumna(e.get_columna());
			offset++;
		}
		
		//normalizar hacia cero la fila
		int menor = arreglo[0].get_fila();
		for(int i = 0; i < arreglo.length; i++)
		{
			if(arreglo[i].get_fila() < menor)
			{
				menor = arreglo[i].get_fila();
			}
		}
		
		for(int i = 0; i < arreglo.length; i++)
		{
			arreglo[i].setFila(arreglo[i].get_fila() - menor);
		}
		
		//normalizar hacia cero la columna.
		menor = arreglo[0].get_columna();
		for(int i = 0; i < arreglo.length; i++)
		{
			if(arreglo[i].get_columna() < menor)
			{
				menor = arreglo[i].get_columna();
			}
		}
		
		for(int i = 0; i < arreglo.length; i++)
		{
			arreglo[i].setColumna(arreglo[i].get_columna() - menor);
		}		
		
		//pasar arreglo a lista de pares.
		LinkedList<Par> pares = new LinkedList<Par>();
		
		for(int i = 0; i < arreglo.length; i++)
		{
			pares.add(arreglo[i]);
		}		
		
		return pares;
	}
	
	private void cargarReglasDeNivel(int nivel)
	{
		try
		{
			File file = new File("src/Formas/" + nivel + ".txt");
			Scanner scanner = new Scanner(file);			
			
			generarLista(scanner, reglasActuales);
			
			scanner.close();
		}
		catch (FileNotFoundException e)
		{
			System.out.println("No se encontro el archivo: " + "src/Formas/" + nivel + ".txt");
			e.printStackTrace();
		}
	}
	
	private void generarLista(Scanner scanner, LinkedList<Forma> listaFormas)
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
			Forma forma = new Forma(new LinkedList<Par>(), tipoCreacion);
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
	
	private boolean esNumero(char c)
	{
		return Character.isDigit(c);
	}
		
	//codigo para debug-------------------------------
	@SuppressWarnings("unused")
	private void printArreglo(int[] arreglo)
	{
		System.out.println();
		for(int i = 0; i < arreglo.length; i++)
		{
			System.out.print("(" + arreglo[i] + ",");
			i++;
			System.out.print(arreglo[i] + ") ");
			
		}
	}
	
	@SuppressWarnings("unused")
	private void printPares(LinkedList<Par> pares)
	{
		System.out.println();
		System.out.print("Cantidad "+pares.size()+": ");
		for(Par p : pares)
		{
			System.out.print("("+p.get_fila()+", "+p.get_columna()+") ");
		}
		System.out.println();
	}
	
	@SuppressWarnings("unused")
	private void printPar(Par p)
	{
		if(p == null)
		{
			System.out.print("par nulo");

		}
		else
		{
			System.out.print("("+p.get_fila()+", "+p.get_columna()+") ");
		}
	}
	
	public void printEntidades(LinkedList<Entidad> entidades)
	{
		System.out.println();
		for(Entidad e : entidades)
		{
			System.out.print("("+e.get_fila()+", "+e.get_columna()+") ");
		}
		System.out.println();
	}
}
