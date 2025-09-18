package io.github.nettrussworks.nettruss.core.retrofit.api.log;

import androidx.annotation.NonNull;

import java.util.Map;

import okhttp3.ResponseBody;
import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo;
import retrofit2.Call;

public class LogApiService implements ILogApiService {
    public LogApiService() {
    }

    private static final class Holder {
        public static final LogApiService SERVICE = new LogApiService();
    }

    public static LogApiService get() {
        return Holder.SERVICE;
    }

    public ILogApiService getApiService() {
        return BackendConnection.getApiService(ILogApiService.class);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdLogGenerateVo>> generateUrl() {
        return getApiService().generateUrl();
    }

    @NonNull
    @Override
    public Call<ResponseBody> uploadLog(@NonNull String url, @NonNull UploadRequestBody fileBody) {
        return getApiService().uploadLog(url, fileBody);
    }

    @NonNull
    @Override
    public Call<ResultBean<BaseQzdLogSuccessVo>> uploadSuccess(@NonNull Map<String, Object> params) {
        return getApiService().uploadSuccess(params);
    }

    @NonNull
    @Override
    public Call<ResultBean<Boolean>> auth(String pwd) {
        return getApiService().auth(pwd);
    }
}
