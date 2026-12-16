package ame.presentacion;

import ame.dominio.Planeta;
import java.util.List;

public class PlanetaConsola {
	//Atributos
	//Constructor
	//Métodos
	public void show(List<Planeta> lista){
		int contador = 0;
		for(Planeta planeta : lista) {
			contador++;
			System.out.println(" " + contador + ")" +
								" " + planeta.getNombre() +
								" " + planeta.getTipo() +
								" " + planeta.getDiametro() );
		}
	}
}