package io.github.nettrussworks.nettruss.core.retrofit.callback;

import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IApiResponseGlobalHandler;

public abstract class BaseApiResponseGlobalHandler implements IApiResponseGlobalHandler {
    @Override
    public abstract void globalFetching(String fromID);
    @Override
    public abstract void onGlobalDataEmpty(String fromID);
    @Override
    public abstract void onGlobalDataDone(String fromID);
    @Override
    public abstract void onGlobalDataError(String fromID);
}
