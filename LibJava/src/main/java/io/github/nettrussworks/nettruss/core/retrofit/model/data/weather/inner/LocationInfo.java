package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;

public class LocationInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 4001L;

    @JSONField(name = "city")
    public String city;
    @JSONField(name = "country")
    public String country;
    @JSONField(name = "district")
    public String district;
    @JSONField(name = "province")
    public String province;
    @JSONField(name = "location")
    public String location;

    @NonNull
    @Override
    public String toString() {
        return "LocationInfo{" +
                "city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", district='" + district + '\'' +
                ", province='" + province + '\'' +
                ", location='" + location + '\'' +
                '}';
    }

    @NonNull
    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}
