package io.github.nettrussworks.nettruss.core.retrofit.api.log

import okhttp3.ResponseBody
import io.github.nettrussworks.nettruss.core.BackendConnection
import io.github.nettrussworks.nettruss.core.okhttp.UploadRequestBody
import io.github.nettrussworks.nettruss.core.retrofit.api.log.LogApiServiceKt.Companion.get
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogGenerateVo
import io.github.nettrussworks.nettruss.core.retrofit.model.data.log.BaseQzdLogSuccessVo

class LogApiServiceKt : ILogApiServiceKt {
    /**
     * 为了兼容旧版本，公共化了该构造函数
     *
     * 原则上可以直接通过该构造函数创建出新的实例，但新版内部做了单例处理，建议使用 [get]
     */
    constructor()

    private class Holder {
        companion object {
            @JvmField
            val INSTANCE = LogApiServiceKt()
        }
    }

    companion object {
        @JvmStatic
        fun get(): LogApiServiceKt = Holder.INSTANCE
    }

    fun getApiService(): ILogApiServiceKt =
        BackendConnection.getApiService(ILogApiServiceKt::class.java)

    override suspend fun generateUrl(): ResultBean<BaseQzdLogGenerateVo?> = getApiService().generateUrl()
    override suspend fun uploadLog(url: String, fileBody: UploadRequestBody): ResponseBody =
        getApiService().uploadLog(url, fileBody)

    override suspend fun uploadSuccess(params: MutableMap<String?, Any?>): ResultBean<BaseQzdLogSuccessVo?> =
        getApiService().uploadSuccess(params)

    override suspend fun auth(pwd: String): ResultBean<Boolean> = getApiService().auth(pwd)
}