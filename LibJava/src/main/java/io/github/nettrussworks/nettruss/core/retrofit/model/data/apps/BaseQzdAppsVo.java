package io.github.nettrussworks.nettruss.core.retrofit.model.data.apps;

import java.io.Serial;
import java.io.Serializable;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.BaseVo;

public abstract class BaseQzdAppsVo extends BaseVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1000L;

    public int progress = 0;
    public boolean isDownloading = false;
    public boolean isComplete = false;
}
