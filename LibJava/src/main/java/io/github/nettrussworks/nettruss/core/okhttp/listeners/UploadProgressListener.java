package io.github.nettrussworks.nettruss.core.okhttp.listeners;

public interface UploadProgressListener {
    void onStart();
    void onProgress(long bytesWritten, long contentLength);
    void onFinish(boolean success);
}
