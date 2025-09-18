package io.github.nettrussworks.nettruss.core.retrofit.api.apps

import io.github.nettrussworks.nettruss.core.constants.ApiConstant
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsListVo
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface IAppsApiServiceKt : IBaseApiService {
    @GET(ApiConstant.Apps.API_LIST)
    suspend fun getListByPlatform(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?>

    @GET(ApiConstant.Apps.API_LIST)
    suspend fun getListByPlatform(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String,
        @Query("appCategoriesKey") categoryKey: String
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?>

    @GET(ApiConstant.Apps.API_LIST)
    suspend fun getListByPlatform(
        @QueryMap params: Map<String, String>
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?>

    @GET(ApiConstant.Apps.API_LIST_BY_CAR_ID)
    suspend fun getListByCarId(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String,
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?>
}