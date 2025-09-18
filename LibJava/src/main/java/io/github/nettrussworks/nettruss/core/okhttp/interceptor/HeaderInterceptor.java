package io.github.nettrussworks.nettruss.core.okhttp.interceptor;

import androidx.annotation.NonNull;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import io.github.nettrussworks.nettruss.core.utils.MachineUtil;

public class HeaderInterceptor implements Interceptor {
    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        Request request = original.newBuilder()
                .addHeader("isDark", MachineUtil.isSupportDarkMode() ? "1" : "0")
                .addHeader("appId", MachineUtil.getAppVersion())
                .addHeader("platform", MachineUtil.getPlatform())
                .addHeader("productUiId", MachineUtil.getPlatformUiId())
                .addHeader("serialno", MachineUtil.getSerialno())
                .method(original.method(), original.body())
                .build();
        return chain.proceed(request);
    }
}
