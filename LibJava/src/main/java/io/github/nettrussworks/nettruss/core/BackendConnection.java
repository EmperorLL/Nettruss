package io.github.nettrussworks.nettruss.core;

import android.app.Application;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.util.concurrent.ThreadFactoryBuilder;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

import io.github.nettrussworks.nettruss.core.retrofit.BaseQzdRetrofitClient;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.interfaces.IApiResponseHandler;
import io.github.nettrussworks.nettruss.core.utils.LogUtil;
import io.github.nettrussworks.nettruss.core.utils.MachineUtil;

public class BackendConnection extends BaseQzdRetrofitClient {

    private static final String BASE_URL = BuildConfig.BASE_API;
    public static final int DEFAULT_POOL_SIZE = 8;

    public enum PoolType {
        SINGLE(),
        FIXED(DEFAULT_POOL_SIZE),
        CACHE();

        @IntRange(from = 1)
        private int poolSize;

        PoolType() {
        }

        PoolType(@IntRange(from = 1) int defaultSize) {
            this.poolSize = defaultSize;
        }

        @IntRange(from = 1)
        public int getPoolSize() {
            return poolSize;
        }

        public PoolType setPoolSize(@IntRange(from = 1) int size) {
            this.poolSize = size;
            return this;
        }
    }

    private BackendConnection(ExecutorService executorPool) {
        super(BASE_URL, executorPool);
        LogUtil.i("Qzd Backend Core is Starting...");
    }

    private static class Holder {
        private static final ThreadFactory threadFactory = new ThreadFactoryBuilder()
                .setNameFormat("BackendConnectionPool-%d")
                .build();
        private static final BackendConnection CLIENT =
                new BackendConnection(getPool(PoolType.FIXED.setPoolSize(DEFAULT_POOL_SIZE)));

        private static ExecutorService getPool(@NonNull PoolType type) {
            return switch (type) {
                case SINGLE -> Executors.newSingleThreadExecutor(threadFactory);
                case FIXED -> Executors.newFixedThreadPool(type.getPoolSize(), threadFactory);
                case CACHE -> Executors.newCachedThreadPool(threadFactory);
            };
        }
    }

    public static BackendConnection getInstance() {
        return Holder.CLIENT;
    }

    public static void init(@NonNull Application app, @NonNull LifecycleOwner owner) {
        init(app, owner, LogUtil.LogType.SINGLE, LogUtil.LogType.SINGLE, LogUtil.LogType.SINGLE);
    }

    public static void init(@NonNull Application app, @NonNull LifecycleOwner owner,
                            LogUtil.LogType printLogType,
                            LogUtil.LogType printInWriteLogType,
                            LogUtil.LogType writeLogType) {
        MachineUtil.get().bindLifecycle(app, owner);
        LogUtil.init("QzdBackend", printLogType, printInWriteLogType, writeLogType);
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getAppsResponseHandlers() {
        return getInstance().appsResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getThemesResponseHandlers() {
        return getInstance().themesResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getOtaResponseHandlers() {
        return getInstance().otaResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getLogResponseHandlers() {
        return getInstance().logResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getWeatherResponseHandlers() {
        return getInstance().weatherResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getToolResponseHandlers() {
        return getInstance().toolResponseHandlers;
    }

    @NonNull
    protected static ConcurrentHashMap<String, IApiResponseHandler> getCalenderResponseHandlers() {
        return getInstance().calenderResponseHandlers;
    }

    @NonNull
    protected ConcurrentHashMap<String, IApiResponseHandler> getResponseHandlers(@NonNull ListenerType type) {
        return switch (type) {
            case APPS -> getAppsResponseHandlers();
            case THEMES -> getThemesResponseHandlers();
            case OTA -> getOtaResponseHandlers();
            case LOG -> getLogResponseHandlers();
            case WEATHER -> getWeatherResponseHandlers();
            case TOOL -> getToolResponseHandlers();
            case CALENDER -> getCalenderResponseHandlers();
        };
    }

    public static <T extends IBaseApiService> T getApiService(Class<T> clazz) {
        return getInstance().retrofit.create(clazz);
    }

    public abstract static class Ability {
        protected static void addResponseHandler(@NonNull ListenerType type,
                                                 String ID,
                                                 @NonNull IApiResponseHandler listener) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .put(ID, listener);
        }

        protected static void removeResponseHandler(@NonNull ListenerType type,
                                                    String ID) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .remove(ID);
        }

        protected static void removeResponseHandler(@NonNull ListenerType type,
                                                    String ID,
                                                    @NonNull IApiResponseHandler listener) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .remove(ID, listener);
        }

        protected static void clearResponseHandlers(@NonNull ListenerType type) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .clear();
        }

        protected static void notifyGlobalFetching(@NonNull ListenerType type, String fromID) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .forEach((s, listener) ->
                            listener.globalFetching(fromID)
                    );
        }

        protected static void notifyGlobalError(@NonNull ListenerType type, String fromID) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .forEach((s, listener) ->
                            listener.onGlobalDataError(fromID)
                    );
        }

        protected static void notifyGlobalEmpty(@NonNull ListenerType type, String fromID) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .forEach((s, listener) ->
                            listener.onGlobalDataEmpty(fromID)
                    );
        }

        protected static void notifyGlobalDone(@NonNull ListenerType type, String fromID) {
            BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .forEach((s, listener) ->
                            listener.onGlobalDataDone(fromID)
                    );
        }

        protected static void notifyFetching(@NonNull ListenerType type, String toID) {
            IApiResponseHandler listener = BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .get(toID);
            if (listener != null) listener.fetching();
        }

        protected static void notifyEmpty(@NonNull ListenerType type, String toID) {
            IApiResponseHandler listener = BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .get(toID);
            if (listener != null) listener.onDataEmpty();
        }

        protected static void notifyDone(@NonNull ListenerType type, String toID) {
            IApiResponseHandler listener = BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .get(toID);
            if (listener != null) listener.onDataDone();
        }

        protected static void notifyError(@NonNull ListenerType type, String toID) {
            IApiResponseHandler listener = BackendConnection.getInstance()
                    .getResponseHandlers(type)
                    .get(toID);
            if (listener != null) listener.onDataError();
        }
    }
}

