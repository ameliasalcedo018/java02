package ame.infraestructura;

import java.sql.*;
import ame.dominio.Astronauta;
import ame.dominio.Configuracion;
import ame.infraestructura.AstronautaRepositorio;
import java.util.List;
import java.util.ArrayList;

public class AstronautaRepositorioDB implements AstronautaRepositorio{
	//Atributos
	private String DBUrl;
	private String DBUser;
	private String DBPassword;
	
	private String sqlConsulta = "select nombre, apellido, altura, nacionalidad, peso, edad, fechanacimiento from astronauta;";
	//Constructor
	public AstronautaRepositorioDB(Configuracion config) {
		this.DBUrl = config.getDBUrl();
		this.DBUser = config.getDBUser();
		this.DBPassword = config.getDBPassword();
	}
	
	//Métodos
	@Override 
	public List<Astronauta>getAll(){
		List<Astronauta> lista = new ArrayList<>();
		try{
			//Conectamos a la base de datos y crear un cursor
			Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
			Statement stm = conn.createStatement();
			ResultSet res = stm.executeQuery(sqlConsulta);
			
			while (res.next()) {
				Astronauta astronauta = new Astronauta (
				res.getString("nombre"),
				res.getString("apellido"),
				res.getString("altura"),
				res.getString("nacionalidad"),
				res.getString("peso"),
				res.getString("edad"),
				res.getString("fechanacimiento")
				);
				lista.add(astronauta);
			}
			return lista;
		}
			catch(Exception e){
			String mensaje = "Error al leer base de datos:" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}