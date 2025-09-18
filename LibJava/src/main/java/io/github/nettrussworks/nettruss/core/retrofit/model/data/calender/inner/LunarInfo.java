package io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.inner;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;

public class LunarInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 6101L;

    /**
     * 农历日中文
     */
    @JSONField(name = "cnDay")
    public String cnDay;
    /**
     * 农历月中文
     */
    @JSONField(name = "cnMonth")
    public String cnMonth;
    /**
     * 干支日
     */
    @JSONField(name = "cyclicalDay")
    public String cyclicalDay;
    /**
     * 干支月
     */
    @JSONField(name = "cyclicalMonth")
    public String cyclicalMonth;
    /**
     * 干支年
     */
    @JSONField(name = "cyclicalYear")
    public String cyclicalYear;
    /**
     * 农历日期
     */
    @JSONField(name = "day")
    public long day;
    /**
     * 胎神占方
     */
    @JSONField(name = "fetalPosition")
    public String fetalPosition;
    /**
     * 农历月最大天数
     */
    @JSONField(name = "maxDayInMonth")
    public long maxDayInMonth;
    /**
     * 农历月份 -（负数代表闰月 数字几代表润几月）
     */
    @JSONField(name = "month")
    public long month;
    /**
     * 九星
     */
    @JSONField(name = "nineStars")
    public String nineStars;
    /**
     * 月相
     */
    @JSONField(name = "phase")
    public String phase;
    /**
     * 季节
     */
    @JSONField(name = "season")
    public String season;
    /**
     * 六曜
     */
    @JSONField(name = "sixStar")
    public String sixStar;
    /**
     * 农历年份
     */
    @JSONField(name = "year")
    public long year;
    /**
     * 生肖
     */
    @JSONField(name = "zodiac")
    public String zodiac;

    @NonNull
    @Override
    public String toString() {
        return "LunarInfo{" +
               "cnDay='" + cnDay + '\'' +
               ", cnMonth='" + cnMonth + '\'' +
               ", cyclicalDay='" + cyclicalDay + '\'' +
               ", cyclicalMonth='" + cyclicalMonth + '\'' +
               ", cyclicalYear='" + cyclicalYear + '\'' +
               ", day=" + day +
               ", fetalPosition='" + fetalPosition + '\'' +
               ", maxDayInMonth=" + maxDayInMonth +
               ", month=" + month +
               ", nineStars='" + nineStars + '\'' +
               ", phase='" + phase + '\'' +
               ", season='" + season + '\'' +
               ", sixStar='" + sixStar + '\'' +
               ", year=" + year +
               ", zodiac='" + zodiac + '\'' +
               '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }

}
