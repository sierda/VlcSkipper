package com.sierda.vlcskipper.config;

import org.springframework.context.annotation.Bean;

import com.fasterxml.jackson.databind.ObjectMapper;

import feign.codec.Decoder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class VlcAdapterConfig {

  private final ObjectMapper mapper;

  @Bean
  public Decoder decoder() {
    // Vlc uses text/plain for json responses
    return (response, type) -> {
      return mapper.readValue(response.body().asInputStream(), (Class<?>) type);
    };
  }
}
