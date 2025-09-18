package io.github.nettrussworks.nettruss.core.retrofit.api.themes

import io.github.nettrussworks.nettruss.core.constants.ApiConstant
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.themes.BaseQzdThemesListVo
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface IThemesApiServiceKt : IBaseApiService {
    @GET(ApiConstant.Themes.API_LIST)
    suspend fun getThemeList(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?>

    @GET(ApiConstant.Themes.API_LIST)
    suspend fun getThemeList(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String,
        @Query("appCategoriesKey") categoryKey: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?>

    @GET(ApiConstant.Themes.API_LIST)
    suspend fun getThemeList(
        @QueryMap params: Map<String, String>
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?>

    @GET(ApiConstant.Themes.API_LIST_BY_CAR_ID)
    suspend fun getThemeListByCarId(
        @Query("pageCurrent") pageCur: String,
        @Query("pageSize") pageSize: String,
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?>

    @GET(ApiConstant.Themes.API_UPDATE_HEAT)
    suspend fun updateThemeHeat(
        @Query("themeId") themeId: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?>

    @GET(ApiConstant.Themes.API_AUTH)
    suspend fun auth(
        @Query("productUiId") uiId: String
    ): ResultBean<Boolean>
}