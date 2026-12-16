package ame.infraestructura;

import ame.dominio.Astronauta;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class AstronautaRepositorioJSON{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public AstronautaRepositorioJSON(String nombreArchivo){
		this.nombreArchivo = nombreArchivo;
	}
	//Metodos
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
}