package io.github.nettrussworks.nettruss.core.retrofit.api.themes;

import androidx.annotation.NonNull;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.themes.BaseQzdThemesListVo;
import retrofit2.Call;

public class ThemeApiService implements IThemeApiService {
    /**
     * 为了兼容旧版本，公共化了该方法
     * <p>
     * 原则上可以直接通过该方法创建出新的实例，但新版内部做了单例处理，建议使用 {@link #get()}
     */
    public ThemeApiService() {
    }

    private static final class Holder {
        private static final ThemeApiService INSTANCE = new ThemeApiService();
    }

    public static ThemeApiService get() {
        return Holder.INSTANCE;
    }

    public IThemeApiService getApiService() {
        return BackendConnection.getApiService(IThemeApiService.class);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(String pageCur, String pageSize) {
        return getApiService().getThemeList(pageCur, pageSize);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(String pageCur, String pageSize, String categoryKey) {
        return getApiService().getThemeList(pageCur, pageSize, categoryKey);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeList(Map<String, String> params) {
        return getApiService().getThemeList(params);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    getThemeListByCarId(String pageCur, String pageSize) {
        return getApiService().getThemeListByCarId(pageCur, pageSize);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdThemesListVo>>>
    updateThemeHeat(String themeId) {
        return getApiService().updateThemeHeat(themeId);
    }

    @NonNull
    @Override
    public Call<ResultBean<Boolean>> auth(String uiId) {
        return getApiService().auth(uiId);
    }
}
