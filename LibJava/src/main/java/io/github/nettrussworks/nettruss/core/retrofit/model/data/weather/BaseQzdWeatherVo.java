package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather;

import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.BaseVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner.LocationInfo;

public abstract class BaseQzdWeatherVo extends BaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 4000L;
    @JSONField(name = "location")
    public LocationInfo locationInfo;
}
