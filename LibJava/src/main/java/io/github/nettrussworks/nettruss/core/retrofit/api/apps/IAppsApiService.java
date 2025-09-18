package io.github.nettrussworks.nettruss.core.retrofit.api.apps;

import androidx.annotation.NonNull;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsListVo;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

public interface IAppsApiService extends IBaseApiService {
    @NonNull
    @GET(ApiConstant.Apps.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(@Query("pageCurrent") String pageCur, @Query("pageSize") String pageSize);

    @NonNull
    @GET(ApiConstant.Apps.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(@Query("pageCurrent") String pageCur,
                      @Query("pageSize") String pageSize,
                      @Query("appCategoriesKey") String categoryKey);

    @NonNull
    @GET(ApiConstant.Apps.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(@QueryMap Map<String, String> params);

    @NonNull
    @GET(ApiConstant.Apps.API_LIST_BY_CAR_ID)
    Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByCarId(@Query("pageCurrent") String pageCur, @Query("pageSize") String pageSize);
}
