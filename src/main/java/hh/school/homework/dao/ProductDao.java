package hh.school.homework.dao;

import hh.school.homework.dto.ProductCreationDto;
import hh.school.homework.dto.ProductStatDto;
import hh.school.homework.model.Product;
import jakarta.inject.Singleton;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Singleton
public class ProductDao {
  private final Map<Integer, Product> table = new HashMap<>();
  private int prodId = 0;

  public ProductDao() {
    addProduct(new ProductCreationDto("iPhone"));
    addProduct(new ProductCreationDto("MacBook"));
    addProduct(new ProductCreationDto("iMac"));
    addProduct(new ProductCreationDto("AppleWatch"));
    addProduct(new ProductCreationDto("AirPods"));
  }

  public ProductStatDto getStat() {
    return new ProductStatDto(table.size());
  }

  public Product getProductById(Integer id) {
    if (table.containsKey(id)) {
      return table.get(id);
    }
    return new Product(-1, "Product does not exist.");
  }

  public Collection<Product> getProducts() {
    return table.values();
  }

  public Product addProduct(ProductCreationDto productCreationDto) {
    int id = prodId++;
    Product product = new Product(id, productCreationDto.name());
    table.put(id, product);
    return product;
  }
}
