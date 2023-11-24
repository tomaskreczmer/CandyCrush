package Logica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DescripcionNivel 
{
	private int nivel;
	
	public DescripcionNivel(int nivel)
	{
		this.nivel = nivel;
	}

	private String cargarDescripcion()
	{
		 String descripcion = "";
		try
		{
			BufferedReader reader = new BufferedReader(new FileReader("src/TXT/Descripcion/" + nivel + ".txt"));
			String linea = reader.readLine();
	        
			while(linea != null)
			{
				descripcion += linea + "\n";
				linea = reader.readLine();
			}
	        
	        reader.close();
		}
		catch(IOException e)
		{
			
		}
		
		return descripcion;
	}
	
	public String getDescripcionNivel()
	{
		return cargarDescripcion();
	}
}
