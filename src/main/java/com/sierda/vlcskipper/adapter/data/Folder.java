package com.sierda.vlcskipper.adapter.data;

import java.util.List;
import jakarta.annotation.Generated;

import lombok.Data;

@Data
@Generated("jsonschema2pojo")
public class Folder {

  public String ro;
  public String type;
  public String name;
  public String id;
  public List<PlayListItem> children;
}