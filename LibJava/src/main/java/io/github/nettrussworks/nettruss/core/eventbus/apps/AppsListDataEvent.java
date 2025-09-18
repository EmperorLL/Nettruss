package io.github.nettrussworks.nettruss.core.eventbus.apps;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.apps.BaseQzdAppsListVo;

@SuppressWarnings("ClassCanBeRecord")
public class AppsListDataEvent {
    public final boolean isBlank;
    @Nullable
    public final PageDomain<BaseQzdAppsListVo> data;

    public AppsListDataEvent(boolean isBlank, @Nullable PageDomain<BaseQzdAppsListVo> data) {
        this.isBlank = isBlank;
        this.data = data;
    }
}
