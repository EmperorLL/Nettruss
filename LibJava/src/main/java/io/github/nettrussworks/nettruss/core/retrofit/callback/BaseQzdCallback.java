package io.github.nettrussworks.nettruss.core.retrofit.callback;

import androidx.annotation.NonNull;

import java.util.UUID;

import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IQzdCallback;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;

import retrofit2.Call;
import retrofit2.Response;

/**
 * 接口 {@link IQzdCallback} 的实现类，是整个模块的基础回调类，所有网络请求的回调必须继承该类，
 * 并且在子类中实现以下三个方法对服务器返回的数据进行针对的处理：
 * <p>
 * {@link #onDone(Call, Response, T)}
 * <p>
 * {@link #onError(Call, Throwable)}
 * <p>
 * {@link #onEmpty(Call, Response)}
 * <hr/>
 * <h4>
 * 该类实现了 {@link IQzdCallback} 接口，并重写了
 * {@link #onResponse(Call, Response)}
 * 与
 * {@link #onFailure(Call, Throwable)}
 * 方法。
 * </h4>
 * <p>
 * {@link #onResponse(Call, Response)} 和 {@link #onFailure(Call, Throwable)} 方法分别对请求成功和请求失败进行了模板方法的封装，
 * 子类不可重写。
 * <hr/>
 * 子类需要重写以下方法方法来处理网络请求的回调：
 * <p>
 * {@link #onDone(Call, Response, Object)} 用于处理有数据返回
 * <p>
 * {@link #onEmpty(Call, Response)} 用于处理无数据返回
 * <p>
 * {@link #onError(Call, Throwable)} 用于处理请求失败或数据返的异常
 * <p>
 * {@link #notifyGlobalDone(String)} 全局功能，用于通知监听者网络请求成功，可发起全局通知
 * <p>
 * {@link #notifyGlobalError(String)} 全局功能，用于通知监听者网络请求失败，可发起全局通知
 * <p>
 * {@link #notifyGlobalEmpty(String)} 全局功能，用于通知监听者无数据返回，可发起全局通知
 * <hr/>
 *
 * @param <T> 数据泛型，根据后台返回的实体类来定义泛型，可能是 {@link PageDomain} 或者 {@link java.util.List}
 *            或者是其他类型，没有限制
 */
public abstract class BaseQzdCallback<T> implements IQzdCallback<T> {
    /* 回调 ID */
    public final String ID = UUID.randomUUID().toString();

    @Override
    public final void onResponse(@NonNull Call<ResultBean<T>> call, @NonNull Response<ResultBean<T>> response) {
        ResultBean<T> resultBean = response.body();

        if (resultBean == null || !resultBean.isPerfectResult()) {
            if (resultBean == null) {
                onEmpty(call, response);
                notifyGlobalEmpty(ID);
                return;
            } else {
                if (!resultBean.isSuccess()) {
                    onError(call, new Throwable(resultBean.message));
                    notifyGlobalError(ID);
                    return;
                }

                if (resultBean.isDataEmpty()) {
                    onEmpty(call, response);
                    notifyGlobalEmpty(ID);
                    return;
                }
            }
        }

        T result = resultBean.data;
        if (result instanceof PageDomain<?> pageDomain) {
            if (pageDomain.isRecordsEmpty()) {
                onEmpty(call, response);
                notifyGlobalEmpty(ID);
                return;
            }
        }
        onDone(call, response, result);
        notifyGlobalDone(ID);
    }

    @Override
    public final void onFailure(@NonNull Call<ResultBean<T>> call, @NonNull Throwable t) {
        onError(call, t);
        notifyGlobalError(ID);
    }

    /**
     * 用于处理有数据返回，网络请求发起后该方法必被调用
     *
     * @param call     由 Retrofit 生成的 Call 对象
     * @param response 由 Retrofit 生成的 Response 对象
     * @param data     有效的数据
     */
    public abstract void onDone(@NonNull Call<ResultBean<T>> call,
                                @NonNull Response<ResultBean<T>> response,
                                @NonNull T data);

    /**
     * 用于处理请求失败或数据返的异常，网络请求发起后该方法必被调用
     *
     * @param call     由 Retrofit 生成的 Call 对象
     * @param t        由 Retrofit 生成的 Throwable 对象
     */
    public abstract void onError(@NonNull Call<ResultBean<T>> call,
                                 @NonNull Throwable t);

    /**
     * 用于处理无数据返回，网络请求发起后该方法必被调用
     *
     * @param call     由 Retrofit 生成的 Call 对象
     * @param response 由 Retrofit 生成的 Response 对象
     */
    public abstract void onEmpty(@NonNull Call<ResultBean<T>> call,
                                 @NonNull Response<ResultBean<T>> response);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     * @param fromID 发起通知的回调 ID
     */
    public abstract void notifyGlobalEmpty(String fromID);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     * @param fromID 是由哪个回调发出的通知
     */
    public abstract void notifyGlobalError(String fromID);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     * @param fromID 是由哪个回调发出的通知
     */
    public abstract void notifyGlobalDone(String fromID);

}
