

package servicios;

import DAO.UsuarieDAO;
import DTO.UsuarieDTO;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author n4th
 */
@Stateless
public class UsuarieServicie {
    
    @Inject
    private UsuarieDAO usuarieImpl;
    
    public List<UsuarieDTO> ListarUsuaries(){
        return usuarieImpl.listarUsuaries().stream().map(u -> new UsuarieDTO(u.getNombre(), u.getEstade()))
                .collect(Collectors.toList());
    }
    
}
