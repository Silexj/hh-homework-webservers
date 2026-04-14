package hh.school.homework.resource;

import hh.school.homework.dao.ProductDao;
import hh.school.homework.dto.ProductCreationDto;
import hh.school.homework.model.Product;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/product")
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {

  private final ProductDao productDao;

  @Inject
  public ProductResource(ProductDao productDao) {
    this.productDao = productDao;
  }


  @GET
  @Path("/stat")
  public Response getProductStat() {
    return Response.ok(productDao.getStat()).build();
  }

  @GET
  @Path("/{id}")
  public Response getProduct(@PathParam("id") Integer id) {
    Product product = productDao.getProductById(id);
    if (product.id() == -1) {
      return Response.status(Response.Status.NOT_FOUND).entity("No such product").build();
    }
    return Response.ok(product).build();
  }

  @GET
  @Path("/all")
  public Response getAllProducts() {
    return Response.ok(productDao.getProducts()).build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  public Response addProduct(ProductCreationDto productCreationDto) {
    Product product = productDao.addProduct(productCreationDto);
    return Response.status(Response.Status.CREATED).entity(product).build();
  }
}
