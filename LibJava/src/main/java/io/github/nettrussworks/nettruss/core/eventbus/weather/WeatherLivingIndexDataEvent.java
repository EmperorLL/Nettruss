package io.github.nettrussworks.nettruss.core.eventbus.weather;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdLivingIndexVo;

@SuppressWarnings("ClassCanBeRecord")
public class WeatherLivingIndexDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdLivingIndexVo vo;

    public WeatherLivingIndexDataEvent(boolean isBlank, @Nullable BaseQzdLivingIndexVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}