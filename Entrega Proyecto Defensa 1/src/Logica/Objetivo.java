package Logica;

import Entidades.*;
import GUI.ObjetivoGrafico;

/**
 * Modela la clase Objetivo. Se espera que el mismo permita observar los objetivos esperados.
 * Permite ir reduciendo los objetivos a medida que se explotan las entidades.
 * Se mantiene registro de la cantidad de movimientos disponibles y del tiempo asociado al nivel.
 *
 */
public class Objetivo implements ObservadorDeDetonacion
{
	protected int cant_caramelos [];
	protected int cant_gelatinas;
	protected int cant_envueltos;
	protected int cant_glaseados;
	protected int cant_movimientos;
	protected int cant_rayados;
	protected int tmp;
	protected Nivel nivel;
		
	protected ObjetivoGrafico objetivoGrafico;
		
	public Objetivo(int [] cc , int cgel , int cen , int cgla , int mov , int cray, int tiempo) {
		cant_caramelos = cc;
		cant_gelatinas = cgel;
		cant_envueltos = cen;
		cant_glaseados = cgla;
		cant_movimientos = mov;
		cant_rayados = cray;
		tmp = tiempo;	
	}
	
	public void setNivel(Nivel n)
	{
		nivel = n;
	}
	
	public void setObjetivoGrafico(ObjetivoGrafico o)
	{
		objetivoGrafico = o;
		
		objetivoGrafico.getEnvueltosLabel().setText(Integer.toString(cant_envueltos));
		objetivoGrafico.getRayadosLabel().setText(Integer.toString(cant_rayados));
		objetivoGrafico.getGelatinasLabel().setText(Integer.toString(cant_gelatinas));
		objetivoGrafico.getEnvueltosLabel().setText(Integer.toString(cant_envueltos));
		objetivoGrafico.getGlaseadosLabel().setText(Integer.toString(cant_glaseados));
		objetivoGrafico.getMovimientosLabel().setText(Integer.toString(cant_movimientos));
		objetivoGrafico.getTiempoLabel().setText(Integer.toString(tmp));
		
		objetivoGrafico.getColorLabel(1).setText(Integer.toString(cant_caramelos[0]));
		objetivoGrafico.getColorLabel(2).setText(Integer.toString(cant_caramelos[1]));
		objetivoGrafico.getColorLabel(3).setText(Integer.toString(cant_caramelos[2]));
		objetivoGrafico.getColorLabel(4).setText(Integer.toString(cant_caramelos[3]));
		objetivoGrafico.getColorLabel(5).setText(Integer.toString(cant_caramelos[4]));
	}
	
	public int getTiempo()
	{
		return tmp;
	}
	
	public void setTiempoRestante(String s)
	{
		objetivoGrafico.getTiempoLabel().setText(s);
	}
	
	private void reducir_caramelos(int color) {
		switch (color-1) {
        case 0:
        	cant_caramelos[0]--;
            break;
        case 1:
        	cant_caramelos[1]--;
            break;
        case 2:
        	cant_caramelos[2]--;
            break;
        case 3:
        	cant_caramelos[3]--;
            break;
        case 4:
        	cant_caramelos[4]--;
            break;
        case 5:
        	cant_caramelos[5]--;
            break;
		}
	}
	
	/**
	 * Devuelve true cuando se cumplen todos los objetivos del nivel y queda completado.
	 */
	private boolean objetivo_completado()
	{
		int i=0;
		boolean completo = true;
		while(i<5 && completo)
		{
			completo = cant_caramelos[i] <= 0;
			i++;
		}
		if(cant_gelatinas > 0 || cant_envueltos > 0 || cant_glaseados>0 || cant_rayados>0)
		{
			completo=false;
		}
		return completo;
	}
	
	@Override
	public void seDetono(Caramelo c)
	{
		reducir_caramelos(c.get_color());

		if(getCaramelos(c.get_color()) > 0)
		{
			objetivoGrafico.getColorLabel(c.get_color()).setText(Integer.toString(getCaramelos(c.get_color())));
		}
		else
		{
			objetivoGrafico.getColorLabel(c.get_color()).setText("Completado");			
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}
	
	@Override
	public void seDetono(RayadoHorizontal r)
	{
		cant_rayados--;

		if(cant_rayados > 0)
		{
			objetivoGrafico.getRayadosLabel().setText(Integer.toString(cant_rayados));
		}
		else
		{
			objetivoGrafico.getRayadosLabel().setText("Completado");			
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}

	@Override
	public void seDetono(RayadoVertical r)
	{		
		cant_rayados--;

		if(cant_rayados > 0)
		{
			objetivoGrafico.getRayadosLabel().setText(Integer.toString(cant_rayados));
		}
		else
		{
			objetivoGrafico.getRayadosLabel().setText("Completado");			
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}

	@Override
	public void seDetono(Envuelto e)
	{
		cant_envueltos--;

		if(cant_envueltos > 0)
		{
			objetivoGrafico.getEnvueltosLabel().setText(Integer.toString(cant_envueltos));
		}		
		else
		{
			objetivoGrafico.getEnvueltosLabel().setText("Completado");			
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}

	@Override
	public void seDetono(Gelatina g)
	{
		cant_gelatinas--;

		if(cant_gelatinas > 0)
		{
			objetivoGrafico.getGelatinasLabel().setText(Integer.toString(cant_gelatinas));			
		}		
		else
		{
			objetivoGrafico.getGelatinasLabel().setText("Completado");			
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}

	@Override
	public void seDetono(TDP1 t)
	{
	}

	@Override
	public void seDetono(TDP2 t)
	{		
	}

	@Override
	public void seDetono(Glaseado g)
	{
		cant_glaseados--;

		if(cant_glaseados > 0)
		{
			objetivoGrafico.getGlaseadosLabel().setText(Integer.toString(cant_glaseados));
		}
		else
		{
			objetivoGrafico.getGlaseadosLabel().setText("Completado");
			if(objetivo_completado())
			{
				nivel.objetivoCompletado(this);
			}
		}
	}
	
	public void reducir_movimientos()
	{
		cant_movimientos--;

		if(cant_movimientos > 0)
		{
			objetivoGrafico.getMovimientosLabel().setText(Integer.toString(cant_movimientos));
		}
		else
		{
			nivel.notificarExplosionTDP2();
		}
	}
	
	public int getCaramelos(int color) {
		int cant = 0;
		switch (color-1) {
        case 0:
        	cant = cant_caramelos[0];
        	break;
        case 1:
        	cant = cant_caramelos[1];
        	break;
        case 2:
        	cant = cant_caramelos[2];
        	break;
        case 3:
        	cant = cant_caramelos[3];
        	break;
        case 4:
        	cant = cant_caramelos[4];
        	break;
        case 5:
        	cant = cant_caramelos[5];
        	break;
		}
		return cant;
	}
	
	//codigo para debug
	public void printCaramelos()
	{
		System.out.println("Azules: " + cant_caramelos[0]);
		System.out.println("Verdes: " + cant_caramelos[1]);
		System.out.println("Naranjas: " + cant_caramelos[2]);
		System.out.println("Violetas: " + cant_caramelos[3]);
		System.out.println("Rojos: " + cant_caramelos[4]);
		System.out.println();
	}
	
	public void printPotenciadores()
	{
		System.out.println("Gelatinas: " + cant_gelatinas);
		System.out.println("Envueltos: " + cant_envueltos);
		System.out.println("Glaseados: " + cant_glaseados);
		System.out.println("Movimientos: " + cant_movimientos);
		System.out.println("Rayados: " + cant_rayados);
		System.out.println();
	}
}
