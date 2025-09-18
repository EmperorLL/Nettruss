package io.github.nettrussworks.nettruss.core.eventbus.log;

import androidx.annotation.Nullable;

import okhttp3.ResponseBody;

@SuppressWarnings("ClassCanBeRecord")
public class LogUploadDataEvent {
    public final boolean isBlank;
    @Nullable
    public final ResponseBody vo;

    public LogUploadDataEvent(boolean isBlank, @Nullable ResponseBody vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
