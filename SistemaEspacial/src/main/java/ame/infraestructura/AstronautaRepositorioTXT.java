package ame.infraestructura;

import ame.dominio.Astronauta;
import ame.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class AstronautaRepositorioTXT implements AstronautaRepositorio{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public AstronautaRepositorioTXT(Configuracion config){
		this.nombreArchivo = nombreArchivo;
	}
	//Metodos
	@Override 
	public List<Astronauta>getAll(){
		List<Astronauta> lista = new ArrayList<>();
		try{
			List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
			for(String fila: contenido){
				String[] campos = fila.split(";");
				String nombre=campos[0];
				String apellido=campos[1];
				String altura=campos[2];
	            String nacionalidad=campos[3];
				String peso=campos[4];
				String edad=campos[5];
				String fechaNacimiento=campos[6];
						
				Astronauta astronauta = new Astronauta (
					nombre,
					apellido,
					altura,
					nacionalidad,
					peso,
					edad,
					fechaNacimiento
					);
					lista.add(astronauta);
			}
			return lista;
		}
			catch(Exception e){
			String mensaje = "Error al leer el archivo TXT" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
		}
		
		@Override
		public boolean grabar (Astronauta astronauta){
		//TODO: Falta programar la grabacion de un astronauta en el archivo TXT
		return true;
	}
	}
