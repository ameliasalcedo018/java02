package ame.presentacion;

import ame.dominio.Astronauta;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;

public class AstronautaFormulario{
	//Atributos
	private JPanel panel;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtAltura ;
	private JTextField txtNacionalidad;
	private JTextField txtPeso;
	private JTextField txtEdad;
	private JTextField txtFechaNacimiento;
	//Constructores 
	public AstronautaFormulario (){
		//Creamkos el par etiqueta para cada atributo
		JLabel lblNombre = new JLabel ("Nombre");
		JLabel lblApellido = new JLabel ("Apellido");
		JLabel lblAltura = new JLabel ("Altura");
		JLabel lblNacionalidad = new JLabel ("Nacionalidad");
		JLabel lblPeso = new JLabel ("Peso");
		JLabel lblEdad = new JLabel ("Edad");
		JLabel lblFechaNacimiento = new JLabel ("Fecha Nacimiento");
		
		this.txtNombre = new JTextField(12);
		this.txtApellido = new JTextField(12);
		this.txtAltura = new JTextField(12);
	    this.txtNacionalidad = new JTextField(12);
		this.txtPeso = new JTextField(12);
		this.txtEdad = new JTextField(12);
		this.txtFechaNacimiento = new JTextField(12);
		
		//Crear los botones del formulario
		JButton btnGrabar = new JButton("Grabar");
		JButton btnBorrar = new JButton("Borrar");
		
		//Crear y configurar el panel del formulario
		this.panel = new JPanel (new GridLayout (0, 2, 5, 5));
		
		//Agregar los campos y los botones al panel
		panel.add(lblNombre);
		panel.add(txtNombre);
		
		panel.add(lblApellido);
		panel.add(txtApellido);
		
		panel.add(lblAltura);
		panel.add(txtAltura);
		
		panel.add(lblNacionalidad);
		panel.add(txtNacionalidad);
		
		panel.add(lblPeso);
		panel.add(txtPeso);
		
		panel.add(lblEdad);
		panel.add(txtEdad);
		
		panel.add(lblFechaNacimiento);
		panel.add(txtFechaNacimiento);
		
		panel.add(btnGrabar);
		panel.add(btnBorrar);
	}
	//Metodos
	public JPanel getPanel (){return panel;}
	
	public void cargarDatos (Astronauta astronauta){
		this.txtNombre.setText(astronauta.getNombre());
		this.txtApellido.setText(astronauta.getApellido());
		this.txtAltura.setText(astronauta.getAltura());
	    this.txtNacionalidad.setText(astronauta.getNacionalidad());
		this.txtPeso.setText(String.valueOf(astronauta.getPeso()));
		this.txtEdad.setText(String.valueOf(astronauta.getEdad()));
		this.txtFechaNacimiento.setText(String.valueOf(astronauta.getFechaNacimiento()));
	}
	}
	
