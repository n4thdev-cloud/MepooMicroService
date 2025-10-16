
package Mappers;

import DTO.UsuarieDTO;
import modelo.Usuarie;

/**
 *
 * @author n4th
 */
public class usuarieMapper {
    
    public static UsuarieDTO nombreEstade(Usuarie usuarie){
        return new UsuarieDTO(usuarie.getNombre(), usuarie.getEstade());
    }
    
}
