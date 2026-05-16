package com.example.netflix.streaming.v1;

import java.util.List;
import java.util.logging.Logger;

public final class DualCatalogRepository implements CatalogRepository {
  private static final Logger LOGGER = Logger.getLogger(DualCatalogRepository.class.getName());
  private final CatalogRepository sourceOfTruth;
  private final CatalogRepository shadow;

  public DualCatalogRepository(CatalogRepository sourceOfTruth, CatalogRepository shadow) {
    this.sourceOfTruth = sourceOfTruth;
    this.shadow = shadow;
  }

  @Override
  public VideoMetadata findById(String videoId) {
    VideoMetadata sourceResult = sourceOfTruth.findById(videoId);
    try {
      VideoMetadata shadowResult = shadow.findById(videoId);
      if (!equalsNullable(sourceResult, shadowResult)) {
        LOGGER.warning("Dual mode mismatch in findById for video_id=" + videoId);
      }
    } catch (RuntimeException e) {
      LOGGER.warning("Dual mode shadow read failed in findById: " + e.getMessage());
    }
    return sourceResult;
  }

  @Override
  public List<VideoMetadata> list(String genre, String language, int pageSize) {
    List<VideoMetadata> sourceResult = sourceOfTruth.list(genre, language, pageSize);
    try {
      List<VideoMetadata> shadowResult = shadow.list(genre, language, pageSize);
      if (!sourceResult.equals(shadowResult)) {
        LOGGER.warning("Dual mode mismatch in list for genre=" + genre + ", language=" + language);
      }
    } catch (RuntimeException e) {
      LOGGER.warning("Dual mode shadow read failed in list: " + e.getMessage());
    }
    return sourceResult;
  }

  @Override
  public void close() {
    sourceOfTruth.close();
    shadow.close();
  }

  private static boolean equalsNullable(VideoMetadata left, VideoMetadata right) {
    if (left == null) {
      return right == null;
    }
    return left.equals(right);
  }
}
