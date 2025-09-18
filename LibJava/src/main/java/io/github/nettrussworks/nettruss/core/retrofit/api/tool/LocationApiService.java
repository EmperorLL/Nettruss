package io.github.nettrussworks.nettruss.core.retrofit.api.tool;

import androidx.annotation.NonNull;

import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.tool.BaseQzdLocationVo;
import retrofit2.Call;
import retrofit2.http.Query;

public class LocationApiService implements ILocationApiService {
    public LocationApiService() {
    }

    private static final class Holder {
        public static final LocationApiService SERVICE = new LocationApiService();
    }

    public static LocationApiService get() {
        return Holder.SERVICE;
    }

    public ILocationApiService getApiService() {
        return BackendConnection.getApiService(ILocationApiService.class);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdLocationVo>>
    getLocation(@Query("lat") String lat,
                @Query("lng") String lng) {
        return getApiService().getLocation(lat, lng);
    }
}
