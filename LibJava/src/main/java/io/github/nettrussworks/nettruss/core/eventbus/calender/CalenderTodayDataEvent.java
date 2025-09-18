package io.github.nettrussworks.nettruss.core.eventbus.calender;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.BaseQzdCalenderDayVo;

@SuppressWarnings("ClassCanBeRecord")
public class CalenderTodayDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdCalenderDayVo vo;

    public CalenderTodayDataEvent(boolean isBlank, @Nullable BaseQzdCalenderDayVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
