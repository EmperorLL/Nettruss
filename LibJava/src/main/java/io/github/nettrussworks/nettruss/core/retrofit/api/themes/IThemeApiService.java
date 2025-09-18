package io.github.nettrussworks.nettruss.core.retrofit.api.themes;

import androidx.annotation.NonNull;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.themes.BaseQzdThemesListVo;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

public interface IThemeApiService extends IBaseApiService {
    @NonNull
    @GET(ApiConstant.Themes.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(@Query("pageCurrent") String pageCur, @Query("pageSize") String pageSize);

    @NonNull
    @GET(ApiConstant.Themes.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(@Query("pageCurrent") String pageCur,
                      @Query("pageSize") String pageSize,
                      @Query("appCategoriesKey") String categoryKey);

    @NonNull
    @GET(ApiConstant.Themes.API_LIST)
    Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(@QueryMap Map<String, String> params);

    @NonNull
    @GET(ApiConstant.Themes.API_LIST_BY_CAR_ID)
    Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeListByCarId(@Query("pageCurrent") String pageCur, @Query("pageSize") String pageSize);

    @NonNull
    @GET(ApiConstant.Themes.API_UPDATE_HEAT)
    Call<ResultBean<PageDomain<BaseQzdThemesListVo>>> updateThemeHeat(@Query("themeId") String themeId);

    @NonNull
    @GET(ApiConstant.Themes.API_AUTH)
    Call<ResultBean<Boolean>> auth(@Query("productUiId") String uiId);
}
