package com.example.netflix.streaming.v1;

import io.grpc.stub.StreamObserver;
import java.util.List;

public final class CatalogServiceImpl extends CatalogServiceGrpc.CatalogServiceImplBase {

  private static final List<VideoMetadata> CATALOG = List.of(
      buildVideo("vid-001", "Planet Earth", "Nature documentary", "documentary", "en", 3600, "2160p", "1080p"),
      buildVideo("vid-002", "Casa de Papel", "Heist thriller", "thriller", "es", 3000, "1080p", "720p"),
      buildVideo("vid-003", "Dark", "Sci-fi mystery", "sci-fi", "de", 3200, "1080p", "720p"));

  @Override
  public void getVideo(VideoRequest request, StreamObserver<VideoMetadata> responseObserver) {
    VideoMetadata found = CATALOG.stream()
        .filter(v -> v.getVideoId().equals(request.getVideoId()))
        .findFirst()
        .orElseGet(() -> VideoMetadata.newBuilder()
            .setVideoId(request.getVideoId())
            .setTitle("Unknown")
            .setDescription("Video not found")
            .setGenre("unknown")
            .setLanguage("unknown")
            .setDurationSeconds(0)
            .build());

    responseObserver.onNext(found);
    responseObserver.onCompleted();
  }

  @Override
  public void listVideos(ListVideosRequest request, StreamObserver<ListVideosResponse> responseObserver) {
    ListVideosResponse.Builder response = ListVideosResponse.newBuilder();
    int pageSize = request.getPageSize() > 0 ? request.getPageSize() : 20;
    int count = 0;

    for (VideoMetadata video : CATALOG) {
      boolean genreMatch = request.getGenre().isEmpty() || video.getGenre().equalsIgnoreCase(request.getGenre());
      boolean languageMatch = request.getLanguage().isEmpty() || video.getLanguage().equalsIgnoreCase(request.getLanguage());
      if (genreMatch && languageMatch) {
        response.addVideos(video);
        count++;
      }
      if (count >= pageSize) {
        break;
      }
    }

    response.setNextPageToken("");
    responseObserver.onNext(response.build());
    responseObserver.onCompleted();
  }

  private static VideoMetadata buildVideo(
      String id, String title, String description, String genre, String language, long durationSeconds, String... qualities) {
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
