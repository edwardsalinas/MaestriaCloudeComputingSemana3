package com.example.netflix.streaming.v1;

import io.grpc.stub.StreamObserver;

public final class PlaybackServiceImpl extends PlaybackServiceGrpc.PlaybackServiceImplBase {

  @Override
  public void startPlayback(StartPlaybackRequest request, StreamObserver<PlaybackSession> responseObserver) {
    PlaybackSession session = PlaybackSession.newBuilder()
        .setSessionId("sess-" + request.getUserId() + "-" + request.getVideoId())
        .setVideoId(request.getVideoId())
        .setQuality(request.getQuality().isEmpty() ? "1080p" : request.getQuality())
        .setStartedAtUnix(System.currentTimeMillis() / 1000)
        .setRecommendedChunkSize(1024)
        .build();

    responseObserver.onNext(session);
    responseObserver.onCompleted();
  }

  @Override
  public void streamSegment(StreamSegmentRequest request, StreamObserver<VideoChunk> responseObserver) {
    int chunkSize = request.getChunkSizeBytes() > 0 ? request.getChunkSizeBytes() : 512;
    int chunks = 3;

    for (int i = 0; i < chunks; i++) {
      byte[] data = ("chunk-" + i + "-for-" + request.getVideoId()).getBytes();
      VideoChunk chunk = VideoChunk.newBuilder()
          .setSessionId(request.getSessionId())
          .setVideoId(request.getVideoId())
          .setOffsetBytes(request.getStartOffsetBytes() + ((long) i * chunkSize))
          .setData(com.google.protobuf.ByteString.copyFrom(data))
          .setIsLastChunk(i == chunks - 1)
          .setSegmentId("segment-" + i)
          .build();
      responseObserver.onNext(chunk);
    }

    responseObserver.onCompleted();
  }

  @Override
  public void heartbeat(HeartbeatRequest request, StreamObserver<HeartbeatResponse> responseObserver) {
    HeartbeatResponse response = HeartbeatResponse.newBuilder()
        .setKeepAlive(true)
        .setMessage("Heartbeat received for session " + request.getSessionId())
        .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }
}
