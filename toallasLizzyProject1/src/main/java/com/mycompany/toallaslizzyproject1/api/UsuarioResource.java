package com.mycompany.toallaslizzyproject1.api;

import com.mycompany.toallaslizzyproject1.dao.UsuarioDAO;
import com.mycompany.toallaslizzyproject1.model.Usuario;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

// Este recurso expone los endpoints REST de Usuario
@Path("/usuario")
public class UsuarioResource {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Endpoint para registrar usuario
    @POST
    @Path("/registro")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrarUsuario(Usuario usuario) {
        try {
            if (usuario == null || usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()) {
                return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"El nombre es obligatorio\"}").build();
            }
            if (usuario.getIdRol() == null || usuario.getIdRol() < 1) {
                return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"El idRol no es válido\"}").build();
            }
            if (usuario.getEmail() == null || !usuario.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"El correo electrónico no es válido\"}").build();
            }
            if (usuario.getPassword() == null || usuario.getPassword().length() < 6) {
                return Response.status(Response.Status.BAD_REQUEST).entity("{\"error\": \"La contraseña debe tener al menos 6 caracteres\"}").build();
            }

            usuarioDAO.guardar(usuario);
            String respuesta = String.format("{\"mensaje\": \"Registro exitoso\", \"usuario\": {\"nombre\": \"%s\", \"email\": \"%s\"}}",
                    usuario.getNombre(), usuario.getEmail());
            return Response.status(Response.Status.CREATED).entity(respuesta).build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Ocurrió un error inesperado\"}").build();
        }
    }

    // Endpoint para login
    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response loginUsuario(Usuario usuario) {
        try {
            Usuario usuarioAutenticado = usuarioDAO.obtenerPorEmailYPassword(usuario.getEmail(), usuario.getPassword());

            if (usuarioAutenticado != null) {
                String respuesta = String.format("{\"mensaje\": \"Login exitoso\", \"usuario\": {\"nombre\": \"%s\", \"email\": \"%s\"}}",
                        usuarioAutenticado.getNombre(), usuarioAutenticado.getEmail());
                return Response.ok(respuesta).build();
            } else {
                return Response.status(Response.Status.UNAUTHORIZED).entity("{\"error\": \"Credenciales incorrectas\"}").build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Error interno al procesar el login\"}").build();
        }
    }

    // Endpoint para listar todos los usuarios
    @GET
    @Path("/listar")
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarUsuarios() {
        try {
            // Obtengo todos los usuarios
            java.util.List<Usuario> usuarios = usuarioDAO.listarTodos();

            // Convierto la lista a JSON manualmente
            StringBuilder json = new StringBuilder();
            json.append("[");
            for (int i = 0; i < usuarios.size(); i++) {
                Usuario u = usuarios.get(i);
                json.append(String.format("{\"id\": %d, \"nombre\": \"%s\", \"email\": \"%s\", \"idRol\": %d}",
                        u.getId(), u.getNombre(), u.getEmail(), u.getIdRol()));
                if (i < usuarios.size() - 1) json.append(",");
            }
            json.append("]");

            // Imprimir en consola
            System.out.println(json.toString());

            return Response.ok(json.toString()).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Ocurrió un error al listar los usuarios\"}").build();
        }
    }

    // Endpoint para modificar un usuario
    @PUT
    @Path("/modificar/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response modificarUsuario(@PathParam("id") Integer id, Usuario usuario) {
        try {
            Usuario actualizado = usuarioDAO.actualizar(id, usuario);
            if (actualizado != null) {
                String respuesta = String.format("{\"mensaje\": \"Usuario actualizado\", \"usuario\": {\"id\": %d, \"nombre\": \"%s\", \"email\": \"%s\", \"idRol\": %d}}",
                        actualizado.getId(), actualizado.getNombre(), actualizado.getEmail(), actualizado.getIdRol());

                // Imprimir en consola
                System.out.println(respuesta);

                return Response.ok(respuesta).build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Usuario no encontrado\"}").build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Ocurrió un error al modificar el usuario\"}").build();
        }
    }
}
