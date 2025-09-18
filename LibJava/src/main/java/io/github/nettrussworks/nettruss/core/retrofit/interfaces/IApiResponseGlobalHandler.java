package io.github.nettrussworks.nettruss.core.retrofit.interfaces;

import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseApiResponseHandler;

/**
 * 用于网络请求过程的接口
 * <p>
 * 实际使用时不应直接使用，而是使用继承于 {@link BaseApiResponseHandler} 的子类
 */
public interface IApiResponseGlobalHandler {
    /**
     * 发生网络请求时调用，作用于全局
     */
    void globalFetching(String fromID);

    /**
     * 返回数据为空时调用，作用于全局
     */
    void onGlobalDataEmpty(String fromID);

    /**
     * 返回数据不为空时调用，作用于全局
     */
    void onGlobalDataDone(String fromID);

    /**
     * 发生错误时调用，作用于全局
     */
    void onGlobalDataError(String fromID);
}
