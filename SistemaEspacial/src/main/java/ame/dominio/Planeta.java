package ame.dominio;

public class Planeta{
	//Atributos
	private String nombre;
	private String tipo;
	private String diametro;
	
	//Constructor
	public Planeta (String nombre, String tipo, String diametro){
		this.nombre = nombre;
		this.tipo = tipo;
		this.diametro = diametro;
	}
	
	//Métodos get
	public String getNombre(){
		return this.nombre;
	}
	public String getTipo(){
		return this.tipo;
	}
	public String getDiametro(){
		return this.diametro;
	}
	
}