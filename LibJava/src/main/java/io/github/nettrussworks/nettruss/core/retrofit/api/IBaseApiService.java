package io.github.nettrussworks.nettruss.core.retrofit.api;
///
/// > **值得注意的是：**
/// > <br/>
/// 创建继承于 {@link IBaseApiService} 的接口时不得使用接口泛型，如：
/// > ```java
/// public IWeatherApiService<D extends BaseQzdWeatherPhenomenaVo> extends IBaseApiService {
///     Call<ResultBean<D>> getWeatherData(@Query("lat") String lat, @Query("lng") String lng);
///}
///```
/// > **因为 {@link retrofit2.Retrofit#create(Class)} 对接口是否存在泛型参数进行了限制。**
/// > > 若接口定义时存在泛型参数，会触发 {@link java.lang.IllegalArgumentException} 异常。
public interface IBaseApiService {
}
