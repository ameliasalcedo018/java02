package ame.presentacion;

import ame.dominio.Astronauta;
import java.util.List;

public class AstronautaConsola implements AstronautaSalida {
	public void show(List<Astronauta> lista){
		int contador = 0;
		for(Astronauta astronauta : lista) {
			contador++;
			System.out.println(" " + contador + ")" +
								" " + astronauta.getNombre() +
								" " + astronauta.getApellido() +
								" " + astronauta.getAltura() +
								" " + astronauta.getNacionalidad() +
								" " + astronauta.getPeso() +
								" " + astronauta.getEdad() +
								" " + astronauta.getFechaNacimiento() 
								);
		}
	}
}