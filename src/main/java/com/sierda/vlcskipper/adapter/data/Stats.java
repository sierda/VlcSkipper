package com.sierda.vlcskipper.adapter.data;

import jakarta.annotation.Generated;
import lombok.Data;

@Data
@Generated("jsonschema2pojo")
public class Stats {

  public Double inputbitrate;
  public Integer sentbytes;
  public Integer lostabuffers;
  public Integer averagedemuxbitrate;
  public Integer readpackets;
  public Integer demuxreadpackets;
  public Integer lostpictures;
  public Integer displayedpictures;
  public Integer sentpackets;
  public Long demuxreadbytes;
  public Double demuxbitrate;
  public Integer playedabuffers;
  public Integer demuxdiscontinuity;
  public Integer decodedaudio;
  public Integer sendbitrate;
  public Long readbytes;
  public Integer averageinputbitrate;
  public Integer demuxcorrupted;
  public Integer decodedvideo;

}