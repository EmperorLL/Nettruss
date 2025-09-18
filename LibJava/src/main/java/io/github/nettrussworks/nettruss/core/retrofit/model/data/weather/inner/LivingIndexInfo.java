package io.github.nettrussworks.nettruss.core.retrofit.model.data.weather.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;


public class LivingIndexInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 4201L;

    /**
     * 建议
     */
    @JSONField(name = "content")
    public String content;
    /**
     * 预测时间
     */
    @JSONField(name = "forecastTime")
    public Date forecastTime;
    /**
     * 水平
     */
    @JSONField(name = "level")
    public String level;
    /**
     * 报告时间
     */
    @JSONField(name = "reportTime")
    public Date reportTime;

    /**
     * 类型
     */
    @JSONField(name = "type")
    public String type;

    @NonNull
    @Override
    public String toString() {
        return "LivingIndexInfo{" +
                "content='" + content + '\'' +
                ", forecastTime='" + forecastTime + '\'' +
                ", level='" + level + '\'' +
                ", reportTime='" + reportTime + '\'' +
                ", type='" + type + '\'' +
                '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}
