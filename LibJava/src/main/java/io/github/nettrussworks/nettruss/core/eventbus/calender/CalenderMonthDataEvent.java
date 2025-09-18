package io.github.nettrussworks.nettruss.core.eventbus.calender;

import androidx.annotation.Nullable;

import java.util.List;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.BaseQzdCalenderDayVo;

@SuppressWarnings("ClassCanBeRecord")
public class CalenderMonthDataEvent {
    public final boolean isBlank;
    @Nullable
    public final List<BaseQzdCalenderDayVo> vos;

    public CalenderMonthDataEvent(boolean isBlank, @Nullable List<BaseQzdCalenderDayVo> vos) {
        this.isBlank = isBlank;
        this.vos = vos;
    }
}

