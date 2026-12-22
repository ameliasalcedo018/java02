package ame.aplicacion;

import ame.infraestructura.AstronautaRepositorioTXT;
import ame.infraestructura.AstronautaRepositorioJSON;
import ame.infraestructura.AstronautaRepositorioDB;
import ame.infraestructura.AstronautaRepositorio;
import ame.dominio.Configuracion;

public class AstronautaRepositorioFactory{
	public static AstronautaRepositorio get(Configuracion config){
	switch(config.getTipoEntrada()){
				case"TXT" -> {
					return new AstronautaRepositorioTXT (config);
				}
				case "JSON" -> {
					return new AstronautaRepositorioJSON (config);
				}
				case "DB" -> {
					return new AstronautaRepositorioDB (config);
				}
				default  -> {
					throw new RuntimeException("El tipo de archivo no esta contemplado");
				}
		}
	}
}