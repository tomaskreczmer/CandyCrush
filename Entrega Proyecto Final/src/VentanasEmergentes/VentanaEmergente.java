package VentanasEmergentes;

import javax.swing.JFrame;

import GUI.VentanaPrincipal;

@SuppressWarnings("serial")
public abstract class VentanaEmergente  extends JFrame
{	
	VentanaPrincipal ventanaPrincipal;
	CentralVentanasEmergentes centralVentanas;
	
	protected VentanaEmergente(VentanaPrincipal ventana, CentralVentanasEmergentes central)
	{
		super();
		
		centralVentanas = central;
		ventanaPrincipal = ventana;		
		
		final VentanaEmergente instancia = this;
		addWindowListener(new java.awt.event.WindowAdapter()
		{
		    @Override
		    public void windowClosing(java.awt.event.WindowEvent windowEvent)
		    {
		    	instancia.notificarCierreDeVentana();  
		    }
		});
		
		iniciarVentana();
		setVisible(true);
	}
	
	protected abstract void iniciarVentana();
	
	protected abstract void notificarCierreDeVentana();
	
	
}
