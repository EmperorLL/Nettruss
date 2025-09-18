package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import io.github.nettrussworks.nettruss.core.constants.WeatherConstants;

public class WeatherPhenomenaInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 4101L;
    /**
     * 日期
     */
    @JSONField(name = "date")
    public Date date;
    /**
     * 白天天气现象
     */
    @JSONField(name = "dayPhenomenon")
    public int dayPhenomenon;
    /**
     * 白天温度 单位：℃
     */
    @JSONField(name = "dayTemp")
    public String dayTemp;
    /**
     * 白天风向
     */
    @JSONField(name = "dayWindDirection")
    public int dayWindDirection;
    /**
     * 白天风力
     */
    @JSONField(name = "dayWindScale")
    public int dayWindScale;
    /**
     * 湿度 单位：%
     */
    @JSONField(name = "humidity")
    public String humidity;
    /**
     * 夜间天气现象
     */
    @JSONField(name = "nightPhenomenon")
    public int nightPhenomenon;
    /**
     * 夜间温度 单位：℃
     */
    @JSONField(name = "nightTemp")
    public String nightTemp;
    /**
     * 夜间风向
     */
    @JSONField(name = "nightWindDirection")
    public int nightWindDirection;
    /**
     * 夜间风力
     */
    @JSONField(name = "nightWindScale")
    public int nightWindScale;
    /**
     * 降雨量 单位：mm
     */
    @JSONField(name = "precipitation")
    public String precipitation;
    /**
     * 气压 单位：kPa
     */
    @JSONField(name = "pressure")
    public String pressure;
    /**
     * 实时温度 单位：℃
     */
    @JSONField(name = "realTimeTemp")
    public String realTimeTemp;
    /**
     * 数据发布时间
     */
    @JSONField(name = "releaseTime")
    public String releaseTime;
    /**
     * 日出时间
     */
    @JSONField(name = "sunriseTime")
    public String sunriseTime;
    /**
     * 日落时间
     */
    @JSONField(name = "sunsetTime")
    public String sunsetTime;
    /**
     * 能见度 单位：km
     */
    @JSONField(name = "visibility")
    public String visibility;

    public WeatherConstants.WeatherDt.Phenomena getDayPhenomena() {
        return WeatherConstants.WeatherDt.Phenomena.fromCode(dayPhenomenon, false);
    }

    public WeatherConstants.WeatherDt.Phenomena getNightPhenomena() {
        return WeatherConstants.WeatherDt.Phenomena.fromCode(nightPhenomenon, true);
    }

    public WeatherConstants.WeatherDt.WindDirection getDayWindDirection() {
        return WeatherConstants.WeatherDt.WindDirection.fromCode(dayWindDirection);
    }

    public WeatherConstants.WeatherDt.WindDirection getNightWindDirection() {
        return WeatherConstants.WeatherDt.WindDirection.fromCode(nightWindDirection);
    }

    public WeatherConstants.WeatherDt.WindForce getDayWindScale() {
        return WeatherConstants.WeatherDt.WindForce.fromCode(dayWindScale);
    }

    public WeatherConstants.WeatherDt.WindForce getNightWindScale() {
        return WeatherConstants.WeatherDt.WindForce.fromCode(nightWindScale);
    }

    @NonNull
    @Override
    public String toString() {
        return "WeatherPhenomenaInfo{" +
                "date=" + date +
                ", dayPhenomenon=" + dayPhenomenon +
                ", dayTemp='" + dayTemp + '\'' +
                ", dayWindDirection=" + dayWindDirection +
                ", dayWindScale=" + dayWindScale +
                ", humidity='" + humidity + '\'' +
                ", nightPhenomenon=" + nightPhenomenon +
                ", nightTemp='" + nightTemp + '\'' +
                ", nightWindDirection=" + nightWindDirection +
                ", nightWindScale=" + nightWindScale +
                ", precipitation='" + precipitation + '\'' +
                ", pressure='" + pressure + '\'' +
                ", realTimeTemp='" + realTimeTemp + '\'' +
                ", releaseTime='" + releaseTime + '\'' +
                ", sunriseTime='" + sunriseTime + '\'' +
                ", sunsetTime='" + sunsetTime + '\'' +
                ", visibility='" + visibility + '\'' +
                '}';
    }

    @NonNull
    public String toJsonString(){
        return JSON.toJSONString(this, true);
    }

}
