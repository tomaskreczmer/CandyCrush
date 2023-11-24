package Logica;

import Entidades.*;

public class PuntajePartida implements ObservadorDeDetonacion
{
	private static PuntajePartida instancia;
    private int puntaje = 0;
    
    private PuntajePartida() {}
    
    public void reiniciarPuntaje()
    {
    	puntaje = 0;
    }
    
    public static PuntajePartida getInstance()
    {
    	if(instancia == null)
    	{
    		instancia = new PuntajePartida();
    	}
    	
    	return instancia;
    }
    
    public int getPuntaje()
    {
        return puntaje;
    }

	@Override
	public void seDetono(Caramelo c)
	{	
		int puntosDelColor;
		
		switch(c.get_color())
		{
			case AZUL: puntosDelColor = Constantes.PUNTAJE_CARAMELO_AZUL; break;
			case NARANJA: puntosDelColor = Constantes.PUNTAJE_CARAMELO_NARANJA; break;
			case ROJO: puntosDelColor = Constantes.PUNTAJE_CARAMELO_ROJO; break;
			case VERDE: puntosDelColor = Constantes.PUNTAJE_CARAMELO_VERDE;	break;
			case VIOLETA: puntosDelColor = Constantes.PUNTAJE_CARAMELO_VIOLETA;	break;
			case AMARILLO: puntosDelColor = Constantes.PUNTAJE_CARAMELO_AMARILLO; break;
			
			default:
				puntosDelColor = 0;
			break;
		};
							
		puntaje += puntosDelColor;
	}	

	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		puntaje += Constantes.PUNTAJE_RAYADO_HORIZONTAL;
	}

	@Override
	public void seDetono(RayadoVertical r)
	{		
		puntaje += Constantes.PUNTAJE_RAYADO_VERTICAL;
	}
	
	@Override
	public void seDetono(Envuelto e)
	{
		puntaje += Constantes.PUNTAJE_ENVUELTO;
	}

	@Override
	public void seDetono(Gelatina g)
	{
		puntaje += Constantes.PUNTAJE_GELATINA;
	}

	@Override
	public void seDetono(TDP1 t)
	{
		puntaje += Constantes.PUNTAJE_TDP1;
	}

	@Override
	public void seDetono(TDP2 t)
	{
		puntaje += Constantes.PUNTAJE_TDP2;
	}

	@Override
	public void seDetono(Glaseado g)
	{
		puntaje += Constantes.PUNTAJE_GLASEADO;
	}
}
