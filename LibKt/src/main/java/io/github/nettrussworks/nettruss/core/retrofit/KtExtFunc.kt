package io.github.nettrussworks.nettruss.core.retrofit

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean

import retrofit2.await

sealed class QzdResult<out T> {
    data class Success<out T>(val data: T) : QzdResult<T>()
    data class ServerError(val code: String, val message: String) : QzdResult<Nothing>()
    data class Error(val exception: Exception) : QzdResult<Nothing>()
    data object Empty : QzdResult<Nothing>()
}

/**
 * 封装网络请求的通用方法
 * @param call 网络请求的挂起函数，可以使用 [retrofit2.Call.await] 来将 [retrofit2.Call] 对象转换为挂起函数
 * @return 返回一个通用的 Result 封装类，包含成功数据或异常信息
 */
suspend fun <T> getResult(call: suspend () -> ResultBean<T>): QzdResult<T> =
    withContext(Dispatchers.IO) {
        try {
            val response: ResultBean<T> = call()
            if (response.isPerfectResult) {
                val data = response.data
                if (data is PageDomain<*> && data.isRecordsEmpty) QzdResult.Empty
                else QzdResult.Success(data!!)
            } else if (response.isSuccess) QzdResult.Empty
            else QzdResult.ServerError(response.code, response.message)

        } catch (e: Exception) {
            // 捕获网络异常、解析异常等
            // 这是客户端问题，我们把它封装成 ClientError
            QzdResult.Error(e)
        }
    }