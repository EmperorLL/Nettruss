package io.github.nettrussworks.nettruss.core.retrofit.interfaces;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseQzdCallback;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * 用于 {@link Call#enqueue(Callback)} 方法中接口参数的回调
 * <p>
 * 实际使用时不应直接使用，而是使用继承于 {@link BaseQzdCallback} 子类来实现回调的处理
 *
 * @param <T> 数据泛型，根据后台返回的实体类来定义泛型，可能是 {@link PageDomain} 或者 {@link java.util.List}
 *            或者是其他类型，没有限制
 * @see BaseQzdCallback
 */
public interface IQzdCallback<T> extends Callback<ResultBean<T>> {
    @Override
    void onResponse(@NonNull Call<ResultBean<T>> call, @NonNull Response<ResultBean<T>> response);

    @Override
    void onFailure(@NonNull Call<ResultBean<T>> call, @NonNull Throwable t);
}
