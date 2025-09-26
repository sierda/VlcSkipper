package com.sierda.vlcskipper.data;

import java.util.List;

import lombok.Data;

@Data
public class ShowInfo {

  /**
   * String to search
   */
  private String title;

  /**
   * List of chapters we want to watch
   */
  private List<Integer> chapters;

  /**
   * Number of seconds to skip at start of show
   */
  private Integer skipStart;

  /**
   * Number of seconds to skip at end of show
   */
  private Integer skipEnd;
}
