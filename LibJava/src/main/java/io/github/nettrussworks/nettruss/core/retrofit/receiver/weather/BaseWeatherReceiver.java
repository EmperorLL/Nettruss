package io.github.nettrussworks.nettruss.core.retrofit.receiver.weather;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherVo;
import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseWeatherReceiver<T extends BaseQzdWeatherVo> extends BaseQzdReceiver<T> {
    /// 获取天气信息
    ///
    /// @param lng 经度
    /// @param lat 纬度
    public final void fetch(String lat, String lng) {
        if (isFetching) return;
        fetchExecute();
        execute(lat, lng);
    }

    protected abstract void execute(String lat, String lng);
}
