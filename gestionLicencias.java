
package aplicacionlicenciaconduccion;

import java.io.ObjectInputStream;
import java.util.ArrayList;

/**
 *
 * @author camper
 */
public class gestionLicencias {
    
    private ArrayList<Licencia> licencias=new ArrayList<>();
    private final String ARCHIVO= "licencia.dat";
    
    public void cargar(){
        file f=new file (ARCHIVO);
        if(!f.exists()){
            return;
        }
        try(ObejctInputStream ois=new ObjectInputStream(new ObjectInputStream(ARCHIVO))){
            
        }
        catch(Exception e){
            
        }
            
      }
    public gestionLicencias(){
    }
}
