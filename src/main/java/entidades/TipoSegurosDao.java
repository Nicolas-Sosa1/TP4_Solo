package entidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class TipoSegurosDao {
	
	
	private String host = "jdbc:mysql://localhost:3306/";

	
	private String user = "root";

	
	private String pass = "ROOT";

	
	private String dbName = "segurosgroup";
	
	public TipoSegurosDao() {
		
	}
	
	public ArrayList<TipoSeguros> obtenerTipos() {
		
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    }
		
		
        ArrayList<TipoSeguros> lista = new ArrayList<>();

        try {
            Connection cn = DriverManager.getConnection(host + dbName, user, pass);
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery("SELECT IdTipo, Descripcion FROM TipoSeguros");

            while (rs.next()) {
                TipoSeguros ts = new TipoSeguros();
                ts.setIdTipo(rs.getInt("IdTipo"));
                ts.setDescirpcion(rs.getString("Descripcion"));
                lista.add(ts);
            }

            cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
	
	


