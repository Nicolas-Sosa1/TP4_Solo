package entidades;

public class TipoSeguros {
	
	public int idTipo;
	public String descirpcion;
	
	public TipoSeguros(){
		
	}
	

	public int getIdTipo() {
		return idTipo;
	}




	public void setIdTipo(int idTipo) {
		this.idTipo = idTipo;
	}




	public String getDescirpcion() {
		return descirpcion;
	}




	public void setDescirpcion(String descirpcion) {
		this.descirpcion = descirpcion;
	}




	@Override
	public String toString() {
		return "TipoSeguros [idTipo=" + idTipo + ", descirpcion=" + descirpcion + "]";
	}
	
	

	

}
