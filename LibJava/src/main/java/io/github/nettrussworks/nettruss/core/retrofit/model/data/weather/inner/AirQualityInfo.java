package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

public class AirQualityInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 4301L;

    /**
     * 空气质量指数(AQI)是描述空气质量状况的定量指数
     */
    @JSONField(name = "aqi")
    public String aqi;
    /**
     * 区域
     */
    @JSONField(name = "area")
    public String area;
    /**
     * 一氧化碳1小时平均值 单位:mg/m³
     */
    @JSONField(name = "co")
    public String co;
    /**
     * 健康影响
     */
    @JSONField(name = "healthImpact")
    public String healthImpact;
    /**
     * 人群注意事项
     */
    @JSONField(name = "measure")
    public String measure;
    /**
     * 二氧化氮1小时平均值 单位:μg/m³
     */
    @JSONField(name = "no2")
    public String no2;
    /**
     * 臭氧1小时平均值 单位:μg/m³
     */
    @JSONField(name = "o3")
    public String o3;
    /**
     * PM10颗粒物(粒径小于等于2.5μm)1小时平均值 单位:μg/m³
     */
    @JSONField(name = "pm10")
    public String pm10;
    /**
     * PM2.5颗粒物(粒径小于等于2.5μm)1小时平均值 单位:μg/m³
     */
    @JSONField(name = "pm25")
    public String pm25;
    /**
     * 首要污染物
     */
    @JSONField(name = "primaryPollutant")
    public String primaryPollutant;
    /**
     * 空气质量类别，有“优、良、轻度污染、中度污染、重度污染、严重污染”6类
     */
    @JSONField(name = "quality")
    public String quality;
    /**
     * 站点
     */
    @JSONField(name = "site")
    public String site;
    /**
     * 二氧化硫1小时平均值 单位:μg/m³
     */
    @JSONField(name = "so2")
    public String so2;
    /**
     * 数据发布时间
     */
    @JSONField(name = "timePoint")
    public Date timePoint;

    @NonNull
    @Override
    public String toString() {
        return "AirQualityInfo{" +
                "aqi='" + aqi + '\'' +
                ", area='" + area + '\'' +
                ", co='" + co + '\'' +
                ", healthImpact='" + healthImpact + '\'' +
                ", measure='" + measure + '\'' +
                ", no2='" + no2 + '\'' +
                ", o3='" + o3 + '\'' +
                ", pm10='" + pm10 + '\'' +
                ", pm25='" + pm25 + '\'' +
                ", primaryPollutant='" + primaryPollutant + '\'' +
                ", quality='" + quality + '\'' +
                ", site='" + site + '\'' +
                ", so2='" + so2 + '\'' +
                ", timePoint=" + timePoint +
                '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}
