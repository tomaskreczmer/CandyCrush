package Logica;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Clase que permite crear temporizadores, pasando como parámetro la cantidad de segundos.
 * Cada segundo que transcurre se le notifica al objeto temporizado de forma acorde.
 * 
 * @author Matias Yampolsky, Ismael Lopez.
 */
public class Temporizador implements ObjetoPausable
{

	private ObjetoTemporizado objetoParaNotificar;
	private int TiempoInicial;
	private Timer timer;
	private boolean tiempoTerminado;
	private int segundosTranscurridos;

	public Temporizador(int tiempo, ObjetoTemporizado objeto, boolean iniciarAlCrear)
	{
		TiempoInicial = tiempo;
		objetoParaNotificar = objeto;
		
		if(iniciarAlCrear)
		{
			iniciarContador(TiempoInicial);
		}
	}
	
	public void iniciarContador()
	{
		iniciarContador(TiempoInicial);
	}

	
	/**
	 * @param segundos cantidad de segundos del temporizador
	 */
	public void iniciarContador(int segundos)
	{
	    segundosTranscurridos = segundos;
	    tiempoTerminado = false;
        timer = new Timer();

        TimerTask tarea = new TimerTask()
        {
            @Override
            public void run()
            {
                if (segundosTranscurridos > 0)
                {
                    segundosTranscurridos--;
                    objetoParaNotificar.notificarSegundoTranscurrido();
                }
                else
                {
                    tiempoTerminado = true;
                    detenerContador();
                    objetoParaNotificar.notificarTemporizadorTerminado();
                }
            }
        };

        // Programa la tarea para que se ejecute cada segundo (1000 milisegundos)
        timer.schedule(tarea, 0, 1000);
    }
	
	private void detenerContador()
	{
		pausar();
		//Pausador.eliminarObjeto(this);
	}
	
	public int segundosTranscurridos()
	{
		return segundosTranscurridos;
	}
	
	/**
	 * Devuelve true cueando el tiempo se termina. Se utiliza para definir cuando se termina el nivel.
	 */
    public boolean haTerminado()
    {
        return tiempoTerminado;
    }

    public void pausar()
    {
        if (timer != null)
        {
            timer.cancel();
        }
    }
    
    public void reanudar()
    {
    	//se suma uno ya que se pudo haber detenido en el medio del segundo.
    	//dicho de otra forma se continua el temporizador con ceil(segundosTranscurridos)
    	iniciarContador(++segundosTranscurridos);
    }
}


