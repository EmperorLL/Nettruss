package io.github.nettrussworks.nettruss.core.retrofit.interfaces;

import androidx.annotation.NonNull;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public interface IOssCallback extends Callback<ResponseBody> {
    void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response);
    @Override
    void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t);
}
