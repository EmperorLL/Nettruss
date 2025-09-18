package io.github.nettrussworks.nettruss.core.eventbus.weather;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherAirVo;
@SuppressWarnings("ClassCanBeRecord")
public class WeatherAirDataEvent {
    public final boolean isBlank;
    @Nullable
    public final BaseQzdWeatherAirVo vo;

    public WeatherAirDataEvent(boolean isBlank, @Nullable BaseQzdWeatherAirVo vo) {
        this.isBlank = isBlank;
        this.vo = vo;
    }
}
