package ame.infraestructura;

import ame.dominio.Astronauta;
import java.util.List;

public interface AstronautaRepositorio {
	public List<Astronauta> getAll();
	public boolean grabar(Astronauta astronauta);
}