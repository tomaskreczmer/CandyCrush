package Entidades;

import java.awt.Font;

import GUI.EntidadGraficaTemporizada;
import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;
import Logica.Temporizador;

public class TDP2 extends EntidadConTemporizador
{
	protected EntidadGraficaTemporizada temporizadorGrafico;
	
	public TDP2(int f, int c, TableroDetonable t, int tiempo)
	{
		super(f, c, Constantes.Color.SIN_COLOR, "/especiales/TDP2/", t, tiempo);		
		temporizador = new Temporizador(tiempo, this, false);
	}
	
	public void setTemporizadorGrafico(EntidadGraficaTemporizada celdaTemporizador)
	{
		temporizadorGrafico = celdaTemporizador;
	}
	
	public void iniciarTemporizador()
	{
		temporizador.iniciarContador(tiempoInicial);
		temporizadorGrafico.setText(Integer.toString(tiempoInicial));
	}
	
	@Override
	public void cambiarPosicionLogica(int nf, int nc)
	{
		fila = nf;
		columna = nc;
		entidad_grafica.notificarse_cambio_posicion();
		temporizadorGrafico.notificarse_cambio_posicion();
	}

	@Override
	public void notificarSegundoTranscurrido()
	{
		//System.out.println("FALTAN: " + temporizador.segundosTranscurridos());
		temporizadorGrafico.setText(Integer.toString(temporizador.segundosTranscurridos()));
		
		if(temporizador.segundosTranscurridos() < 10)
		{
			temporizadorGrafico.setColor(java.awt.Color.red);
			temporizadorGrafico.setFont("System", Font.BOLD, 40);
		}
	}

	@Override
	public void notificarTemporizadorTerminado()
	{
		tablero.explotarTDP2(this);
	}

	@Override
	public boolean es_posible_intercambiar(Entidad e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean puede_recibir(Caramelo c) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean puede_recibir(Glaseado g) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean puede_recibir(Potenciador p) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean machea(Entidad e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean match_con(Caramelo c) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean match_con(Potenciador p) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean match_con(Glaseado g) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean match_con(Envuelto e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void detonar()
	{
		if(!detonada)
		{
			temporizador.pausar();
			//Pausador.eliminarObjeto(temporizador);
			temporizadorGrafico.setText("");
			
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			temporizadorGrafico.notificarse_detonacion();
			tablero.detonarUnidad(this);
			tablero.seDetono(this);
		}
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego)
	{
		return imagenesDelJuego.getImagenesTDP2();
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(TDP2 c)
	{
		return true;
	}
}
