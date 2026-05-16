package com.example.netflix.streaming.v1;

import java.util.List;

public interface CatalogRepository extends AutoCloseable {
  VideoMetadata findById(String videoId);

  List<VideoMetadata> list(String genre, String language, int pageSize);

  @Override
  default void close() {}
}
