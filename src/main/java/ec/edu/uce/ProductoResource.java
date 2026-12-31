package ec.edu.uce;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

    @Path("/productos")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public class ProductoResource {

    @POST
    @Transactional
    public Response crear(Producto p) {
        p.persist();
        return Response.status(Response.Status.CREATED)
                .entity(new ApiResponse<>(p))
                .build();
    }

    @GET
    public Response listar() {
        List<Producto> lista = Producto.listAll();
        return Response.ok(new ApiResponse<>(lista)).build();
    }

    @GET
    @Path("/{id}")
    public Response obtener(@PathParam("id") Long id) {
        Producto p = Producto.findById(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiResponse<>("Producto no encontrado"))
                    .build();
        }
        return Response.ok(new ApiResponse<>(p)).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response actualizar(@PathParam("id") Long id, Producto datos) {
        Producto p = Producto.findById(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiResponse<>("Producto no encontrado"))
                    .build();
        }
        p.nombre = datos.nombre;
        p.descripcion = datos.descripcion;
        p.precio = datos.precio;
        p.stock = datos.stock;
        p.categoria = datos.categoria;
        return Response.ok(new ApiResponse<>(p)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {
        boolean eliminado = Producto.deleteById(id);
        if (!eliminado) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ApiResponse<>("Producto no encontrado"))
                    .build();
        }
        return Response.ok(new ApiResponse<>("Eliminado correctamente")).build();
    }
}