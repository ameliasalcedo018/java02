package ame.presentacion;

import ame.dominio.Astronauta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
	
	private void dibujar (List<Astronauta>lista){
		JFrame ventana = new JFrame(titulo);
		ventana.setSize(ancho, alto);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null);
		//Configurar las columnas para la tabla
		String[] columnas = {
			"Nombre",
			"Apellido",
			"Altura",
			"Nacionalidad",
			"Peso",
			"Edad",
			"Nacimiento"
		};
		//Configuración del modelo de datos para la tabla
		DefaultTableModel modelo = new DefaultTableModel (columnas, 0);
		for (Astronauta astronauta:lista){
			Object[] fila = {
				astronauta.getNombre(),
				astronauta.getApellido(),
				astronauta.getAltura(),
				astronauta.getNacionalidad(),
				astronauta.getPeso(),
				astronauta.getEdad(),
				astronauta.getFechaNacimiento(),
			};
			modelo.addRow(fila);
		}
		//Agregación de la tabla a la ventana
		JTable tabla = new JTable(modelo);
		JScrollPane panel = new JScrollPane(tabla);
		ventana.add(panel);
		ventana.setVisible(true);
	}
}