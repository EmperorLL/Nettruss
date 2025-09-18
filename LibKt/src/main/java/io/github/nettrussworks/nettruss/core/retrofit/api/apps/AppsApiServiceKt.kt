package io.github.nettrussworks.nettruss.core.retrofit.api.apps

import io.github.nettrussworks.nettruss.core.BackendConnection
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsListVo

open class AppsApiServiceKt : IAppsApiServiceKt {
    /**
     * 为了兼容旧版本，公共化了该构造函数
     *
     * 原则上可以直接通过该构造函数创建出新的实例，但新版内部做了单例处理，建议使用 [get]
     */
    constructor()

    private class Holder {
        companion object {
            @JvmField
            val INSTANCE = AppsApiServiceKt()
        }
    }

    companion object {
        @JvmStatic
        fun get(): AppsApiServiceKt = Holder.INSTANCE
    }

    fun getApiService(): IAppsApiServiceKt =
        BackendConnection.getApiService(IAppsApiServiceKt::class.java)

    override suspend fun getListByPlatform(
        pageCur: String,
        pageSize: String
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?> =
        getApiService().getListByPlatform(pageCur, pageSize)

    override suspend fun getListByPlatform(
        pageCur: String,
        pageSize: String,
        categoryKey: String
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?> =
        getApiService().getListByPlatform(pageCur, pageSize, categoryKey)

    override suspend fun getListByPlatform(
        params: Map<String, String>
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?> =
        getApiService().getListByPlatform(params)

    override suspend fun getListByCarId(
        pageCur: String,
        pageSize: String
    ): ResultBean<PageDomain<BaseQzdAppsListVo?>?> =
        getApiService().getListByCarId(pageCur, pageSize)
}