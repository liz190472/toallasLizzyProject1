package com.mycompany.toallaslizzyproject1.api;

import com.mycompany.toallaslizzyproject1.dao.ProductoDAO;
import com.mycompany.toallaslizzyproject1.model.Producto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * En esta clase yo manejo los endpoints REST para los productos.
 * Aquí defino el CRUD: crear, listar, actualizar y eliminar.
 */
@Path("/producto")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    private final ProductoDAO productoDAO = new ProductoDAO();

    // 🔹 Registrar producto
    @POST
    @Path("/registro")
    public Response registrarProducto(Producto producto) {
        try {
            productoDAO.registrarProducto(producto);
            return Response.ok("{\"mensaje\":\"Producto registrado exitosamente\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Error al registrar producto: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    // 🔹 Listar productos
    @GET
    @Path("/listar")
    public Response listarProductos() {
        try {
            List<Producto> productos = productoDAO.listarProductos();
            return Response.ok(productos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Error al listar productos: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    // 🔹 Actualizar producto (PUT)
    @PUT
    @Path("/{id}")
    public Response actualizarProducto(@PathParam("id") int id, Producto producto) {
        try {
            Producto existente = productoDAO.obtenerProductoPorId(id);

            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\":\"Producto con ID " + id + " no encontrado\"}")
                        .build();
            }

            // Actualizo los campos del producto existente con los nuevos valores
            existente.setNombre(producto.getNombre());
            existente.setPrecio(producto.getPrecio());
            existente.setStock(producto.getStock());

            productoDAO.actualizarProducto(existente);

            return Response.ok("{\"mensaje\":\"Producto actualizado exitosamente\"}").build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Error al actualizar producto: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    // 🔹 Eliminar producto (DELETE)
    @DELETE
    @Path("/{id}")
    public Response eliminarProducto(@PathParam("id") int id) {
        try {
            Producto existente = productoDAO.obtenerProductoPorId(id);

            if (existente == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\":\"Producto con ID " + id + " no encontrado\"}")
                        .build();
            }

            productoDAO.eliminarProducto(existente);

            return Response.ok("{\"mensaje\":\"Producto eliminado exitosamente\"}").build();

        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Error al eliminar producto: " + e.getMessage() + "\"}")
                    .build();
        }
    }
}
