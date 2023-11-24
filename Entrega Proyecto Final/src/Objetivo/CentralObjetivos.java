package Objetivo;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import javax.swing.JLabel;
import Entidades.*;
import GUI.PartidaGrafica;
import Logica.Nivel;

public class CentralObjetivos
{
	private PartidaGrafica objetivoGrafico;
	
	private Map<Objetivo , JLabel> mapeo;
	private Nivel Nivel;
	private int cantidadObjetivosActivos = 0;
	
	public CentralObjetivos(PartidaGrafica partida)
	{
		mapeo = new HashMap<Objetivo , JLabel>();
		objetivoGrafico = partida;
	}
	
	public void setNivel(Nivel nivel)
	{
		Nivel = nivel;
	}
	
	public void notificarObjetivoCompletado(Objetivo o)
	{
		mapeo.get(o).setText("✓");	
		
		cantidadObjetivosActivos--;
		
		objetivoGrafico.reordenarLabel(mapeo.get(o));
	}

	public void añadirObjetivo(Objetivo o)
	{
		JLabel label = objetivoGrafico.crearLabel(o);
		mapeo.put(o, label);		
		cantidadObjetivosActivos++;
	}
	
	public void notificarActualizacionObjetivo(Objetivo objetivo)
	{
		mapeo.get(objetivo).setText(Integer.toString(objetivo.getCantidad()));
	}

	public void seDetono(Entidad entidad)
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(entidad);
			
			if(cantidadObjetivosActivos == 0)
			{
				Nivel.notificarObjetivosCompletados();
				break;
			}
		}
	}
}
