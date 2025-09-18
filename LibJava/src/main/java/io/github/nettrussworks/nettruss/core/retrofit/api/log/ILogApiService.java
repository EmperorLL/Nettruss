package io.github.nettrussworks.nettruss.core.retrofit.api.log;

import androidx.annotation.NonNull;

import java.util.Map;

import okhttp3.ResponseBody;
import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

public interface ILogApiService extends IBaseApiService {
    @NonNull
    @GET(ApiConstant.Log.API_GENERATE)
    Call<ResultBean<BaseQzdLogGenerateVo>>
    generateUrl();

    @NonNull
    @PUT
    Call<ResponseBody>
    uploadLog(@Url String url, @Body UploadRequestBody fileBody);

    @NonNull
    @GET(ApiConstant.Log.API_SUCCESS)
    Call<ResultBean<BaseQzdLogSuccessVo>>
    uploadSuccess(@NonNull @QueryMap Map<String, Object> params);

    @NonNull
    @GET(ApiConstant.Log.API_AUTH)
    Call<ResultBean<Boolean>>
    auth(@Query("pwd") String pwd);
}
