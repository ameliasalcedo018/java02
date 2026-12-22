package ame.presentacion;

import ame.dominio.Astronauta;

import java.util.List;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class AstronautaTabla{
	//Atributos
	private JScrollPane panel;
	private JTable tabla;
	private List<Astronauta>lista;
	//Constructores
	public AstronautaTabla(List<Astronauta>lista){
		this.lista = lista;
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
		//Creación de la tabla
		this.tabla = new JTable(modelo);
		panel = new JScrollPane(tabla);
	}
	//Métodos
	public JScrollPane getPanel(){return panel;}
	public JTable getTabla(){return tabla;}
	public Astronauta getAstronautaSeleccionado(){
		int fila = tabla.getSelectedRow();
		if (fila == -1) return null;
		int indice = tabla.convertRowIndexToModel(fila);
		
		return lista.get(indice);
	}
}