package ame;

import ame.dominio.Astronauta;
import ame.infraestructura.AstronautaRepositorioTXT;
import ame.infraestructura.AstronautaRepositorioJSON;
import ame.presentacion.AstronautaConsola;
import java.util.List;
import java.util.ArrayList;
import ame.presentacion.AstronautaVentana;

public class App{
	public static void main (String[] args){
			String nombreArchivo = args[0] ;
			int largoArchivo = nombreArchivo.length();
			int posicion = nombreArchivo.lastIndexOf(".");
			String tipoArchivo = nombreArchivo.substring(posicion+1,largoArchivo).toUpperCase();

			List<Astronauta> lista = new ArrayList<>();
			switch(tipoArchivo){
				case"TXT" -> {
					AstronautaRepositorioTXT repo = new AstronautaRepositorioTXT (nombreArchivo);
					lista = repo.getAll();
				}
				case "JSON" -> {
					AstronautaRepositorioJSON repo = new AstronautaRepositorioJSON (nombreArchivo);
					lista = repo.getAll();
				}
				default  -> {
					throw new RuntimeException("El tipo de archivo no esta contemplado");
				}
		}
		AstronautaVentana ventana = new AstronautaVentana("Tabla de Astronautas", 800,600);
		ventana.show(lista);
	} 
				
}

