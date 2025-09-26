package com.sierda.vlcskipper.util;

import java.util.Objects;
import java.util.Optional;

import com.sierda.vlcskipper.adapter.data.Folder;
import com.sierda.vlcskipper.adapter.data.PlayListItem;
import com.sierda.vlcskipper.adapter.data.PlaylistStatus;
import com.sierda.vlcskipper.adapter.data.VlcStatus;
import com.sierda.vlcskipper.data.Position;
import com.sierda.vlcskipper.data.ShowInfo;

public class SkipUtils {

  public static Position getPosition(VlcStatus status, ShowInfo show) {

    if (isChaptered(show)) {
      return getPositionByChapter(status, show);
    } else {
      return getPositionByTimeSkip(status, show);
    }
  }

  public static Position getPositionByChapter(VlcStatus status, ShowInfo show) {

    Integer currentChapter = status.getInformation().getChapter();

    if (currentChapter < show.getChapters().getFirst()) {
      return Position.BEFORE;
    } else if (currentChapter > show.getChapters().getLast()) {
      return Position.AFTER;
    } else {
      return Position.DURING;
    }
  }

  public static Position getPositionByTimeSkip(VlcStatus status, ShowInfo show) {

    if (status.getTime() < show.getSkipStart()) {
      return Position.BEFORE;
    } else if (status.getTime() > status.getLength() - show.getSkipEnd()) {
      return Position.AFTER;
    } else {
      return Position.DURING;
    }
  }

  public static Optional<String> getUriOfAPlaylistFile(PlaylistStatus playlistStatus) {

    if (Objects.isNull(playlistStatus.getFolders()) || playlistStatus.getFolders().isEmpty()) {
      return Optional.empty();
    }

    Folder folder = playlistStatus.getFolders().getFirst();

    if (Objects.isNull(folder.getChildren()) || folder.getChildren().isEmpty()) {
      return Optional.empty();
    }

    PlayListItem aVideo = folder.getChildren().getFirst();

    return Optional.of(aVideo.getUri());
  }

  public static boolean isChaptered(ShowInfo show) {

    return Objects.nonNull(show.getChapters()) && !show.getChapters().isEmpty();
  }
}
