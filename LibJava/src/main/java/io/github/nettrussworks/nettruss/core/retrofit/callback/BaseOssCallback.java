package io.github.nettrussworks.nettruss.core.retrofit.callback;

import androidx.annotation.NonNull;

import java.util.UUID;

import okhttp3.ResponseBody;
import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IOssCallback;
import retrofit2.Call;
import retrofit2.Response;

public abstract class BaseOssCallback implements IOssCallback {
    public final String ID = UUID.randomUUID().toString();

    @Override
    public void onResponse(@NonNull Call<ResponseBody> call,
                           @NonNull Response<ResponseBody> response) {
        ResponseBody result = response.body();
        if (result == null || !response.isSuccessful()) {
            if (result == null) {
                onEmpty(call, response);
                notifyGlobalEmpty(ID);
            } else {
                onError(call, new Throwable(response.message()));
                notifyGlobalError(ID);
            }
            return;
        }

        onDone(call, response, result);
        notifyGlobalDone(ID);
    }

    @Override
    public void onFailure(@NonNull Call<ResponseBody> call,
                          @NonNull Throwable t) {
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
    public abstract void onDone(@NonNull Call<ResponseBody> call,
                                @NonNull Response<ResponseBody> response,
                                @NonNull ResponseBody data);

    /**
     * 用于处理请求失败或数据返的异常，网络请求发起后该方法必被调用
     *
     * @param call 由 Retrofit 生成的 Call 对象
     * @param t    由 Retrofit 生成的 Throwable 对象
     */
    public abstract void onError(@NonNull Call<ResponseBody> call,
                                 @NonNull Throwable t);

    /**
     * 用于处理无数据返回，网络请求发起后该方法必被调用
     *
     * @param call     由 Retrofit 生成的 Call 对象
     * @param response 由 Retrofit 生成的 Response 对象
     */
    public abstract void onEmpty(@NonNull Call<ResponseBody> call,
                                 @NonNull Response<ResponseBody> response);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     *
     * @param fromID 发起通知的回调 ID
     */
    public abstract void notifyGlobalEmpty(String fromID);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     *
     * @param fromID 是由哪个回调发出的通知
     */
    public abstract void notifyGlobalError(String fromID);

    /**
     * 网络请求得到响应后默认调用，可发起全局通知
     *
     * @param fromID 是由哪个回调发出的通知
     */
    public abstract void notifyGlobalDone(String fromID);

}
