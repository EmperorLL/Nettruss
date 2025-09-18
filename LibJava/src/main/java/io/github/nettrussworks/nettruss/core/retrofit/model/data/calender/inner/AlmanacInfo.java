package io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class AlmanacInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 6101L;

    /**
     * 吉神宜趋
     */
    @JSONField(name = "auspiciousGods")
    public List<String> auspiciousGods;
    /**
     * 冲
     */
    @JSONField(name = "conflictZodiac")
    public String conflictZodiac;
    /**
     * 日纳音
     */
    @JSONField(name = "daySound")
    public String daySound;
    /**
     * 煞
     */
    @JSONField(name = "inauspiciousDirection")
    public String inauspiciousDirection;
    /**
     * 凶神宜忌
     */
    @JSONField(name = "inauspiciousGods")
    public List<String> inauspiciousGods;
    /**
     * 忌
     */
    @JSONField(name = "ji")
    public List<String> ji;
    /**
     * 月纳音
     */
    @JSONField(name = "monthSound")
    public String monthSound;
    /**
     * 彭祖百忌
     */
    @JSONField(name = "pengZuTaboos")
    public List<String> pengZuTaboos;
    /**
     * 十二神
     */
    @JSONField(name = "twelveDeity")
    public String twelveDeity;
    /**
     * 年纳音
     */
    @JSONField(name = "yearSound")
    public String yearSound;
    /**
     * 宜
     */
    @JSONField(name = "yi")
    public List<String> yi;

    @NonNull
    @Override
    public String toString() {
        return "AlmanacInfo{" +
               "auspiciousGods=" + auspiciousGods +
               ", conflictZodiac='" + conflictZodiac + '\'' +
               ", daySound='" + daySound + '\'' +
               ", inauspiciousDirection='" + inauspiciousDirection + '\'' +
               ", inauspiciousGods=" + inauspiciousGods +
               ", ji=" + ji +
               ", monthSound='" + monthSound + '\'' +
               ", pengZuTaboos=" + pengZuTaboos +
               ", twelveDeity='" + twelveDeity + '\'' +
               ", yearSound='" + yearSound + '\'' +
               ", yi=" + yi +
               '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }

}