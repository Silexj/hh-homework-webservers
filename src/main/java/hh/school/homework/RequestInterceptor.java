package hh.school.homework;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Provider
public class RequestInterceptor implements ReaderInterceptor {
  private static final Logger log = LoggerFactory.getLogger(RequestInterceptor.class);

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext readerInterceptorContext) throws IOException, WebApplicationException {
    InputStream stream = readerInterceptorContext.getInputStream();

    byte[] bytes = stream.readAllBytes();
    String body = new String(bytes, StandardCharsets.UTF_8);
    log.info("Request body: {}", body);
    readerInterceptorContext.setInputStream(new ByteArrayInputStream(bytes));
    return readerInterceptorContext.proceed();
  }
}
