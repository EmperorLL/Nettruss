package io.github.nettrussworks.nettruss;

import androidx.annotation.NonNull;

import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import io.github.lyp.network.BuildConfig;
import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.factories.OkhttpFactory;
import io.github.nettrussworks.nettruss.core.factories.RetrofitFactory;
import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody;
import io.github.nettrussworks.nettruss.core.okhttp.listeners.UploadProgressListener;
import io.github.nettrussworks.nettruss.core.retrofit.api.calender.ICalenderApiService;
import io.github.nettrussworks.nettruss.core.retrofit.converter.FastjsonConverterFactory;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.BaseQzdCalenderDayVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdLivingIndexVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherAirVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

import static org.junit.Assert.*;

public class RetrofitTest {
    private static final String BASE_URL = BuildConfig.BASE_API;
    private static final ExecutorService executorPool = Executors.newSingleThreadExecutor();

    @Test
    public void testGetWeatherPhenomena() throws Exception {
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        TestWeatherApiService apiService = retrofit.create(TestWeatherApiService.class);
        Call<ResultBean<BaseQzdWeatherPhenomenaVo>> result = apiService.getWeatherPhenomenaSub("22.577587925663718", "113.91351599748566");
        retrofit2.Response<ResultBean<BaseQzdWeatherPhenomenaVo>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<BaseQzdWeatherPhenomenaVo> body = execute.body();
        assertNotNull(body);
        log("Code=" + body.code);
        log("Message=" + body.message);
        assertTrue(body.isPerfectResult());

        BaseQzdWeatherPhenomenaVo vo = body.data;
        assertNotNull(vo);

        String str = vo.toString();
        log(str);

        String jsonStr = vo.toJsonString();
        log(jsonStr);

        log("getEnd");
    }

    @Test
    public void testGetWeatherAir() throws Exception {
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        TestWeatherApiService apiService = retrofit.create(TestWeatherApiService.class);
        Call<ResultBean<BaseQzdWeatherAirVo>> result = apiService.getWeatherAirSub("22.577587925663718", "113.91351599748566");
        retrofit2.Response<ResultBean<BaseQzdWeatherAirVo>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<BaseQzdWeatherAirVo> body = execute.body();
        assertNotNull(body);
        log("Code=" + body.code);
        log("Message=" + body.message);
        assertTrue(body.isPerfectResult());

        BaseQzdWeatherAirVo vo = body.data;
        assertNotNull(vo);

        String str = vo.toString();
        log(str);

        String jsonStr = vo.toJsonString();
        log(jsonStr);

        log("getEnd");
    }

    @Test
    public void testGetLivingIndex() throws Exception {
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        TestWeatherApiService apiService = retrofit.create(TestWeatherApiService.class);
        Call<ResultBean<BaseQzdLivingIndexVo>> result = apiService.getLivingIndexSub("22.577587925663718", "113.91351599748566");
        retrofit2.Response<ResultBean<BaseQzdLivingIndexVo>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<BaseQzdLivingIndexVo> body = execute.body();
        assertNotNull(body);
        log("Code=" + body.code);
        log("Message=" + body.message);
        assertTrue(body.isPerfectResult());

        BaseQzdLivingIndexVo vo = body.data;
        assertNotNull(vo);

        String str = vo.toString();
        log(str);

        String jsonStr = vo.toJsonString();
        log(jsonStr);

        log("getEnd");
    }

    @Test
    public void testGetLogTmpUrl() throws Exception {
        log("getStart");
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("isDark", "1")
                                        .addHeader("appId", "20250625-203238")
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        TestLogApiService logService = retrofit.create(TestLogApiService.class);
        Call<ResultBean<BaseQzdLogGenerateVo>> result = logService.generateTmpUrl();
        retrofit2.Response<ResultBean<BaseQzdLogGenerateVo>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<BaseQzdLogGenerateVo> body = execute.body();
        assertNotNull(body);
        assertTrue(body.isPerfectResult());

        BaseQzdLogGenerateVo vo = body.data;
        assertNotNull(vo);

        String url = vo.temporaryUrl;
        String contentType = vo.contentType;
        assertNotNull(url);
        log(contentType);

        UploadRequestBody requestBody = new UploadRequestBody(
                RequestBody.create(
                        Files.readAllBytes(new File(
                                "C:\\Users\\Administrator\\Desktop\\log.zip1"
                        ).toPath()),
                        MediaType.parse(contentType)
                ),
                new UploadProgressListener() {
                    @Override
                    public void onStart() {
                        log("UploadFinish");
                    }

                    @Override
                    public void onProgress(long bytesWritten, long contentLength) {
                        log(bytesWritten + " / " + contentLength);
                    }

                    @Override
                    public void onFinish(boolean success) {
                        log("UploadFinish");
                    }
                });

        Call<ResponseBody> uploadResult = logService.uploadLog(url, requestBody);
        retrofit2.Response<ResponseBody> upload = uploadResult.execute();
        assertNotNull(upload);

        Call<ResultBean<BaseQzdLogSuccessVo>> successResult = logService.uploadSuccess(
                new HashMap<>()
        );
        retrofit2.Response<ResultBean<BaseQzdLogSuccessVo>> execute1 = successResult.execute();
        assertNotNull(execute1);
        assertTrue(execute1.isSuccessful());
        log("getEnd");
    }

    @Test
    public void testGetCalenderMonth() throws Exception {
        log("getStart");
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        30, 30, 30,
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("isDark", "1")
                                        .addHeader("appId", "20250625-203238")
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        ICalenderApiService apiService = retrofit.create(ICalenderApiService.class);
        Call<ResultBean<List<BaseQzdCalenderDayVo>>> result = apiService.getMonthInfo(2025, 7);
        retrofit2.Response<ResultBean<List<BaseQzdCalenderDayVo>>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<List<BaseQzdCalenderDayVo>> body = execute.body();
        assertNotNull(body);
        assertTrue(body.isPerfectResult());

        List<BaseQzdCalenderDayVo> data = body.data;
        assertNotNull(data);
        for (BaseQzdCalenderDayVo vo : data) {
            log(vo.toJsonString());
        }
        log("getEnd");
    }

    @Test
    public void testGetCalenderToday() throws Exception {
        log("getStart");
        Retrofit retrofit = RetrofitFactory.getRetrofit(
                BASE_URL,
                OkhttpFactory.getOkHttpClient(
                        30, 30, 30,
                        new Dispatcher(executorPool),
                        new Interceptor() {
                            @NonNull
                            @Override
                            public Response intercept(@NonNull Chain chain) throws IOException {
                                Request original = chain.request();
                                Request request = original.newBuilder()
                                        .addHeader("isDark", "1")
                                        .addHeader("appId", "20250625-203238")
                                        .addHeader("platform", "QZD_G6")
                                        .addHeader("productUiId", "G6_AerPai")
                                        .addHeader("serialno", "G6656fcf99a903066")
                                        .method(original.method(), original.body())
                                        .build();
                                return chain.proceed(request);
                            }
                        }
                ),
                new FastjsonConverterFactory()
        );

        ICalenderApiService apiService = retrofit.create(ICalenderApiService.class);
        Call<ResultBean<BaseQzdCalenderDayVo>> result = apiService.getToday();
        retrofit2.Response<ResultBean<BaseQzdCalenderDayVo>> execute = result.execute();
        assertTrue(execute.isSuccessful());

        ResultBean<BaseQzdCalenderDayVo> body = execute.body();
        assertNotNull(body);
        assertTrue(body.isPerfectResult());

        BaseQzdCalenderDayVo data = body.data;
        assertNotNull(data);
        log(data.toJsonString());
        log("getEnd");
    }

    public interface TestLogApiService {
        @GET(ApiConstant.Log.API_GENERATE)
        Call<ResultBean<BaseQzdLogGenerateVo>> generateTmpUrl();

        @NonNull
        @PUT
        Call<ResponseBody> uploadLog(@Url String url, @Body RequestBody fileBody);

        @NonNull
        @GET(ApiConstant.Log.API_SUCCESS)
        Call<ResultBean<BaseQzdLogSuccessVo>> uploadSuccess(@QueryMap Map<String, Object> params);
    }

    public interface TestWeatherApiService {
        /// 获取天气信息
        ///
        /// @param lng 经度
        /// @param lat 纬度
        @NonNull
        @GET(ApiConstant.Weather.API_PHENOMENA)
        Call<ResultBean<BaseQzdWeatherPhenomenaVo>> getWeatherPhenomenaSub(@Query("lat") String lat,
                                                                           @Query("lng") String lng);

        /// 获取生活指数
        ///
        /// @param lat 纬度
        /// @param lng 经度
        @NonNull
        @GET(ApiConstant.Weather.API_LIVING_INDEX)
        Call<ResultBean<BaseQzdLivingIndexVo>> getLivingIndexSub(@Query("lat") String lat,
                                                                 @Query("lng") String lng);

        /// 获取空气质量
        ///
        /// @param lat 纬度
        /// @param lng 经度
        @NonNull
        @GET(ApiConstant.Weather.API_AIR)
        Call<ResultBean<BaseQzdWeatherAirVo>> getWeatherAirSub(@Query("lat") String lat,
                                                               @Query("lng") String lng);
    }

    private void log(String msg) {
        System.out.println(msg);
    }
}
