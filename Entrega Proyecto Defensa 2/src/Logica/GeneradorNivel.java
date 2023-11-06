package Logica;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

import Entidades.*;

/**
 * Clase encargada de leer un archivo txt y pasarlos a parametros. No existen excepciones para manejar errores en el txt.
 * 
 */
public class GeneradorNivel
{	
		public static Nivel cargar_nivel_y_tablero(int nivel,Tablero t)
		{	
			Nivel nivelGenerado = null;
			 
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
				t.resetar_tablero(fila, columna);
				t.setProbabilidadTDP1(probabilidad);
				nivelGenerado = new Nivel(nivel, tiempo, movimientos);
				
				//se agregan gelatinas
				for(int i = 0; i < fila; i++)
				{
					for(int j = 0; j < columna; j++)
					{
						switch(gelatinas[i][j])
						{
						case 'G':
							t.agregarGelatina(i, j);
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
								t.agregar_entidad(new Caramelo(i,j,Character.getNumericValue(colores[i][j]), t));
							break;
							case 'E':
								t.agregar_entidad(new Envuelto(i,j,Character.getNumericValue(colores[i][j]), t));
							break;
							case 'G':
								t.agregarGlaseado(new Glaseado(i,j,Color.NEGRO, t));
							break;
							case 'V':
								t.agregar_entidad(new RayadoVertical(i,j,Character.getNumericValue(colores[i][j]), t));
							break;
							case 'H':
								t.agregar_entidad(new RayadoHorizontal(i,j,Character.getNumericValue(colores[i][j]), t));
							break;
							case '1':
								t.agregar_entidad(new TDP1(i, j,Character.getNumericValue(colores[i][j]), t));
							break;
							case '2':
								t.agregarTDP2(i, j, temporizadores.removeFirst());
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
}
