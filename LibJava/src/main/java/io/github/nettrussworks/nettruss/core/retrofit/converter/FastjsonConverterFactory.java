package io.github.nettrussworks.nettruss.core.retrofit.converter;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

public class FastjsonConverterFactory extends Converter.Factory {
    public static FastjsonConverterFactory create() {
        return new FastjsonConverterFactory();
    }

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(@NonNull Type type, @NonNull Annotation[] annotations, @NonNull Retrofit retrofit) {
        return new FastjsonResponseBodyConverter<>(type);
    }

    @Override
    public Converter<?, RequestBody> requestBodyConverter(@NonNull Type type, @NonNull Annotation[] annotations,
                                                          @NonNull Annotation[] methodAnnotations, @NonNull Retrofit retrofit) {
        return new FastjsonRequestBodyConverter<>();
    }

    // 响应体转换器
    static class FastjsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
        private final Type type;

        FastjsonResponseBodyConverter(Type type) {
            this.type = type;
        }

        @Override
        public T convert(ResponseBody value) throws IOException {
            String json = value.string();
            return JSON.parseObject(json, type, Feature.IgnoreNotMatch);
        }
    }

    // 请求体转换器（可选）
    static class FastjsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
        @Override
        public RequestBody convert(@NonNull T value) {
            String json = JSON.toJSONString(value);
            return RequestBody.create(json, okhttp3.MediaType.parse("application/json; charset=UTF-8"));
        }
    }
}
