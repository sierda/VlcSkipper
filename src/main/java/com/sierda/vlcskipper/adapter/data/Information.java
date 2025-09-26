package com.sierda.vlcskipper.adapter.data;

import java.util.List;

import jakarta.annotation.Generated;
import lombok.Data;

@Data
@Generated("jsonschema2pojo")
public class Information {

  public Integer chapter;
  public List<Integer> chapters;
  public Integer title;
  public Category category;
  public List<Integer> titles;

}