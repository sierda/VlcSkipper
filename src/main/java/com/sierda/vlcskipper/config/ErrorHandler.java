package com.sierda.vlcskipper.config;

import java.net.ConnectException;
import java.util.Objects;

import org.springframework.boot.task.ThreadPoolTaskSchedulerCustomizer;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class ErrorHandler implements ThreadPoolTaskSchedulerCustomizer {

  @Override
  public void customize(ThreadPoolTaskScheduler taskScheduler) {
    taskScheduler.setErrorHandler(e -> {
      if (e instanceof FeignException) {
        if (Objects.nonNull(e.getCause()) && e.getCause().getClass().equals(ConnectException.class))
          return; //VLC is probably just closed
      }
      log.info(e.toString());
    });
  }
}
