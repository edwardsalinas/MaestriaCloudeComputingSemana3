package com.example.netflix.streaming.v1;

import java.util.ArrayList;
import java.util.List;

public final class MockCatalogRepository implements CatalogRepository {
  private final List<VideoMetadata> catalog;

  public MockCatalogRepository() {
    this.catalog = CatalogFixtures.defaultCatalog();
  }

  @Override
  public VideoMetadata findById(String videoId) {
    return catalog.stream()
        .filter(v -> v.getVideoId().equals(videoId))
        .findFirst()
        .orElse(null);
  }

  @Override
  public List<VideoMetadata> list(String genre, String language, int pageSize) {
    List<VideoMetadata> filtered = new ArrayList<>();
    for (VideoMetadata video : catalog) {
      boolean genreMatch = genre == null || genre.isEmpty() || video.getGenre().equalsIgnoreCase(genre);
      boolean languageMatch = language == null || language.isEmpty() || video.getLanguage().equalsIgnoreCase(language);
      if (genreMatch && languageMatch) {
        filtered.add(video);
      }
      if (filtered.size() >= pageSize) {
        break;
      }
    }
    return filtered;
  }
}
