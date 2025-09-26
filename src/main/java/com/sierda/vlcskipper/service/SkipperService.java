package com.sierda.vlcskipper.service;

import java.util.Objects;
import java.util.Optional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.sierda.vlcskipper.adapter.VlcAdapter;
import com.sierda.vlcskipper.adapter.data.PlaylistStatus;
import com.sierda.vlcskipper.adapter.data.VlcStatus;
import com.sierda.vlcskipper.config.AppConfig;
import com.sierda.vlcskipper.data.Position;
import com.sierda.vlcskipper.data.ShowInfo;
import com.sierda.vlcskipper.util.SkipUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Service
@Slf4j
public class SkipperService {

  private final VlcAdapter vlcAdapter;
  private final AppConfig showsConfig;

  @Scheduled(fixedDelayString = "${app.vlc.refreshInterval}", initialDelayString = "${app.vlc.initialDelay}")
  public void loop() {

    VlcStatus status = vlcAdapter.getStatus();
    PlaylistStatus playlistStatus = vlcAdapter.getPlaylistStatus();

    if (Objects.isNull(status.getInformation())) {
      return;
    }

    String fileName = status.getInformation().getCategory().getMeta().getFilename();
    Optional<ShowInfo> search = showsConfig.getShows().stream()
        .filter(s -> fileName.contains((s.getTitle())))
        .findFirst();

    if (search.isEmpty()) {

      // Try playlist
      Optional<String> uri = SkipUtils.getUriOfAPlaylistFile(playlistStatus);

      if (uri.isPresent()) {
        search = showsConfig.getPlaylists().stream()
            .filter(s -> uri.get().contains(s.getTitle()))
            .findFirst();
      }
    }

    if (search.isEmpty()) {
      return;
    }

    ShowInfo show = search.get();
    Position position = SkipUtils.getPosition(status, show);

    switch (position) {
      case BEFORE:
        if (SkipUtils.isChaptered(show)) {
          vlcAdapter.skipToChapter(show.getChapters().getFirst());
        } else {
          vlcAdapter.seek(show.getSkipStart());
        }
        break;
      case DURING:
        return;
      case AFTER:
        vlcAdapter.next();
        break;
      case NA:
        return;
    }
  }
}
