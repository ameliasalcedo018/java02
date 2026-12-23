package ame.presentacion;

import ame.dominio.Astronauta;
import ame.presentacion.AstronautaSalida;
import ame.infraestructura.AstronautaRepositorio;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.List;

public class AstronautaVentana implements AstronautaSalida{
	//Atributos
	private AstronautaRepositorio repo;
	private String titulo;
	private int ancho;
	private int alto;
	//Constructor
	public AstronautaVentana(AstronautaRepositorio repo, String titulo, int ancho, int alto){
		this.repo = repo;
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
		
		//Configurar el evento click del botón guardar
		formulario.getBotonGrabar().addActionListener(
			e -> {
				try {
				Astronauta astronauta = formulario.leerDatos();
				if (this.repo.grabar(astronauta)) {
					tabla.cargarDatos(this.repo.getAll());
				}
				JOptionPane.showMessageDialog(ventana, "Datos del Astronauta grabado con exito.");
			} catch(Exception ex) {
				JOptionPane.showMessageDialog(ventana, "El nombre del Astronauta ya existe.");
			}
			
		}
	);
		
		ventana.setVisible(true);
	}
}