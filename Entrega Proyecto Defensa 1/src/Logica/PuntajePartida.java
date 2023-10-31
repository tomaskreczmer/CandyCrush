package Logica;

import Entidades.*;

class PuntajePartida implements ObservadorDeDetonacion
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
		switch(c.get_color())
		{
			case(Color.AZUL):
				puntaje += 20;				
			break;
			
			case(Color.NARANJA):
				puntaje += 15;				
			break;
			
			case(Color.ROJO):
				puntaje += 5;				
			break;
			
			case(Color.VERDE):
				puntaje += 10;				
			break;
			
			case(Color.VIOLETA):
				puntaje += 25;				
			break;
		}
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
