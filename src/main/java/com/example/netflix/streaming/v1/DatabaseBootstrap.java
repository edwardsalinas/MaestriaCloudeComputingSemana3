package com.example.netflix.streaming.v1;

import com.zaxxer.hikari.HikariDataSource;
import java.sql.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public final class DatabaseBootstrap {
  private final HikariDataSource dataSource;

  public DatabaseBootstrap(HikariDataSource dataSource) {
    this.dataSource = dataSource;
  }

  public void initializeSchemaAndSeed() {
    try (Connection connection = dataSource.getConnection()) {
      createTable(connection);
      upsertSeedData(connection);
    } catch (SQLException e) {
      throw new CatalogDataException("Failed to initialize database schema and seed", e);
    }
  }

  private static void createTable(Connection connection) throws SQLException {
    String sql = """
        CREATE TABLE IF NOT EXISTS videos (
          video_id TEXT PRIMARY KEY,
          title TEXT NOT NULL,
          description TEXT NOT NULL,
          genre TEXT NOT NULL,
          language TEXT NOT NULL,
          duration_seconds BIGINT NOT NULL,
          available_qualities TEXT[] NOT NULL
        )
        """;
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      statement.execute();
    }
  }

  private static void upsertSeedData(Connection connection) throws SQLException {
    String sql = """
        INSERT INTO videos (video_id, title, description, genre, language, duration_seconds, available_qualities)
        VALUES (?, ?, ?, ?, ?, ?, ?)
        ON CONFLICT (video_id) DO UPDATE SET
          title = EXCLUDED.title,
          description = EXCLUDED.description,
          genre = EXCLUDED.genre,
          language = EXCLUDED.language,
          duration_seconds = EXCLUDED.duration_seconds,
          available_qualities = EXCLUDED.available_qualities
        """;
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
      for (VideoMetadata video : CatalogFixtures.defaultCatalog()) {
        statement.setString(1, video.getVideoId());
        statement.setString(2, video.getTitle());
        statement.setString(3, video.getDescription());
        statement.setString(4, video.getGenre());
        statement.setString(5, video.getLanguage());
        statement.setLong(6, video.getDurationSeconds());
        String[] qualities = video.getAvailableQualitiesList().toArray(String[]::new);
        Array qualitiesArray = connection.createArrayOf("text", qualities);
        statement.setArray(7, qualitiesArray);
        statement.executeUpdate();
        qualitiesArray.free();
      }
    }
  }
}
