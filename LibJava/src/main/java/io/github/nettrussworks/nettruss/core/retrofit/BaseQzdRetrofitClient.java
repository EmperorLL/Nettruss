package io.github.nettrussworks.nettruss.core.retrofit;

import androidx.annotation.NonNull;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

import okhttp3.Dispatcher;
import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.callback.BaseQzdCallback;
import io.github.nettrussworks.nettruss.core.factories.OkhttpFactory;
import io.github.nettrussworks.nettruss.core.factories.RetrofitFactory;
import io.github.nettrussworks.nettruss.core.okhttp.interceptor.HeaderInterceptor;
import io.github.nettrussworks.nettruss.core.retrofit.converter.FastjsonConverterFactory;
import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IApiResponseHandler;
import retrofit2.Retrofit;

/**
 * <h2>对后台的所有访问都应该继承于该类的子类中进行，且子类应该设定为单例模式。</h2>
 * <p>e.q.</p>
 * <pre><code>
 *  public class QzdRetrofitClient extends BaseQzdRetrofitClient {
 *      private QzdRetrofitClient() {
 *          super(BASE_URL, ExecutorService);
 *      }
 *
 *      private static class Holder {
 *          private static final QzdRetrofitClient CLIENT = new QzdRetrofitClient();
 *      }
 *
 *      public QzdRetrofitClient getInstance() {
 *          return Holder.CLIENT;
 *      }
 *
 *      public static <T extends IBaseApiService> T getApiService(Class<T> clazz) {
 *          return Holder.CLIENT.retrofit.create(clazz);
 *      }
 *  }
 * </code></pre>
 * <blockquote><p>注意： <code>getApiService(Class)</code> 方法是必须写的，所有都网络请求都基于该方法实现。</p></blockquote>
 * <p>如此，便实现了 <code>懒加载</code> + <code>线程安全</code> 的单例模式。</p>
 * <br/>
 * 当需要进行网络请求时，使用 <code>QzdRetrofitClient.getApiService(clazz)</code> 获取到 ApiService，
 * 接调用 <code>enqueue(callback)</code> 方法即可。
 * 传入的 callback 即为网络请求的回调。
 * <hr/>
 * <p>1. 如何发起网络请求参考 {@link IBaseApiService}</p>
 * <p>2. 如何实现网络请求的回调参考 {@link BaseQzdCallback}</p>
 * <p>3. 可参考 {@link BackendConnection}
 */
public abstract class BaseQzdRetrofitClient {

    public enum ListenerType {
        APPS,
        THEMES,
        OTA,
        LOG,
        WEATHER,
        TOOL,
        CALENDER
    }

    protected boolean isDestroy = false;

    protected Retrofit retrofit;

    protected BaseQzdRetrofitClient(final String url,
                                    @NotNull ExecutorService executorPool) {
        retrofit = createRetrofit(url, executorPool);
    }

    protected final ConcurrentHashMap<String, IApiResponseHandler> appsResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> themesResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> otaResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> logResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> weatherResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> toolResponseHandlers = new ConcurrentHashMap<>();
    protected final ConcurrentHashMap<String, IApiResponseHandler> calenderResponseHandlers = new ConcurrentHashMap<>();

    public final void resetExecutorPool(String url,
                                        @NotNull ExecutorService executorPool) {
        retrofit = createRetrofit(url, executorPool);
    }

    public final void restart(String url,
                              @NotNull ExecutorService executorPool) {
        if (!isDestroy) {
            appsResponseHandlers.clear();
            themesResponseHandlers.clear();
            otaResponseHandlers.clear();
            logResponseHandlers.clear();
            weatherResponseHandlers.clear();
            toolResponseHandlers.clear();
            calenderResponseHandlers.clear();
        }

        retrofit = createRetrofit(url, executorPool);
        isDestroy = false;
    }

    public final void destroy() {
        retrofit = null;
        appsResponseHandlers.clear();
        themesResponseHandlers.clear();
        otaResponseHandlers.clear();
        logResponseHandlers.clear();
        weatherResponseHandlers.clear();
        toolResponseHandlers.clear();
        calenderResponseHandlers.clear();
        isDestroy = true;
    }

    @NonNull
    private Retrofit createRetrofit(String url, ExecutorService executorPool) {
        return RetrofitFactory.getRetrofit(url,
                OkhttpFactory.getOkHttpClient(
                        new Dispatcher(executorPool),
                        new HeaderInterceptor()
                ),
                new FastjsonConverterFactory()
        );
    }
}
