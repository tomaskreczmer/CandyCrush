package Input;

import java.awt.event.*;
import javax.swing.*;

import Logica.Constantes;
import Logica.TableroInteraccionable;

/**
 * Clase encargada de registrar el input del teclado para que el tablero de vea afectado por dicha accion.
 * 
 * la clase provee un metodo para darle "focus" al input en caso de que otra ventana en el ambiente del programa haya 
 * pedido el "focus", si otra ventana tiene focus InputJuego NO tiene el control del teclado y por consecuencia no se registra el input del teclado.
 */
@SuppressWarnings("serial")
public class InputJuego extends JComponent
{
	private static InputJuego instance = null;
	private TableroInteraccionable tablero;
	private boolean bloquearInput = false;
	
	private InputJuego()
	{
		super();
		
		//se registran los mapeos de Input y mapeos de Action
		//para mas informacion: https://docs.oracle.com/javase/tutorial/uiswing/misc/keybinding.html
		
		//INTERCAMBIAR
		intercambiarArriba intercambiarArriba = new intercambiarArriba();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0), "intercambiarArriba");
		getActionMap().put("intercambiarArriba", intercambiarArriba);
		
		intercambiarAbajo intercambiarAbajo = new intercambiarAbajo();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0), "intercambiarAbajo");
		getActionMap().put("intercambiarAbajo", intercambiarAbajo);
		
		intercambiarIzquierda intercambiarIzquierda = new intercambiarIzquierda();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0), "intercambiarIzquierda");
		getActionMap().put("intercambiarIzquierda", intercambiarIzquierda);
		
		intercambiarDerecha intercambiarDerecha = new intercambiarDerecha();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0), "intercambiarDerecha");
		getActionMap().put("intercambiarDerecha", intercambiarDerecha);
		//INTERCAMBIAR

		//MOVER
		moverArriba moverArriba = new moverArriba();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "moverArriba");
		getActionMap().put("moverArriba", moverArriba);
		
		moverAbajo moverAbajo = new moverAbajo();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "moverAbajo");
		getActionMap().put("moverAbajo", moverAbajo);
		
		moverIzquierda moverIzquierda = new moverIzquierda();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "moverIzquierda");
		getActionMap().put("moverIzquierda", moverIzquierda);
		
		moverDerecha moverDerecha = new moverDerecha();
		getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "moverDerecha");
		getActionMap().put("moverDerecha", moverDerecha);
		//MOVER
	}
	
	public static InputJuego getInstance()
	{
		if(instance == null)
		{
			instance = new InputJuego();
		}
		
		return instance;
	}
	
	public void bloquearInput()
	{
		if(!bloquearInput)
		{
			bloquearInput = true;
		}		
	}
	
	public void desbloquearInput()
	{
		if(bloquearInput)
			bloquearInput = false;
	}
	
	//se puede quitar este metodo, pero asi se hace mas legible.
	public void darFocus()
	{
		requestFocus();
	}
	
	public void setTableroInteraccionable(TableroInteraccionable t)
	{
		tablero = t;
	}

	
	//de aca para abajo solo son clases de AbstactAction.
	private class intercambiarArriba extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.intercambiar(Constantes.Direccion.ARRIBA);
		}		
	}
	
	private class intercambiarAbajo extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.intercambiar(Constantes.Direccion.ABAJO);
		}		
	}
	
	private class intercambiarIzquierda extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.intercambiar(Constantes.Direccion.IZQUIERDA);
		}		
	}
	
	private class intercambiarDerecha extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.intercambiar(Constantes.Direccion.DERECHA);
		}		
	}
	
	private class moverArriba extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.moverPosicionEnfocada(Constantes.Direccion.ARRIBA);
		}		
	}
	
	private class moverAbajo extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.moverPosicionEnfocada(Constantes.Direccion.ABAJO);
		}		
	}
	
	private class moverIzquierda extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.moverPosicionEnfocada(Constantes.Direccion.IZQUIERDA);
		}		
	}
	
	private class moverDerecha extends AbstractAction
	{
		@Override
		public void actionPerformed(ActionEvent e)
		{
			if(!bloquearInput)
			tablero.moverPosicionEnfocada(Constantes.Direccion.DERECHA);
		}		
	}	
}
