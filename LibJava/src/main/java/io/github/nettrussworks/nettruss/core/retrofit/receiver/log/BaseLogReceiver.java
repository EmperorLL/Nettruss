package io.github.nettrussworks.nettruss.core.retrofit.receiver.log;

import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseLogReceiver<T> extends BaseQzdReceiver<T> {

    public final void fetch() {
        if (isFetching) return;
        fetchExecute();
        execute();
    }

    public final void fetchAuth(String pwd) {
        if (isFetching) return;
        fetchExecute();
        executeAuth(pwd);
    }

    protected abstract void execute();

    protected abstract void executeAuth(String pwd);
}
