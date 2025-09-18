package entidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class SegurosDao {
	
	
	private String host = "jdbc:mysql://localhost:3306/";

	
	private String user = "root";

	
	private String pass = "ROOT";

	
	private String dbName = "segurosgroup";
	
	
	public Integer obtenerSiguienteId() {
        String sql = "SELECT AUTO_INCREMENT " +
                     "FROM information_schema.TABLES " +
                     "WHERE TABLE_SCHEMA = ? AND TABLE_NAME = 'seguros'";
        Integer next = null;

        try (Connection cn = DriverManager.getConnection(host + dbName, user, pass);
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, dbName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) next = rs.getInt("AUTO_INCREMENT");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return next; 
    }
	
	
	public int agregarSeguro(Seguros seguro) {
		
		
		   try {
		        Class.forName("com.mysql.cj.jdbc.Driver");
		    } catch (ClassNotFoundException e) {
		        e.printStackTrace();
		        return 0;
		    }
		

		Connection cn =null;
		int filas = 0;
		PreparedStatement pst = null;
		
		try {
			
			cn = DriverManager.getConnection(host+dbName,user,pass);
			
		    String sql = "INSERT INTO seguros (descripcion, idTipo, costoContratacion, costoAsegurado) "
		               + "VALUES (?, ?, ?, ?)";

		    pst = cn.prepareStatement(sql);

		    pst.setString(1, seguro.getDescripcion());
		    pst.setInt(2, seguro.getIdTipo());
		    pst.setDouble(3, seguro.getCostoContratacion());
		    pst.setDouble(4, seguro.getCostoAsegurado());

		    filas = pst.executeUpdate();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return filas;
	}
	
	
	public ArrayList<Seguros> obtenerTodosLosSeguros() {
	    ArrayList<Seguros> lista = new ArrayList<>();
	    try { Class.forName("com.mysql.cj.jdbc.Driver"); } 
	    catch (ClassNotFoundException e) { e.printStackTrace(); return lista; }

	    String sql = "SELECT idSeguro, descripcion, idTipo, costoContratacion, costoAsegurado FROM seguros";

	    try (Connection cn = DriverManager.getConnection(host + dbName, user, pass);
	         PreparedStatement ps = cn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            Seguros s = new Seguros();
	            s.setIdSeguros(rs.getInt("idSeguro"));
	            s.setDescripcion(rs.getString("descripcion"));
	            s.setIdTipo(rs.getInt("idTipo"));
	            s.setCostoContratacion(rs.getDouble("costoContratacion"));
	            s.setCostoAsegurado(rs.getDouble("costoAsegurado"));
	            lista.add(s);
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	    return lista;
	}




}
