package com.example.netflix.streaming.v1;

import java.util.List;

public final class CatalogFixtures {
  private CatalogFixtures() {}

  public static List<VideoMetadata> defaultCatalog() {
    return List.of(
        buildVideo("vid-001", "Planet Earth", "Nature documentary", "documentary", "en", 3600, "2160p", "1080p"),
        buildVideo("vid-002", "Casa de Papel", "Heist thriller", "thriller", "es", 3000, "1080p", "720p"),
        buildVideo("vid-003", "Dark", "Sci-fi mystery", "sci-fi", "de", 3200, "1080p", "720p"));
  }

  private static VideoMetadata buildVideo(
      String id,
      String title,
      String description,
      String genre,
      String language,
      long durationSeconds,
      String... qualities) {
    VideoMetadata.Builder builder = VideoMetadata.newBuilder()
        .setVideoId(id)
        .setTitle(title)
        .setDescription(description)
        .setGenre(genre)
        .setLanguage(language)
        .setDurationSeconds(durationSeconds);
    for (String quality : qualities) {
      builder.addAvailableQualities(quality);
    }
    return builder.build();
  }
}
