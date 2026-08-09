package com.inventario.api.resource;

import com.inventario.api.dao.ProductoDAO;
import com.inventario.api.model.Producto;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.sql.SQLException;
import java.util.List;

@Path("/productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {
    private final ProductoDAO dao = new ProductoDAO();

    @GET
    public Response listar() {
        try {
            List<Producto> lista = dao.listar();
            return Response.ok(lista).build();
        } catch (SQLException e) {
            return error(Response.Status.INTERNAL_SERVER_ERROR, "No fue posible consultar los productos.");
        }
    }

    @GET
    @Path("/{id}")
    public Response buscar(@PathParam("id") int id) {
        try {
            Producto p = dao.buscar(id);
            return p == null
                ? error(Response.Status.NOT_FOUND, "Producto no encontrado.")
                : Response.ok(p).build();
        } catch (SQLException e) {
            return error(Response.Status.INTERNAL_SERVER_ERROR, "Error consultando el producto.");
        }
    }

    @POST
    public Response crear(Producto p, @Context UriInfo uriInfo) {
        if (p == null || p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            return error(Response.Status.BAD_REQUEST, "El nombre del producto es obligatorio.");
        }
        if (p.getCantidad() < 0 || p.getPrecio() < 0) {
            return error(Response.Status.BAD_REQUEST, "Cantidad y precio no pueden ser negativos.");
        }
        try {
            int id = dao.crear(p);
            p.setId(id);
            return Response.created(
                uriInfo.getAbsolutePathBuilder().path(String.valueOf(id)).build()
            ).entity(p).build();
        } catch (SQLException e) {
            return error(Response.Status.INTERNAL_SERVER_ERROR, "No fue posible registrar el producto.");
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") int id, Producto p) {
        if (p == null || p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            return error(Response.Status.BAD_REQUEST, "El nombre del producto es obligatorio.");
        }
        try {
            if (!dao.actualizar(id, p)) {
                return error(Response.Status.NOT_FOUND, "Producto no encontrado.");
            }
            p.setId(id);
            return Response.ok(p).build();
        } catch (SQLException e) {
            return error(Response.Status.INTERNAL_SERVER_ERROR, "No fue posible actualizar el producto.");
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") int id) {
        try {
            if (!dao.eliminar(id)) {
                return error(Response.Status.NOT_FOUND, "Producto no encontrado.");
            }
            return Response.ok("{\"mensaje\":\"Producto eliminado correctamente.\"}").build();
        } catch (SQLException e) {
            return error(Response.Status.INTERNAL_SERVER_ERROR, "No fue posible eliminar el producto.");
        }
    }

    private Response error(Response.Status status, String mensaje) {
        return Response.status(status)
                .entity(new ErrorResponse(mensaje))
                .build();
    }

    public static class ErrorResponse {
        private final String error;
        public ErrorResponse(String error) { this.error = error; }
        public String getError() { return error; }
    }
}
