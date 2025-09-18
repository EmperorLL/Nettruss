package io.github.nettrussworks.nettruss.core.eventbus.log;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo;

@SuppressWarnings("ClassCanBeRecord")
public class LogSuccessDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdLogSuccessVo vo;

    public LogSuccessDataEvent(boolean isBlank, @Nullable BaseQzdLogSuccessVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
