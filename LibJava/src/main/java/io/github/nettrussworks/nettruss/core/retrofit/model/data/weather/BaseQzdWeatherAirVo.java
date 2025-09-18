package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.util.List;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner.AirQualityInfo;

public class BaseQzdWeatherAirVo extends BaseQzdWeatherVo {
    @Serial
    private static final long serialVersionUID = 4300L;

    @JSONField(name = "airQuality")
    public AirQualityInfo airQuality;

    @JSONField(name = "stations")
    public List<AirQualityInfo> stations;

    @NonNull
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("BaseQzdWeatherAirVo{airQuality=[");
        sb.append(airQuality).append("], stations=[");

        for (AirQualityInfo station : stations) {
            sb.append(station).append(',').append(' ');
        }

        sb.replace(sb.length() - 2, sb.length(), "]");

        return sb.toString();
    }

    @Override
    public String toJsonString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " =\n" +
                JSON.toJSONString(this, true);
    }
}
