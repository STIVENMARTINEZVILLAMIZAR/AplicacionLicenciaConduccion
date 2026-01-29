
package aplicacionlicenciaconduccion;

/**
  @author camper
 */
public class persona {
    private  String cedula , nombre;
    private int edad;
    
    public persona(String cedula, String nombre, int edad){
        this.cedula=cedula;
        this.nombre=nombre;
        this.edad=edad;
       
    }

    @Override
    public String toString() {
        return "persona{" + "cedula=" + cedula + ", nombre=" + nombre + ", edad=" + edad + '}';
    }
    
    public String getCedula(){
        return cedula;
    }
    
}
