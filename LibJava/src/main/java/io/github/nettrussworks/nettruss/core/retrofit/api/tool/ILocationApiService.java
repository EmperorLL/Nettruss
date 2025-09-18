package io.github.nettrussworks.nettruss.core.retrofit.api.tool;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.tool.BaseQzdLocationVo;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ILocationApiService extends IBaseApiService {
    @NonNull
    @GET(ApiConstant.Tool.API_LOCATION)
    Call<ResultBean<BaseQzdLocationVo>>
    getLocation(@Query("lat") String lat, @Query("lng") String lng);
}
