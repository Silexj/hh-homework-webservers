package hh.school.homework;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Provider

public class RequestFilter implements ContainerRequestFilter {
  private static final Logger log = LoggerFactory.getLogger(RequestFilter.class);

  @Override
  public void filter(ContainerRequestContext containerRequestContext) throws IOException {
    String uri = containerRequestContext.getUriInfo().getPath();
    String method = containerRequestContext.getMethod();;
    log.info("Request: {} {}", uri, method);

    String user = containerRequestContext.getHeaderString("User-agent");
    log.info("User info: {}", user);
  }
}
