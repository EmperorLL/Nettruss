package io.github.nettrussworks.nettruss.core.eventbus.themes;

import androidx.annotation.Nullable;

import io.github.nettrussworks.nettruss.core.retrofit.model.PageDomain;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.themes.BaseQzdThemesListVo;

@SuppressWarnings("ClassCanBeRecord")
public class ThemesListDataEvent {
    public final boolean isBlank;
    @Nullable
    public final PageDomain<BaseQzdThemesListVo> data;

    public ThemesListDataEvent(boolean isBlank, @Nullable PageDomain<BaseQzdThemesListVo> data) {
        this.isBlank = isBlank;
        this.data = data;
    }
}
