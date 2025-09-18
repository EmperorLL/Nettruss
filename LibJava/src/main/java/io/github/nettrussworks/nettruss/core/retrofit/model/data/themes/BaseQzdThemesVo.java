package io.github.nettrussworks.nettruss.core.retrofit.model.data.themes;

import java.io.Serial;
import java.io.Serializable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.BaseVo;

public abstract class BaseQzdThemesVo extends BaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 2000L;

    public int progress = 0;
    public boolean isDownloading = false;
    public boolean isComplete = false;

    public boolean fromServer = true;
}
