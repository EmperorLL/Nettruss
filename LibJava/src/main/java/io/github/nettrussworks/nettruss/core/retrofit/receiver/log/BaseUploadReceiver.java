package io.github.nettrussworks.nettruss.core.retrofit.receiver.log;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody;
import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseOssReceiver;

public abstract class BaseUploadReceiver extends BaseOssReceiver {

    public final void fetch(String url, @NonNull UploadRequestBody requestBody) {
        if (isFetching) return;
        fetchExecute();
        execute(url, requestBody);
    }

    protected abstract void execute(String url, @NonNull UploadRequestBody requestBody);
}
