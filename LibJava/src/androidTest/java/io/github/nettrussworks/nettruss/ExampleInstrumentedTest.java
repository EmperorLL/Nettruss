package io.github.nettrussworks.nettruss;

import static org.junit.Assert.assertEquals;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import io.github.nettrussworks.nettruss.core.retrofit.api.weather.WeatherApiService;
import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseQzdCallback;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;
import retrofit2.Call;
import retrofit2.Response;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        // Context of the app under test.
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("qzd.network.backend.test", appContext.getPackageName());
    }

    boolean isDone = false;

    @Test
    public void test() throws Exception {
        WeatherApiService weatherApiService = new WeatherApiService();
        Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call = weatherApiService.getPhenomena("22.212121212", "113.131331311");
        call.enqueue(new BaseQzdCallback<>() {
            @Override
            public void onDone(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                               @NonNull Response<ResultBean<BaseQzdWeatherPhenomenaVo>> response,
                               @NonNull BaseQzdWeatherPhenomenaVo data) {
                log(data.toJsonString());
                isDone = true;
            }

            @Override
            public void onError(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                                @NonNull Throwable t) {
                log(t.getMessage());
                isDone = true;
            }

            @Override
            public void onEmpty(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                                @NonNull Response<ResultBean<BaseQzdWeatherPhenomenaVo>> response) {
                log("empty");
                isDone = true;
            }

            @Override
            public void notifyGlobalEmpty(String fromID) {

            }

            @Override
            public void notifyGlobalError(String fromID) {

            }

            @Override
            public void notifyGlobalDone(String fromID) {

            }
        });
        while (!isDone) {
            Thread.sleep(1000);
        }
    }

    private void log(String msg) {
        Log.e("tag", msg);
    }
}