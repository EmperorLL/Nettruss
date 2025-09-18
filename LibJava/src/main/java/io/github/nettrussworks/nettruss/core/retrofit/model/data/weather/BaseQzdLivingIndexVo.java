package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.util.List;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner.LivingIndexInfo;

public class BaseQzdLivingIndexVo extends BaseQzdWeatherVo {
    @Serial
    private static final long serialVersionUID = 4200L;

    /**
     * 生活指数列表
     */
    @JSONField(name = "livingIndices")
    public List<LivingIndexInfo> livingIndices;

    @NonNull
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("BaseQzdLivingIndexVo{livingIndices=[");

        for (LivingIndexInfo livingIndex : livingIndices) {
            sb.append(livingIndex.toString()).append(',').append(' ');
        }

        sb.replace(sb.length() - 2, sb.length(), "]");
        sb.append(", location=[").append(locationInfo).append("]}");

        return sb.toString();
    }

    @Override
    public String toJsonString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " =\n" +
                JSON.toJSONString(this, true);
    }
}
