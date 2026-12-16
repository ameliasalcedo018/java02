package ame.infraestructura;

import ame.dominio.Planeta;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class PlanetaRepositorioJSON{
	//Atributos
	private String nombreArchivo;
	//Constructor
	public PlanetaRepositorioJSON(String nombreArchivo){
		this.nombreArchivo = nombreArchivo;
	}
	//Metodos
	public List<Planeta>getAll(){
		List<Planeta> lista = new ArrayList<>();
		try{
			String contenido = Files.readString(Path.of(nombreArchivo));
			JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
				for (JsonElement elemento : datos){
					JsonObject fila = elemento.getAsJsonObject();
					String nombre = fila.get("nombre").getAsString();
					String tipo = fila.get("tipo").getAsString();
					String diametro= fila.get("diametro").getAsString();
					
					Planeta planeta = new Planeta(nombre,tipo,diametro);
					lista.add(planeta);
			}
			return lista;
		}
		catch(Exception e){
			String mensaje = "Error al leer el archivo JSON" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}