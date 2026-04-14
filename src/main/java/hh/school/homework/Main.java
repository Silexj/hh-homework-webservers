package hh.school.homework;

import hh.school.homework.dao.ProductDao;
import hh.school.homework.resource.ProductResource;
import org.eclipse.jetty.ee11.servlet.ServletContextHandler;
import org.eclipse.jetty.ee11.servlet.ServletHolder;
import org.eclipse.jetty.server.Server;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletContainer;

public class Main {
  public static void main(String[] args) throws Exception {
    Server server = new Server(8080);

    ServletContextHandler context = new ServletContextHandler();
    ResourceConfig config = new ResourceConfig();
    config.register(ProductResource.class);

    ProductDao productDao = new ProductDao();

    config.register(new AbstractBinder() {
      @Override
      protected void configure() {
        bind(productDao).to(ProductDao.class);
      }
    });
    config.packages("hh.school.homework");

    ServletContainer servletContainer = new ServletContainer(config);
    ServletHolder servletHolder = new ServletHolder(servletContainer);

    context.addServlet(servletHolder, "/*");

    server.setHandler(context);

    try {
      server.start();
      server.join();
    }
    finally{
      server.destroy();
    }
  }

}
