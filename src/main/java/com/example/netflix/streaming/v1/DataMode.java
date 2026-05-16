package com.example.netflix.streaming.v1;

public enum DataMode {
  MOCK,
  DB,
  DUAL;

  public static DataMode fromEnvironment(String mode) {
    if (mode == null || mode.isBlank()) {
      return MOCK;
    }
    return switch (mode.trim().toLowerCase()) {
      case "mock" -> MOCK;
      case "db" -> DB;
      case "dual" -> DUAL;
      default -> throw new IllegalArgumentException("Invalid DATA_MODE: " + mode + ". Use mock|db|dual");
    };
  }
}
