package hh.school.homework.resource;

import hh.school.homework.dao.ProductDao;
import hh.school.homework.dto.ProductCreationDto;
import hh.school.homework.dto.ProductStatDto;
import hh.school.homework.model.Product;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class ProductResourceTest extends JerseyTest {

  @Override
  public Application configure() {
    ResourceConfig config = new ResourceConfig();
    config.register(ProductResource.class);
    ProductDao productDao = new ProductDao();
    config.register(new AbstractBinder() {
      @Override
      protected void configure() {
        bind(productDao).to(ProductDao.class);
      }
    });
    return config;
  }

  @Test
  public void shouldReturnAllProducts() {
    Collection<Product> products = target("/product/all")
        .request()
        .get(new GenericType<>(){});

    assertEquals(5, products.size());
  }

  @Test
  public void shouldReturnSecondIdProduct() {
    Product product = target("/product/2")
        .request()
        .get(Product.class);
    assertEquals(2, product.id());
  }

  @Test
  public void shouldReturnStat() {
    ProductStatDto productStat = target("/product/stat")
        .request()
        .get(ProductStatDto.class);
    assertEquals(5, productStat.count());
  }

  @Test
  public void shouldAddProduct() {
    ProductCreationDto productCreation = new ProductCreationDto("AirTag");
    Response response = target("/product")
        .request()
        .post(Entity.json(productCreation));
    assertEquals(201, response.getStatus());
    assertEquals(6, target("/product/stat")
        .request()
        .get(ProductStatDto.class)
        .count());
  }

  @Test
  public void shouldResponseNotFoundWhenProduct() {
    Response response = target("/product/10")
        .request()
        .get();

    assertEquals(404, response.getStatus());
  }
}