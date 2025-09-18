package io.github.nettrussworks.nettruss.core.retrofit.receiver;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

import okhttp3.ResponseBody;
import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseOssCallback;
import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IApiResponseHandler;
import io.github.nettrussworks.nettruss.core.utils.LogUtil;

public abstract class BaseOssReceiver extends BaseOssCallback
        implements IApiResponseHandler, DefaultLifecycleObserver {

    // 当前激活的生命周期数量
    protected int activeCount = 0;
    // 保证线程安全
    protected final Object lock = new Object();

    @Override
    public final void onStart(@NonNull LifecycleOwner owner) {
        synchronized (lock) {
            if (activeCount == 0) {
                addHandler();
                LogUtil.v("onStart");
            }
            activeCount++;
            LogUtil.v("Active Lifecycle Count: " + activeCount);
        }
    }

    @Override
    public final void onStop(@NonNull LifecycleOwner owner) {
        synchronized (lock) {
            activeCount--;
            if (activeCount <= 0) {
                removeHandler();
                activeCount = 0;
                LogUtil.v("onStop");
            }
            LogUtil.v("Active Lifecycle Count: " + activeCount);
        }
    }

    /**
     * 可选择重写以支持全局数据的处理
     *
     * @param fromID 发起全局通知的回调 ID
     */
    @Override
    public void globalFetching(String fromID) {

    }

    /**
     * 可选择重写以支持全局数据的处理
     *
     * @param fromID 发起全局通知的回调 ID
     */
    @Override
    public void onGlobalDataEmpty(String fromID) {

    }

    /**
     * 可选择重写以支持全局数据的处理
     *
     * @param fromID 发起全局通知的回调 ID
     */
    @Override
    public void onGlobalDataDone(String fromID) {

    }

    /**
     * 可选择重写以支持全局数据的处理
     *
     * @param fromID 发起全局通知的回调 ID
     */
    @Override
    public void onGlobalDataError(String fromID) {

    }

    protected boolean isFetching = false;

    @Override
    public void fetching() {
        isFetching = true;
    }

    @Override
    public void onDataEmpty() {
        isFetching = false;
    }

    @Override
    public void onDataDone() {
        isFetching = false;
    }

    @Override
    public void onDataError() {
        isFetching = false;
    }

    protected abstract void addHandler();

    protected abstract void removeHandler();

    protected abstract void fetchExecute();

    protected abstract void postSticky(boolean isBlank, @Nullable ResponseBody data);
}
