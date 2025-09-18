package io.github.nettrussworks.nettruss.core.eventbus.log;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo;

@SuppressWarnings("ClassCanBeRecord")
public class LogGenerateDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdLogGenerateVo vo;

    public LogGenerateDataEvent(boolean isBlank, @Nullable BaseQzdLogGenerateVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
