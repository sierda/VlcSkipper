package com.sierda.vlcskipper.config;

import java.time.Duration;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import com.sierda.vlcskipper.data.ShowInfo;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "app")
@Data
public class AppConfig {

  /**
   * For shows where we search via fileName
   */
  private List<ShowInfo> shows;

  /**
   * For shows where we search the filePath
   */
  private List<ShowInfo> playlists;
  
  private Vlc vlc;

  @Getter
  @Setter
  public static class Vlc {

    /**
     * Host:port of vlc instance
     */
    private String host;

    /**
     * time between refreshes
     */
    private Duration refreshInterval;

    /**
     * time to wait before first refresh
     */
    private Duration initialDelay = Duration.ZERO;
  }
}
