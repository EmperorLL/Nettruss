package io.github.nettrussworks.nettruss;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

import androidx.annotation.NonNull;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import androidx.test.platform.app.InstrumentationRegistry;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import qzd.network.backend.available.ability.Log;
import qzd.network.backend.available.ability.Weather;
import io.github.nettrussworks.nettruss.core.eventbus.log.LogGenerateDataEvent;
import io.github.nettrussworks.nettruss.core.eventbus.weather.WeatherPhenomenaDataEvent;
import qzd.network.backend.available.receiver.log.GenerateReceiver;
import qzd.network.backend.available.receiver.log.LogReceiversLifecycleRegistrar;
import qzd.network.backend.available.receiver.weather.PhenomenaReceiver;
import qzd.network.backend.available.receiver.weather.WeatherReceiversLifecycleRegistrar;
import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseQzdCallback;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.BaseQzdWeatherPhenomenaVo;
import retrofit2.Call;
import retrofit2.Response;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class EventBusTest {

    private static final String TEST_LAT = "22.12121212";
    private static final String TEST_LNG = "113.12121212";

    private final TestSubscriber subscriber = new TestSubscriber();

    @Before
    public void setUp() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() ->
                EventBus.getDefault().register(subscriber));
    }

    @Test
    public void testGetPhenomenaVoMethod_1() {

        Weather.getPhenomena(TEST_LAT, TEST_LNG, new BaseQzdCallback<>() {
            @Override
            public void onDone(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                               @NonNull Response<ResultBean<BaseQzdWeatherPhenomenaVo>> response,
                               @NonNull BaseQzdWeatherPhenomenaVo data) {
                log(data.toJsonString());
                EventBus.getDefault().postSticky(new WeatherPhenomenaDataEvent(false, data));
            }

            @Override
            public void onError(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                                @NonNull Throwable t) {
                log(t.toString());
                EventBus.getDefault().postSticky(new WeatherPhenomenaDataEvent(true, null));
            }

            @Override
            public void onEmpty(@NonNull Call<ResultBean<BaseQzdWeatherPhenomenaVo>> call,
                                @NonNull Response<ResultBean<BaseQzdWeatherPhenomenaVo>> response) {
                log("null");
                EventBus.getDefault().postSticky(new WeatherPhenomenaDataEvent(true, null));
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

        Log.generateUrl(new BaseQzdCallback<>() {
            @Override
            public void onDone(@NonNull Call<ResultBean<BaseQzdLogGenerateVo>> call,
                               @NonNull Response<ResultBean<BaseQzdLogGenerateVo>> response,
                               @NonNull BaseQzdLogGenerateVo data) {
                log(data.toJsonString());
                EventBus.getDefault().postSticky(new LogGenerateDataEvent(false, data));
            }

            @Override
            public void onError(@NonNull Call<ResultBean<BaseQzdLogGenerateVo>> call,
                                @NonNull Throwable t) {
                log(t.toString());
                EventBus.getDefault().postSticky(new LogGenerateDataEvent(true, null));
            }

            @Override
            public void onEmpty(@NonNull Call<ResultBean<BaseQzdLogGenerateVo>> call,
                                @NonNull Response<ResultBean<BaseQzdLogGenerateVo>> response) {
                log("null");
                EventBus.getDefault().postSticky(new LogGenerateDataEvent(true, null));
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

        while (subscriber.logEvent == null) {}

        assertFalse(subscriber.logEvent.isBlank());
        assertNotNull(subscriber.logEvent.data());
        log(subscriber.logEvent.data().toJsonString());
    }

    @Test
    public void testGetPhenomenaVoMethod_2() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() -> {
            WeatherReceiversLifecycleRegistrar.register(WeatherReceiversLifecycleRegistrar.Feature.PHENOMENA);
            PhenomenaReceiver.get().fetch(TEST_LAT, TEST_LNG);

            LogReceiversLifecycleRegistrar.register(LogReceiversLifecycleRegistrar.Feature.GENERATE);
            GenerateReceiver.get().fetch();
        });

        while (subscriber.event == null) {}

        assertFalse(subscriber.event.isBlank());
        assertNotNull(subscriber.event.data());
        log(subscriber.event.data().toJsonString());
    }

    @After
    public void destroy() {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(() ->
                EventBus.getDefault().unregister(subscriber));
    }

    private void log(String msg) {
        System.out.println(msg);
    }

    static class TestSubscriber {
        public WeatherPhenomenaDataEvent event;

        public LogGenerateDataEvent logEvent;

        @Subscribe(threadMode = ThreadMode.MAIN)
        public void onMessageEvent(WeatherPhenomenaDataEvent event) {
            this.event = event;
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public void onLogGenerateEvent(LogGenerateDataEvent event) { this.logEvent = event;}
    }

}
