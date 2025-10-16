

package DAO;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import modelo.Usuarie;

/**
 *
 * @author n4th
 */
@Stateless
public class UsuarieDAOImpl implements UsuarieDAO {

    @PersistenceContext(unitName = "usuariePU")
    private EntityManager em;
    
    @Override
    public List<Usuarie> listarUsuaries() {
        return em.createQuery("SELECT u FROM Usuarie u", Usuarie.class).getResultList();
    }
    
}
