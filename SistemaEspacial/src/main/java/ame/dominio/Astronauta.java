package ame.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Astronauta {
	//Atributos
	private String nombre;
	private String apellido;
	private String altura;
	private String nacionalidad;
	private BigDecimal peso;
	private int edad;
	private LocalDate fechaNacimiento;
	//Constructores
	public Astronauta(
	String nombre,
	String apellido,
	String altura,
	String nacionalidad,
	String peso,
	String edad,
	String fechaNacimiento)
	{
		this.nombre = nombre;
		this.apellido = apellido;
		this.altura = altura;
		this.nacionalidad = nacionalidad;
		BigDecimal pesoBD = new BigDecimal(peso);
		this.peso = pesoBD;
		int edadINT = Integer.parseInt(edad);
		this.edad = edadINT;
		LocalDate fechaLD = LocalDate.parse(fechaNacimiento); //yyyy-mm-dd
		this.fechaNacimiento = fechaLD;
	}
	//Métodos getters
	public String getNombre(){return nombre;}
	public String getApellido(){return apellido;}
	public String getAltura(){return altura;}
	public String getNacionalidad(){return nacionalidad;}
	public BigDecimal getPeso(){return peso;}
	public int getEdad(){return edad;}
	public LocalDate getFechaNacimiento(){return fechaNacimiento;}
}