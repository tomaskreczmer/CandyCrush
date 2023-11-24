package Logica;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

import Entidades.*;
import GUI.PartidaGrafica;
import Objetivo.CentralObjetivos;
import Objetivo.Objetivo;

/**
 * Clase encargada de leer un archivo txt y pasarlos a parametros. No existen excepciones para manejar errores en el txt.
 * 
 */
public class GeneradorNivel
{	
		public static Nivel cargar_nivel_y_tablero(int nivel, Tablero t, PartidaGrafica partida)
		{	
			Nivel nivelGenerado = null;
			CentralObjetivos centralObjetivos = new CentralObjetivos(partida);
			 
			try
			{
				//inicializo
				File file = new File("src/TXT/Niveles/" + nivel + ".txt");
				Scanner scanner = new Scanner(file);
				String leido = "";
				int fila = 0;
				int columna = 0;

				//se lee el tamaño de tablero y crea dos arreglos de char
				scanner.useDelimiter("//SIZE");
				scanner.nextLine();
				
				fila = Integer.parseInt(scanner.nextLine().replaceAll("([a-z]|[A-Z]|:)", "").trim());
				columna = Integer.parseInt(scanner.nextLine().replaceAll("([a-z]|[A-Z]|:)", "").trim());
								
				char[][] entidades = new char[fila][columna];
				char[][] colores = new char[fila][columna];
				char[][] gelatinas = new char[fila][columna];
				LinkedList<Integer> temporizadores = new LinkedList<Integer>();
				
				//se lee la probabilidad de tdp-1
				int probabilidad = 100;
				scanner.useDelimiter("//PROBABILIDADTDP1");
				scanner.next();
				scanner.nextLine();
				probabilidad = Integer.parseInt(scanner.nextLine().replaceAll("(\n|\r)", "").trim());
				
				//se lee el arreglo de entidades
				scanner.useDelimiter("//ENTIDADES");
				scanner.next(); // se salta la etiqueta y los espacios en blanco
				scanner.nextLine();
				leido = scanner.next().replaceAll("(\n|\r)", "").trim();
								
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						entidades[i][j] = leido.charAt(j + (i * fila));
					}
				}
				
				//se lee el arreglo de colores
				scanner.useDelimiter("//COLORES");
				scanner.next();
				scanner.nextLine(); // se salta la etiqueta y los espacios en blanco
				leido = scanner.next().replaceAll("(\n|\r)", "").trim();
				
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						colores[i][j] = leido.charAt(j + (i * fila));
					}
				}
				
				//se leen los tiempos para los tdp-2
				scanner.useDelimiter("//TEMPORIZADORES");
				scanner.next();
				scanner.nextLine(); // se salta la etiqueta y los espacios en blanco
				
				leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
				
				while(leido.compareTo("//TEMPORIZADORES") != 0)
				{
					temporizadores.add(Integer.parseInt(leido));
										
					leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
				}				

				//se leen las gelatinas
				scanner.useDelimiter("//GELATINAS");
				scanner.next();
				scanner.nextLine(); // se salta la etiqueta y los espacios en blanco
				leido = scanner.next().replaceAll("(\n|\r)", "").trim();
				
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						gelatinas[i][j] = leido.charAt(j + (i * fila));
					}
				}
				
				//se lee el tiempo del nivel.
				scanner.useDelimiter("//TIEMPO");
				scanner.next();
				scanner.nextLine(); // se salta la etiqueta y los espacios en blanco
				
				int tiempo = Integer.parseInt(scanner.nextLine().replaceAll("([a-z]|[A-Z]|:)", "").trim());
				
				//se lee la cantida de movimientos.
				scanner.useDelimiter("//MOVIMIENTOS");
				scanner.next();
				scanner.nextLine(); // se salta la etiqueta y los espacios en blanco
				int movimientos = Integer.parseInt(scanner.nextLine().replaceAll("([a-z]|[A-Z]|:)", "").trim());

												
				//se genera el tablero y entidades
				t.establecerTamañoTablero(fila, columna);
				t.setProbabilidadTDP1(probabilidad);
				nivelGenerado = new Nivel(nivel, tiempo, movimientos, centralObjetivos);
				cargarObjetivos(nivel, centralObjetivos);
				centralObjetivos.setNivel(nivelGenerado);
				
				
				//se agregan gelatinas
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						switch(gelatinas[i][j])
						{
						case 'G':
							t.agregarEntidad(new Gelatina(i, j, t));
						break;
						}
					}
				}
				
				//se agregan entidades.
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						switch(entidades[i][j])
						{
							case 'C':
								t.agregarEntidad(new Caramelo(i,j, Constantes.obtenerColorCodificado(Character.getNumericValue(colores[i][j])), t));
							break;
							case 'E':
								t.agregarEntidad(new Envuelto(i,j,Constantes.obtenerColorCodificado(Character.getNumericValue(colores[i][j])), t));
							break;
							case 'G':
								t.agregarEntidad(new Glaseado(i,j, t));
							break;
							case 'V':
								t.agregarEntidad(new RayadoVertical(i,j,Constantes.obtenerColorCodificado(Character.getNumericValue(colores[i][j])), t));
							break;
							case 'H':
								t.agregarEntidad(new RayadoHorizontal(i,j,Constantes.obtenerColorCodificado(Character.getNumericValue(colores[i][j])), t));
							break;
							case '1':
								t.agregarEntidad(new TDP1(i, j,Constantes.obtenerColorCodificado(Character.getNumericValue(colores[i][j])), t));
							break;
							case '2':
								t.agregarEntidad(new TDP2(i , j, t, temporizadores.removeFirst()));
							break;
							default:
								System.err.println("Simbolo al leer tipo de entidades erroneo: " + entidades[i][j]);
							break;
						}
					}
				}
				
				scanner.close();
			}
			catch (FileNotFoundException e)
			{
				System.out.println("Archivo no encontrado");
			}
			
			nivelGenerado.setTablero(t);
			t.setNivel(nivelGenerado);
			
			return nivelGenerado;
		}
		
		private static void cargarObjetivos(int nivel, CentralObjetivos central)
		{
			try
			{
				File archivo = new File("src/TXT/Objetivos/" + nivel + ".txt");
				Scanner scanner = new Scanner(archivo);		
				scanner.useDelimiter("//OBJETIVOS");
				scanner.next();
				scanner.nextLine();
				String leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
				
				int cantidad;
				int color = 0;
				
				while(leido.compareTo("//OBJETIVOS") != 0)
				{
					//si el primer caracter es color es un objetivo colorizado.
					if(Character.isDigit(leido.charAt(0)))
					{
						color = Character.getNumericValue(leido.charAt(0));
						String sCantidad = leido.substring(4);
						cantidad = Integer.valueOf(sCantidad);
						
						switch(leido.charAt(2))
						{
							case('C'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new Caramelo(0, 0, Constantes.obtenerColorCodificado(color), null)));
							break;
							case('H'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new RayadoHorizontal(0, 0, Constantes.obtenerColorCodificado(color), null)));
							break;
							case('V'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new RayadoVertical(0, 0, Constantes.obtenerColorCodificado(color), null)));
							break;
							case('U'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new TDP1(0, 0, Constantes.obtenerColorCodificado(color), null)));
							break;
							case('E'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new Envuelto(0, 0, Constantes.obtenerColorCodificado(color), null)));
							break;
						}
					}
					else
					{
						String sCantidad = leido.substring(2);
						cantidad = Integer.valueOf(sCantidad);
						
						switch(leido.charAt(0))
						{
							case('g'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new Gelatina(0, 0, null)));
							break;
							case('G'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new Glaseado(0, 0, null)));
							break;
							case('D'):
								central.añadirObjetivo(new Objetivo(cantidad, central, new TDP2(0, 0, null, 1)));
							break;
						}
					}		
					
					leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
				}
				
				scanner.close();				
			}
			catch (FileNotFoundException e)
			{
				System.err.println("no se encuentra el archivo: " + "src/TXT/Objetivos/" + nivel + ".txt");
			}		
		}
}
