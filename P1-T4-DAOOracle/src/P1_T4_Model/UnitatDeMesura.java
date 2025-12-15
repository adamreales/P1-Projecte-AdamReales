package P1_T4_Model;


/**
 * @author Adam
 * @version 1.0
 * @created 23-oct.-2025 16:24:33
 */
public class UnitatDeMesura {

	public int codiMesura;
	public String nom;

	public UnitatDeMesura(){

	}

	public int getcodiMesura(){
		return codiMesura;
	}

	public String getnom(){
		return nom;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setcodiMesura(int newVal){
		codiMesura = newVal;
	}

	/**
	 * 
	 * @param newVal
	 */
	public void setnom(String newVal){
		nom = newVal;
	}

        @Override
        public String toString() {
            return "UnitatDeMesura{" + "codiMesura=" + codiMesura + ", nom=" + nom + '}';
        }


        
}//end UnitatDeMesura