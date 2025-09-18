package io.github.nettrussworks.nettruss.core.retrofit.api.weather;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdLivingIndexVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherAirVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;
import retrofit2.Call;
import retrofit2.http.Query;

/// 对接口 {@link IWeatherApiService} 的实现
/// ---
/// 修改方式参考 {@link IWeatherApiService}
public class WeatherApiService implements IWeatherApiService {
    /**
     * 为了兼容旧版本，公共化了该方法
     * <p>
     * 原则上可以直接通过该方法创建出新的实例，但新版内部做了单例处理，建议使用 {@link #get()}
     */
    public WeatherApiService() {
    }

    private static final class Holder {
        public static final WeatherApiService SERVICE = new WeatherApiService();
    }

    public static WeatherApiService get() {
        return Holder.SERVICE;
    }

    public IWeatherApiService getApiService() {
        return BackendConnection.getApiService(IWeatherApiService.class);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdWeatherPhenomenaVo>>
    getPhenomena(@Query("lat") String lat,
                 @Query("lng") String lng) {
        return getApiService().getPhenomena(lat, lng);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdLivingIndexVo>>
    getLivingIndex(@Query("lat") String lat,
                   @Query("lng") String lng) {
        return getApiService().getLivingIndex(lat, lng);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdWeatherAirVo>>
    getAir(@Query("lat") String lat,
           @Query("lng") String lng) {
        return getApiService().getAir(lat, lng);
    }
}
