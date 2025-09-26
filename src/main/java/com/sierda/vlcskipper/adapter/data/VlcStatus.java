package com.sierda.vlcskipper.adapter.data;

import java.util.List;

import jakarta.annotation.Generated;
import lombok.Data;

@Data
@Generated("jsonschema2pojo")
public class VlcStatus {

  public Boolean fullscreen;
  public Stats stats;
  public String aspectratio;
  public Integer seekSec;
  public Integer apiversion;
  public Integer currentplid;
  public Integer time;
  public Integer volume;
  public Integer length;
  public Boolean random;
  public AudioFilters audiofilters;
  public Information information;
  public Integer rate;
  public VideoEffects videoeffects;
  public String state;
  public Boolean loop;
  public String version;
  public Double position;
  public Integer audiodelay;
  public Boolean repeat;
  public Integer subtitledelay;
  public List<Object> equalizer;

}