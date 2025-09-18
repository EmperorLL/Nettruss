package io.github.nettrussworks.nettruss.core.retrofit.api.apps;

import androidx.annotation.NonNull;

import java.util.Map;

import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsListVo;
import retrofit2.Call;

public class AppsApiService implements IAppsApiService {
    /**
     * 为了兼容旧版本，公共化了该方法
     * <p>
     * 原则上可以直接通过该方法创建出新的实例，但新版内部做了单例处理，建议使用 {@link #get()}
     */
    public AppsApiService() {}

    private static final class Holder {
        private static final AppsApiService INSTANCE = new AppsApiService();
    }

    public static AppsApiService get() {
        return Holder.INSTANCE;
    }

    public IAppsApiService getApiService() {
        return BackendConnection.getApiService(IAppsApiService.class);
    }

    @NonNull
    public Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(String pageCur, String pageSize) {
        return getApiService().getListByPlatform(pageCur, pageSize);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(String pageCur, String pageSize, String categoryKey) {
        return getApiService().getListByPlatform(pageCur, pageSize, categoryKey);
    }

    @NonNull
    @Override
    public Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByPlatform(Map<String, String> params) {
        return getApiService().getListByPlatform(params);
    }

    @NonNull
    public Call<ResultBean<PageDomain<BaseQzdAppsListVo>>>
    getListByCarId(String pageCur, String pageSize) {
        return getApiService().getListByCarId(pageCur, pageSize);
    }
}
