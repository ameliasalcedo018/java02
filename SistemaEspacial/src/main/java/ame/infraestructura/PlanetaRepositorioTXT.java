package ame.infraestructura;

import ame.dominio.Planeta;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlanetaRepositorioTXT{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public PlanetaRepositorioTXT(String nombreArchivo){
		this.nombreArchivo = nombreArchivo;
	}
	//Metodos
	public List<Planeta>getAll(){
		List<Planeta> lista = new ArrayList<>();
		try{
			List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

					for(String fila: contenido){
						
						String[] campos = fila.split(";");
						
						String nombre =campos[0];
						String tipo =campos[1];
						String diametro=campos[2];
						
						Planeta planeta = new Planeta (nombre, tipo, diametro);
						lista.add(planeta);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer el archivo TXT" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}