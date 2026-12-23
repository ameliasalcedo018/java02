package ame.infraestructura;

import ame.dominio.Astronauta;
import ame.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class AstronautaRepositorioJSON implements AstronautaRepositorio{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public AstronautaRepositorioJSON(Configuracion config){
		this.nombreArchivo = nombreArchivo;
	}
	//Metodos
	@Override
	public List<Astronauta>getAll(){
		List<Astronauta> lista = new ArrayList<>();
		try{
			String contenido = Files.readString(Path.of(nombreArchivo));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
				for (JsonElement fila : datos){
					JsonObject campos = fila.getAsJsonObject();
					String nombre = campos.get("nombre").getAsString();
					String apellido = campos.get("apellido").getAsString();
					String altura = campos.get("altura").getAsString();
					String nacionalidad = campos.get("nacionalidad").getAsString();
					String peso = campos.get("peso").getAsString();
					String edad = campos.get("edad").getAsString();
					String fechaNacimiento = campos.get("fechaNacimiento").getAsString();
					
					Astronauta astronauta = new Astronauta(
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
			String mensaje = "Error al leer el archivo JSON" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
	@Override
	public boolean grabar (Astronauta astronauta){
		//TODO: Falta programar la grabacion de un astronauta en el archivo JSON
		return true;
	}
}