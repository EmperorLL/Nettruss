package io.github.nettrussworks.nettruss.core.retrofit.callback;

import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IApiResponseHandler;

public abstract class BaseApiResponseHandler extends BaseApiResponseGlobalHandler implements IApiResponseHandler {
    @Override
    public abstract void fetching();

    @Override
    public abstract void onDataEmpty();

    @Override
    public abstract void onDataDone();

    @Override
    public abstract void onDataError();
}
