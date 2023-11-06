package Logica;

import Entidades.*;

public class PuntajePartida implements ObservadorDeDetonacion
{
	private static PuntajePartida instancia;
    private int puntaje = 0;
    
    private PuntajePartida()
    {
    	
    }
    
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
			case Color.AZUL:
				puntosDelColor = 20;
			break;
			case Color.NARANJA:
				puntosDelColor = 15;
			break;
			case Color.ROJO:
				puntosDelColor = 5;
			break;
			case Color.VERDE:
				puntosDelColor = 10;
			break;
			case Color.VIOLETA:
				puntosDelColor = 25;
			break;
			default:
				puntosDelColor = 0;
			break;
		};
							
		puntaje += puntosDelColor;
	}	

	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		puntaje += 45;
	}

	@Override
	public void seDetono(RayadoVertical r)
	{		
		puntaje += 35;
	}
	
	@Override
	public void seDetono(Envuelto e)
	{
		puntaje += 50;
	}

	@Override
	public void seDetono(Gelatina g)
	{
		puntaje += 10;
	}

	@Override
	public void seDetono(TDP1 t)
	{
		puntaje += 100;
	}

	@Override
	public void seDetono(TDP2 t)
	{
		puntaje += 150;
	}

	@Override
	public void seDetono(Glaseado g)
	{
		puntaje += 25;
	}
}
