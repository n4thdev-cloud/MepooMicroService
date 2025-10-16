
package modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

/**
 *
 * @author n4th
 */
@Entity
@Table(name = "usuarie")
public class Usuarie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long usuarie_id;
    private String nombre;
    private Boolean estade;
    private Date ultimo_acceso; // No debería exponerse en la API

    /**
     * @return the usuarie_id
     */
    public Long getUsuarie_id() {
        return usuarie_id;
    }

    /**
     * @param usuarie_id the usuarie_id to set
     */
    public void setUsuarie_id(Long usuarie_id) {
        this.usuarie_id = usuarie_id;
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

    /**
     * @return the ultimo_acceso
     */
    public Date getUltimo_acceso() {
        return ultimo_acceso;
    }

    /**
     * @param ultimo_acceso the ultimo_acceso to set
     */
    public void setUltimo_acceso(Date ultimo_acceso) {
        this.ultimo_acceso = ultimo_acceso;
    }
    
    
}
