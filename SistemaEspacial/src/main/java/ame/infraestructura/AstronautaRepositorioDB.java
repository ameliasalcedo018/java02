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
	private String sqlConsultaPorNombre = "select 1 from astronauta where nombre = ? ;" ;
	private String sqlInsert= "insert into astronauta values(?,?,?,?,?,?,?);" ;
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
	
	//Consulta si exite un nombre en la tabla astronauta
	private boolean existe(String nombre){
		try {
			Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
			PreparedStatement stm = conn.prepareStatement(sqlConsultaPorNombre);
			stm.setString(1,nombre);
			ResultSet res = stm.executeQuery();
			return res.next();
		}
		catch(Exception e){
			String mensaje = "Error al consultar si existe un nombre en la base:" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
	//Operación de insert a la tabla de AstronautaRepositorio
	public boolean grabar(Astronauta astronauta){
		//Validar si ya existe el nombre del astronauta
		if (existe(astronauta.getNombre())){
			throw new RuntimeException("Error: El nombre del astronauta ya existe.");
		}
		//Insertar el astronauta
		try {
			Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
			PreparedStatement stm = conn.prepareStatement(sqlInsert);
			stm.setString(1,astronauta.getNombre());
			stm.setString(2,astronauta.getApellido());
			stm.setString(3,astronauta.getAltura());
			stm.setString(4,astronauta.getNacionalidad());
			stm.setBigDecimal(5,astronauta.getPeso());
			stm.setInt(6,astronauta.getEdad());
			stm.setDate(7, Date.valueOf(astronauta.getFechaNacimiento()));
			int noFilas = stm.executeUpdate();
			return noFilas > 0;
		}
		catch(Exception e){
			String mensaje = "Error al insertar el astronauta en la base:" + e.getMessage();
			throw new RuntimeException(mensaje, e);
		}
	}
}