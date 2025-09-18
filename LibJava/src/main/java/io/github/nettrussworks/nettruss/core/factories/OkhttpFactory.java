package io.github.nettrussworks.nettruss.core.factories;

import java.util.concurrent.TimeUnit;

import okhttp3.Dispatcher;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

public class OkhttpFactory {

    private static final int TIMEOUT = 15;

    public static OkHttpClient getOkHttpClient(Dispatcher dispatcher, Interceptor... interceptors) {
        return getOkHttpClient(TIMEOUT, TIMEOUT, dispatcher, interceptors);
    }

    public static OkHttpClient getOkHttpClient(int rdTmOut, int wtTmOut,
                                               Dispatcher dispatcher,
                                               Interceptor... interceptors) {
        return getOkHttpClient(TIMEOUT, rdTmOut, wtTmOut, dispatcher, interceptors);
    }

    public static OkHttpClient getOkHttpClient(int cntTmOut, int rdTmOut, int wtTmOut,
                                               Dispatcher dispatcher,
                                               Interceptor... interceptors) {
        return getOkHttpClient(cntTmOut, TimeUnit.SECONDS, rdTmOut, TimeUnit.SECONDS, wtTmOut, TimeUnit.SECONDS, dispatcher, interceptors);
    }

    public static OkHttpClient getOkHttpClient(int cntTmOut, TimeUnit cntTmUt,
                                               int rdTmOut, TimeUnit rdTmUt,
                                               int wtTmOut, TimeUnit wtTmUt,
                                               Dispatcher dispatcher,
                                               Interceptor... interceptors) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        for (Interceptor interceptor : interceptors) {
            builder.addInterceptor(interceptor);
        }
        return builder.connectTimeout(cntTmOut, cntTmUt)
                .readTimeout(rdTmOut, rdTmUt)
                .writeTimeout(wtTmOut, wtTmUt)
                .dispatcher(dispatcher)
                .build();
    }
}