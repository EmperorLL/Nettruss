package io.github.nettrussworks.nettruss.core.retrofit.receiver.tool;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.tool.BaseQzdLocationVo;
import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseLocationReceiver<T extends BaseQzdLocationVo> extends BaseQzdReceiver<T> {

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
