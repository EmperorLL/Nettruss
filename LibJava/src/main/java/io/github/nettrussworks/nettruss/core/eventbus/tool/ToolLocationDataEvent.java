package io.github.nettrussworks.nettruss.core.eventbus.tool;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.tool.BaseQzdLocationVo;

@SuppressWarnings("ClassCanBeRecord")
public class ToolLocationDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdLocationVo vo;

    public ToolLocationDataEvent(boolean isBlank, @Nullable BaseQzdLocationVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
