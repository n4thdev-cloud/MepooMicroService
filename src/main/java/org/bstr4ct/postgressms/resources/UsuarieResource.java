
package org.bstr4ct.postgressms.resources;

import DTO.UsuarieDTO;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import servicios.UsuarieServicie;

@Path("/usuarie")
public class UsuarieResource {
    
    @Inject UsuarieServicie usuarieServicie;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<UsuarieDTO> listarUsuarios() {
        return usuarieServicie.ListarUsuaries();
        
//        return Response.ok(
//            new String[]{"Ane", "Luise", "Carles"}
//        ).build();
        //http://localhost:8080/postgressMs/resources/usuarios
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response crearUsuario(String nombre) {
        return Response.ok("{\"mensaje\":\"Usuario " + nombre + " creado\"}").build();
        //curl -X POST -H "Content-Type: application/json" -d "\"Maria\"" http://localhost:8080/postgressMs/resources/usuarios
    }
}