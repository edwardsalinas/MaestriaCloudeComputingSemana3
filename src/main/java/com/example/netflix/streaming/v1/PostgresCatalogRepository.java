package com.example.netflix.streaming.v1;

import com.zaxxer.hikari.HikariDataSource;
import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class PostgresCatalogRepository implements CatalogRepository {
  private final HikariDataSource dataSource;

  public PostgresCatalogRepository(HikariDataSource dataSource) {
    this.dataSource = dataSource;
  }

  @Override
  public VideoMetadata findById(String videoId) {
    String sql = """
        SELECT video_id, title, description, genre, language, duration_seconds, available_qualities
        FROM videos
        WHERE video_id = ?
        """;
    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.setString(1, videoId);
      try (ResultSet rs = statement.executeQuery()) {
        if (!rs.next()) {
          return null;
        }
        return toVideoMetadata(rs);
      }
    } catch (SQLException e) {
      throw new CatalogDataException("Failed to query video by id", e);
    }
  }

  @Override
  public List<VideoMetadata> list(String genre, String language, int pageSize) {
    String sql = """
        SELECT video_id, title, description, genre, language, duration_seconds, available_qualities
        FROM videos
        WHERE (? = '' OR lower(genre) = lower(?))
          AND (? = '' OR lower(language) = lower(?))
        ORDER BY video_id
        LIMIT ?
        """;
    try (Connection connection = dataSource.getConnection();
         PreparedStatement statement = connection.prepareStatement(sql)) {
      String normalizedGenre = genre == null ? "" : genre;
      String normalizedLanguage = language == null ? "" : language;
      statement.setString(1, normalizedGenre);
      statement.setString(2, normalizedGenre);
      statement.setString(3, normalizedLanguage);
      statement.setString(4, normalizedLanguage);
      statement.setInt(5, pageSize);
      try (ResultSet rs = statement.executeQuery()) {
        List<VideoMetadata> result = new ArrayList<>();
        while (rs.next()) {
          result.add(toVideoMetadata(rs));
        }
        return result;
      }
    } catch (SQLException e) {
      throw new CatalogDataException("Failed to list videos", e);
    }
  }

  @Override
  public void close() {
    dataSource.close();
  }

  private static VideoMetadata toVideoMetadata(ResultSet rs) throws SQLException {
    VideoMetadata.Builder builder = VideoMetadata.newBuilder()
        .setVideoId(rs.getString("video_id"))
        .setTitle(rs.getString("title"))
        .setDescription(rs.getString("description"))
        .setGenre(rs.getString("genre"))
        .setLanguage(rs.getString("language"))
        .setDurationSeconds(rs.getLong("duration_seconds"));

    Array qualities = rs.getArray("available_qualities");
    if (qualities != null) {
      try {
        Object[] values = (Object[]) qualities.getArray();
        for (Object value : values) {
          builder.addAvailableQualities(String.valueOf(value));
        }
      } finally {
        qualities.free();
      }
    }
    return builder.build();
  }
}
