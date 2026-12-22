package ame.presentacion;

import ame.dominio.Astronauta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.util.List;

public class AstronautaVentana{
	//Atributos
	private String titulo;
	private int ancho;
	private int alto;
	//Constructor
	public AstronautaVentana(String titulo, int ancho, int alto){
		this.titulo = titulo;
		this.ancho = ancho;
		this.alto = alto;
	}
	//Métodos
	public void show(List<Astronauta>lista){
		SwingUtilities.invokeLater(() -> dibujar(lista));
	}
	//Dibuja la ventana y su composición
	private void dibujar (List<Astronauta>lista){
		JFrame ventana = new JFrame(titulo);
		ventana.setSize(ancho, alto);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null);
		
		//Crear la AstronautaTabla
		AstronautaTabla tabla = new AstronautaTabla(lista);
		//Crear el fromulario
		AstronautaFormulario formulario = new AstronautaFormulario();
		
		//Confugracion del lienso de la ventana
		JPanel panelIzquierdo = new JPanel(new BorderLayout());
		panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		panelIzquierdo.add (formulario.getPanel(),BorderLayout.NORTH);
		
		//Agregación de los objetos a la tabla
		ventana.add(panelIzquierdo, BorderLayout.WEST);
		ventana.add(tabla.getPanel(), BorderLayout.CENTER);
		
		//Configurar el evento click de la tabla de astronautas
		tabla.getTabla().getSelectionModel().addListSelectionListener(
			e -> {
				if(!e.getValueIsAdjusting()){
					Astronauta astronauta = tabla.getAstronautaSeleccionado();
					if (astronauta != null) formulario.cargarDatos(astronauta);
				}
			}
		);
		
		ventana.setVisible(true);
	}
}