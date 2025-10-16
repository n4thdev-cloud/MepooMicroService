
package DTO;

/**
 *
 * @author n4th
 */
public class UsuarieDTO {
    private String nombre;
    private Boolean estade;
    
    public UsuarieDTO(){}
    
    public UsuarieDTO(String nombre, Boolean estade){
        this.nombre = nombre;
        this.estade = estade;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the estade
     */
    public Boolean getEstade() {
        return estade;
    }

    /**
     * @param estade the estade to set
     */
    public void setEstade(Boolean estade) {
        this.estade = estade;
    }
    
    
    
    
}
