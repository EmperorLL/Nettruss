package io.github.nettrussworks.nettruss.core.retrofit.receiver.apps;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsVo;
import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseAppsReceiver<T extends BaseQzdAppsVo> extends BaseQzdReceiver<PageDomain<T>> {
    public final void fetch(String pageCur, String pageSize) {
        if (isFetching) return;
        fetchExecute();
        execute(pageCur, pageSize);
    }

    public final void fetch(String pageCur, String pageSize, String categoryKey) {
        if (isFetching) return;
        fetchExecute();
        execute(pageCur, pageSize, categoryKey);
    }

    public final void fetch(Map<String, String> params) {
        if (isFetching) return;
        fetchExecute();
        execute(params);
    }

    protected abstract void execute(String pageCur, String pageSize);

    protected abstract void execute(String pageCur, String pageSize, String key);

    protected abstract void execute(Map<String, String> params);
}
