package com.sierda.vlcskipper.adapter;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sierda.vlcskipper.adapter.data.PlaylistStatus;
import com.sierda.vlcskipper.adapter.data.VlcStatus;
import com.sierda.vlcskipper.config.VlcAdapterConfig;

@FeignClient(name = "VlcAdapter", url = "${app.vlc.host}", configuration = VlcAdapterConfig.class)
public interface VlcAdapter {

  @GetMapping(value = "/requests/status.json", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus getStatus();

  @GetMapping(value = "/requests/playlist.json", produces = MediaType.TEXT_PLAIN_VALUE)
  public PlaylistStatus getPlaylistStatus();

  @GetMapping(value = "/requests/status.json?command=chapter&val={chapter}", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus skipToChapter(@PathVariable("chapter") Integer chapter);

  @GetMapping(value = "/requests/status.json?command=seek&val={seconds}", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus seek(@PathVariable("seconds") Integer seconds);

  @GetMapping(value = "/requests/status.json?command=pl_next", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus next();

  @GetMapping(value = "/requests/status.json?command={command}", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus executeCommand(@PathVariable("command") String command);

  @GetMapping(value = "/requests/status.json?command={command}&val={value}", produces = MediaType.TEXT_PLAIN_VALUE)
  public VlcStatus executeCommandWithParameter(@PathVariable("command") String command, @PathVariable("value") String value);
}
