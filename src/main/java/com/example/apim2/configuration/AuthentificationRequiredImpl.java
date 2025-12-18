package com.example.apim2.configuration;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Response;

import java.io.IOException;

@AuthenticationRequired
public class AuthentificationRequiredImpl implements ContainerRequestFilter {

  @Override
  public void filter(ContainerRequestContext containerRequestContext) throws IOException {
    if(containerRequestContext.getHeaders().containsKey("Authentication"))
      return;
    containerRequestContext.abortWith(Response.status(401).build());
  }
}
