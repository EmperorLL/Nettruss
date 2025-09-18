package io.github.nettrussworks.nettruss.core.retrofit.receiver.themes;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseThemesReceiver<T> extends BaseQzdReceiver<T> {
    public final void fetchList(String pageCur, String pageSize) {
        if (isFetching) return;
        fetchExecute();
        executeList(pageCur, pageSize);
    }

    public final void fetchList(String pageCur, String pageSize, String categoryKey) {
        if (isFetching) return;
        fetchExecute();
        executeList(pageCur, pageSize, categoryKey);
    }

    public final void fetchList(Map<String, String> params) {
        if (isFetching) return;
        fetchExecute();
        executeList(params);
    }

    public final void fetchAuth(String uiId) {
        if (isFetching) return;
        fetchExecute();
        executeAuth(uiId);
    }

    protected abstract void executeList(String pageCur, String pageSize);

    protected abstract void executeList(String pageCur, String pageSize, String key);

    protected abstract void executeList(Map<String, String> params);

    protected abstract void executeAuth(String uiId);
}
