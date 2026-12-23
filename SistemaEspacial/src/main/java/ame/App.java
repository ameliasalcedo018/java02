package ame;

import ame.dominio.Astronauta;
import ame.dominio.Configuracion;
import ame.infraestructura.AstronautaRepositorio;
import ame.aplicacion.AstronautaRepositorioFactory;
import ame.presentacion.AstronautaVentana;
import java.util.List;
import java.util.ArrayList;

public class App{
	public static void main (String[] args){
			Configuracion config = new Configuracion();
			AstronautaRepositorio repo = AstronautaRepositorioFactory.get(config);
			List<Astronauta> lista = repo.getAll();
		AstronautaVentana ventana = new AstronautaVentana(repo,"Lista de Astronautas", 800,600);
		ventana.show(lista);
	} 
				
}

