package io.github.nettrussworks.nettruss.core.retrofit.model.data.tool;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;

public class BaseQzdLocationVo extends BaseQzdToolVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 5100L;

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
    @Override
    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}