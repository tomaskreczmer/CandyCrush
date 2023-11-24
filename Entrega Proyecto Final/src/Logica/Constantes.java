package Logica;

import java.util.Random;

public class Constantes 
{
	public static int CANTIDAD_COLORES = 6;
	
	public static final int PUNTAJE_CARAMELO_AZUL = 20;
	public static final int PUNTAJE_CARAMELO_NARANJA = 15;
	public static final int PUNTAJE_CARAMELO_ROJO = 5;
	public static final int PUNTAJE_CARAMELO_VIOLETA = 25;
	public static final int PUNTAJE_CARAMELO_VERDE = 10;
	public static final int PUNTAJE_CARAMELO_AMARILLO = 20;
	public static final int PUNTAJE_RAYADO_HORIZONTAL = 45;
	public static final int PUNTAJE_RAYADO_VERTICAL = 35;
	public static final int PUNTAJE_ENVUELTO = 50;
	public static final int PUNTAJE_GELATINA = 10;
	public static final int PUNTAJE_GLASEADO = 25;
	public static final int PUNTAJE_TDP1 = 100;
	public static final int PUNTAJE_TDP2 = 150;
	
	
	public static enum Color
	{
		AZUL,
		VERDE,
		NARANJA,
		VIOLETA,
		ROJO,
		AMARILLO,
		SIN_COLOR,
		TRANSPARENTE,
		GELATINA
	};
	
	public static enum CrearEntidad
	{
		UNDEFINED,
		NO_CREAR,
		CREAR_ENVUELTO,
		CREAR_RAYADO_VERTICAL,
		CREAR_RAYADO_HORIZONTAL
	};

	public static enum Direccion
	{
		ARRIBA,
		ABAJO,
		IZQUIERDA,
		DERECHA			
	};
	
	public static Color generarColorAleatorio()
	{
		Color aleatorio;
		
		Random random = new Random();
		Color[] colores = Color.values();
		aleatorio = colores[random.nextInt(CANTIDAD_COLORES)];
		
		return aleatorio;
	}
	
	public static CrearEntidad codificaUn(int i)
	{
		CrearEntidad entidadCreada = CrearEntidad.UNDEFINED;
		
		switch(i)
		{
			case 0 : entidadCreada = CrearEntidad.NO_CREAR; break;
			case 50001 : entidadCreada = CrearEntidad.CREAR_ENVUELTO; break;
			case 50002 : entidadCreada = CrearEntidad.CREAR_RAYADO_VERTICAL; break;
			case 50003 : entidadCreada = CrearEntidad.CREAR_RAYADO_HORIZONTAL; break;
		}
		
		return entidadCreada;
	}
	
	public static int obtenerCodificacionDeColor(Color color)
	{
		int codificado;
		
		switch(color)
		{
			case AZUL: codificado = 0; break;
			case VERDE: codificado = 1; break;
			case NARANJA: codificado = 2; break;
			case VIOLETA: codificado = 3; break;
			case ROJO: codificado = 4; break;
			case AMARILLO: codificado = 5; break;
			default: codificado = Color.SIN_COLOR.ordinal(); break;
		}
		
		return codificado;
	}
	
	public static Constantes.Color obtenerColorCodificado(int i)
	{
		Color color = Color.SIN_COLOR;
		
		switch(i)
		{
			case 0 : color = Color.AZUL; break;
			case 1 : color = Color.VERDE; break;
			case 2 : color = Color.NARANJA; break;
			case 3 : color = Color.VIOLETA; break;
			case 4 : color = Color.ROJO; break;
			case 5 : color = Color.AMARILLO; break;
		}
		
		return color;
	}
}
