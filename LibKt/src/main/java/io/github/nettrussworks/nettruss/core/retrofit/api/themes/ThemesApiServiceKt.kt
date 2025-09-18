package io.github.nettrussworks.nettruss.core.retrofit.api.themes

import io.github.nettrussworks.nettruss.core.BackendConnection
import io.github.nettrussworks.nettruss.core.retrofit.api.themes.ThemesApiServiceKt.Companion.get
import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean
import io.github.nettrussworks.nettruss.core.retrofit.model.data.themes.BaseQzdThemesListVo

open class ThemesApiServiceKt : IThemesApiServiceKt {
    /**
     * 为了兼容旧版本，公共化了该构造函数
     *
     * 原则上可以直接通过该构造函数创建出新的实例，但新版内部做了单例处理，建议使用 [get]
     */
    constructor()

    private class Holder {
        companion object {
            @JvmField
            val INSTANCE = ThemesApiServiceKt()
        }
    }

    companion object {
        @JvmStatic
        fun get(): ThemesApiServiceKt = Holder.INSTANCE
    }

    fun getApiService(): IThemesApiServiceKt =
        BackendConnection.getApiService(IThemesApiServiceKt::class.java)

    override suspend fun getThemeList(
        pageCur: String,
        pageSize: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?> =
        getApiService().getThemeList(pageCur, pageSize)

    override suspend fun getThemeList(
        pageCur: String,
        pageSize: String,
        categoryKey: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?> =
        getApiService().getThemeList(pageCur, pageSize, categoryKey)

    override suspend fun getThemeList(params: Map<String, String>): ResultBean<PageDomain<BaseQzdThemesListVo?>?> =
        getApiService().getThemeList(params)

    override suspend fun getThemeListByCarId(
        pageCur: String,
        pageSize: String
    ): ResultBean<PageDomain<BaseQzdThemesListVo?>?> =
        getApiService().getThemeListByCarId(pageCur, pageSize)

    override suspend fun updateThemeHeat(themeId: String): ResultBean<PageDomain<BaseQzdThemesListVo?>?> =
        getApiService().updateThemeHeat(themeId)

    override suspend fun auth(uiId: String): ResultBean<Boolean> = getApiService().auth(uiId)
}