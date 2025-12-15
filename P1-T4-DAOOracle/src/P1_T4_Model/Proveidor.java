package model.Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class Proveidor {

	public String AdreçaFacturacio;
	public String cif;
	public int codiProveidor;
	public String personaContacte;
	public String raoSocial;
	public String telfContacte;

	public Proveidor(){

	}

	public String getAdreçaFacturacio(){
		return AdreçaFacturacio;
	}

	public String getcif(){
		return cif;
	}

	public int getcodiProveidor(){
		return codiProveidor;
	}

	public String getpersonaContacte(){
		return personaContacte;
	}

	public String getraoSocial(){
		return raoSocial;
	}

	public String gettelfContacte(){
		return telfContacte;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setAdreçaFacturacio(String newVal){
		AdreçaFacturacio = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcif(String newVal){
		cif = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiProveidor(int newVal){
		codiProveidor = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setpersonaContacte(String newVal){
		personaContacte = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setraoSocial(String newVal){
		raoSocial = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void settelfContacte(String newVal){
		telfContacte = newVal;
	}
}//end Proveidor