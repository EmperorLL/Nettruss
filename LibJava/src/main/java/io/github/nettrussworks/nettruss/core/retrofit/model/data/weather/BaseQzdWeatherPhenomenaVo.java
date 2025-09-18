package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.util.List;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner.WeatherPhenomenaInfo;

/// 天气现象基础数据类
/// > 若后台数据没有添加新的项，在继承该类时，
/// 新的变量不要使用 {@link com.alibaba.fastjson.annotation.JSONField} 进行注解
public class BaseQzdWeatherPhenomenaVo extends BaseQzdWeatherVo {

    @Serial
    private static final long serialVersionUID = 4100L;

    @JSONField(name = "forecast")
    public List<WeatherPhenomenaInfo> forecast;
    @JSONField(name = "weather")
    public WeatherPhenomenaInfo weather;

    @NonNull
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("BaseQzdWeatherPhenomenaVo{forecast=[");

        for (WeatherPhenomenaInfo info : forecast) {
            sb.append(info.toString()).append(',').append(' ');
        }

        sb.replace(sb.length() - 2, sb.length(), "]");
        sb.append(", location=[").append(locationInfo).append("], weather=[").append(weather).append("]}");

        return sb.toString();
    }

    @Override
    public String toJsonString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " =\n" +
                JSON.toJSONString(this, true);
    }
}
