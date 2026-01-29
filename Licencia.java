
package aplicacionlicenciaconduccion;

import java.io.Serializable;

/**
  @author camper
 */
public class Licencia implements Serializable{

    public Licencia(persona persona, String nombre, String categoria) {
        this.persona = persona;
        this.nombre = nombre;
        this.categoria = categoria;
    }

  
    private persona persona;
    private String nombre;
    private String categoria;
    
      @Override
    public String toString() {
        return "Licencia{" + "persona=" + persona + ", nombre=" + nombre + ", categoria=" + categoria + '}';
    }
    public persona getpersona(){
        return persona;
    }
    
}

