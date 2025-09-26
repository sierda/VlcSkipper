package com.sierda.vlcskipper.adapter.data;

import java.util.List;
import jakarta.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@Generated("jsonschema2pojo")
public class PlaylistStatus {

  public String ro;
  public String type;
  public String name;
  public String id;

  @JsonProperty("children")
  public List<Folder> folders;
}