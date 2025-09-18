package io.github.nettrussworks.nettruss.core.factories;

import androidx.annotation.NonNull;

import okhttp3.OkHttpClient;
import retrofit2.Converter;
import retrofit2.Retrofit;

public class RetrofitFactory {

    public static Retrofit getRetrofit(String url) {
        return new Retrofit.Builder().baseUrl(url).build();
    }

    public static Retrofit getRetrofit(String url, @NonNull OkHttpClient client) {
        return new Retrofit.Builder().baseUrl(url).client(client).build();
    }

    public static Retrofit getRetrofit(String url, @NonNull Converter.Factory... factories) {
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.baseUrl(url);
        for (Converter.Factory factory : factories) {

            builder.addConverterFactory(factory);
        }

        return builder.build();
    }

    public static Retrofit getRetrofit(String url, @NonNull OkHttpClient client, @NonNull Converter.Factory... factories) {
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.baseUrl(url);
        builder.client(client);
        for (Converter.Factory factory : factories) {
            builder.addConverterFactory(factory);
        }
        return builder.build();
    }
}
