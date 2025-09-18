package io.github.nettrussworks.nettruss.core.retrofit.api.weather;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdLivingIndexVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherAirVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/// # 天气 API 接口
/// > 用来获取天气数据
///
/// ## 注意事项
/// - 若主模块无需对 {@link BaseQzdWeatherPhenomenaVo} 进行定制，则可以直接使用 {@link IWeatherApiService}
/// - 若主模块需要对 {@link BaseQzdWeatherPhenomenaVo} 进行定制，注意以下几点：
///   > 1. 在主模块中先继承 {@link BaseQzdWeatherPhenomenaVo} 以补充、扩展功能
///   > <br/>例如：
///   >    ```java
///        public class QzdWeatherVo extends BaseQzdWeatherPhenomenaVo {
///            // 自定义的功能
///        }
///        ```
///   > 2. 创建新的接口 （选一种）
///   >    - 方法一： 继承 {@link IBaseApiService}，创建时可以参考 {@link IWeatherApiService}
///   >    - 方法二： 继承 {@link IWeatherApiService}，并定义新的方法。<br/>
///   >      如果数据类需要定制，将 `BaseQzdWeatherPhenomenaVo` 替换为继承于 {@link BaseQzdWeatherPhenomenaVo} 的子类即可。<br/>
///   >      > 不要重写和使用以下三个方法，应定义新的方法，除非数据类不需要补充、扩展功能：
///   >      > - {@link IWeatherApiService#getPhenomena(String, String)}
///   >      > - {@link IWeatherApiService#getLivingIndex(String, String)}
///   >      > - {@link IWeatherApiService#getAir(String, String)}
/// ---
/// 创建新的继承于 {@link IBaseApiService} 的接口时可以参考 {@link IWeatherApiService}
public interface IWeatherApiService extends IBaseApiService {

    /// 获取天气信息
    ///
    /// @param lng 经度
    /// @param lat 纬度
    @NonNull
    @GET(ApiConstant.Weather.API_PHENOMENA)
    Call<ResultBean<BaseQzdWeatherPhenomenaVo>>
    getPhenomena(@Query("lat") String lat, @Query("lng") String lng);

    /// 获取生活指数
    ///
    /// @param lat 纬度
    /// @param lng 经度
    @NonNull
    @GET(ApiConstant.Weather.API_LIVING_INDEX)
    Call<ResultBean<BaseQzdLivingIndexVo>>
    getLivingIndex(@Query("lat") String lat, @Query("lng") String lng);

    /// 获取空气质量
    ///
    /// @param lat 纬度
    /// @param lng 经度
    @NonNull
    @GET(ApiConstant.Weather.API_AIR)
    Call<ResultBean<BaseQzdWeatherAirVo>>
    getAir(@Query("lat") String lat, @Query("lng") String lng);
}
