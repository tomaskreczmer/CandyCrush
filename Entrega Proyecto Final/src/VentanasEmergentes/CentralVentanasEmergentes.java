package VentanasEmergentes;

import GUI.VentanaPrincipal;
import Logica.DescripcionNivel;

public class CentralVentanasEmergentes
{
	//se podria hacer con una lista de ventanas abiertas
	private static VentanaEmergente ventanaInicial = null;
	private static VentanaEmergente ventanaNivelGanado = null;
	private static VentanaEmergente ventanaNivelPerdido = null;
	private static VentanaEmergente ventanaJuegoGanado = null;
	private static VentanaEmergente ventanaJuegoPerdido = null;
	private static VentanaEmergente ventanaRanking = null;
	private static VentanaEmergente ventanaDescripcionNivel = null;
	
	public void abrirVentanaInicial(VentanaPrincipal ventana)
	{
		if(ventanaInicial == null)
		{
			ventanaInicial = new VentanaInicial(ventana, this);
		}
	}
	
	public void abrirVentanaDescripcionNivel(VentanaPrincipal ventana, DescripcionNivel descripcion)
	{
		if(ventanaDescripcionNivel == null)
		{
			ventanaDescripcionNivel = new VentanaDescripcionNivel(ventana, this, descripcion);
		}
	}
	
	public void abrirVentanaNivelGanado(VentanaPrincipal ventana)
	{
		if(ventanaNivelGanado == null)
		{
			ventanaNivelGanado = new VentanaNivelGanado(ventana, this);
		}
	}
	
	public void abrirVentanaNivelPerdido(VentanaPrincipal ventana)
	{
		if(ventanaNivelPerdido == null)
		{
			ventanaNivelPerdido = new VentanaNivelPerdido(ventana, this);
		}
	}
	
	public void abrirVentanaJuegoGanado(VentanaPrincipal ventana)
	{
		if(ventanaJuegoGanado == null)
		{
			ventanaJuegoGanado = new VentanaJuegoGanado(ventana, this);
		}
	}
	
	public void abrirVentanaJuegoPerdido(VentanaPrincipal ventana)
	{
		if(ventanaJuegoPerdido == null)
		{
			ventanaJuegoPerdido = new VentanaJuegoPerdido(ventana, this);
		}
	}
	
	public void abrirVentanaRanking(VentanaPrincipal ventana)
	{
		if(ventanaRanking == null)
		{
			ventanaRanking = new VentanaRanking(ventana, this);
		}
	}
	
	public void notificarVentanaCerrada(VentanaRanking ventana)
	{
		ventanaRanking = null;
	}
	
	public void notificarVentanaCerrada(VentanaDescripcionNivel ventana)
	{
		ventanaDescripcionNivel = null;
	}
	
	public void notificarVentanaCerrada(VentanaInicial ventana)
	{
		ventanaInicial = null;
	}
	
	public void notificarVentanaCerrada(VentanaJuegoGanado ventana)
	{
		ventanaJuegoGanado = null;
	}
	
	public void notificarVentanaCerrada(VentanaJuegoPerdido ventana)
	{
		ventanaJuegoPerdido = null;
	}
	
	public void notificarVentanaCerrada(VentanaNivelGanado ventana)
	{
		ventanaNivelGanado = null;
	}
	
	public void notificarVentanaCerrada(VentanaNivelPerdido ventana)
	{
		ventanaNivelPerdido = null;
	}
}
