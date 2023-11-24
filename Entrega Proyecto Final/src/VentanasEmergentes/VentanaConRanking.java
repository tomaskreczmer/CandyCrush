package VentanasEmergentes;

import java.awt.*;
import java.awt.event.*;
import javax.swing.JButton;
import GUI.VentanaPrincipal;

@SuppressWarnings("serial")
public class VentanaConRanking extends VentanaEmergente
{
	private static VentanaRankingInicio ranking = null;
	
	protected VentanaConRanking(VentanaPrincipal ventana, CentralVentanasEmergentes central)
	{
		super(ventana, central);
	}
	
	public JButton generarBotonRanking()
	{
		final VentanaConRanking instancia = this;
		JButton btnRanking = new JButton("Ranking");
		btnRanking.setForeground(Color.WHITE);
		btnRanking.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnRanking.setBackground(Color.BLACK);
		btnRanking.setBounds(134, 208, 148, 63);
		btnRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0)
			{
				if(ranking == null)
				{
					ranking = new VentanaRankingInicio(instancia);
					ranking.setVisible(true);
				}
			}
		});
		
		return btnRanking;
	}
	
	public boolean estaRankingAbierto()
	{
		return ranking != null;
	}
	
	public void notificarRankingCerrado()
	{
		ranking = null;
	}

	@Override
	protected void notificarCierreDeVentana(){}
	@Override
	protected void iniciarVentana(){}
}
