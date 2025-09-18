package io.github.nettrussworks.nettruss.core.okhttp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import io.github.nettrussworks.nettruss.core.okhttp.listeners.UploadProgressListener;

public class UploadRequestBody extends RequestBody {
    private final RequestBody delegate;
    private final UploadProgressListener listener;

    public UploadRequestBody(RequestBody delegate, UploadProgressListener listener) {
        this.delegate = delegate;
        this.listener = listener;
    }

    @Nullable
    @Override
    public MediaType contentType() {
        return delegate.contentType();
    }

    @Override
    public long contentLength() throws IOException {
        return delegate.contentLength();
    }

    @Override
    public void writeTo(@NonNull BufferedSink sink) throws IOException {
        if (listener != null) {
            listener.onStart();
        }

        long totalBytes = contentLength();
        ForwardingSink forwardingSink = new ForwardingSink(sink) {
            long bytesWritten = 0L;

            @Override
            public void write(@NonNull Buffer source, long byteCount) throws IOException {
                super.write(source, byteCount);
                bytesWritten += byteCount;
                if (listener != null) {
                    listener.onProgress(bytesWritten, totalBytes);
                }
            }
        };
        BufferedSink bufferedSink = Okio.buffer(forwardingSink);
        delegate.writeTo(bufferedSink);
        bufferedSink.flush();
    }
}
