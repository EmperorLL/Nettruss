package io.github.nettrussworks.nettruss.core.retrofit.api.log

import okhttp3.ResponseBody
import io.github.nettrussworks.nettruss.core.constants.ApiConstant
import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Query
import retrofit2.http.QueryMap
import retrofit2.http.Url


interface ILogApiServiceKt : IBaseApiService {
    @GET(ApiConstant.Log.API_GENERATE)
    suspend fun generateUrl(): ResultBean<BaseQzdLogGenerateVo?>

    @PUT
    suspend fun uploadLog(@Url url: String, @Body fileBody: UploadRequestBody): ResponseBody

    @GET(ApiConstant.Log.API_SUCCESS)
    suspend fun uploadSuccess(@QueryMap params: MutableMap<String?, Any?> = mutableMapOf()): ResultBean<BaseQzdLogSuccessVo?>

    @GET(ApiConstant.Log.API_AUTH)
    suspend fun auth(@Query("pwd") pwd: String): ResultBean<Boolean>
}