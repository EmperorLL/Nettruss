package io.github.nettrussworks.nettruss.core.eventbus.weather;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;

@SuppressWarnings("ClassCanBeRecord")
public class WeatherPhenomenaDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdWeatherPhenomenaVo vo;

    public WeatherPhenomenaDataEvent(boolean isBlank, @Nullable BaseQzdWeatherPhenomenaVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
