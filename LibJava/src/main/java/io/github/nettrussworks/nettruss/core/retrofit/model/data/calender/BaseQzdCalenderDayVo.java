package io.github.nettrussworks.nettruss.core.retrofit.model.data.calender;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.inner.AlmanacInfo;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.inner.LunarInfo;

public class BaseQzdCalenderDayVo extends BaseQzdCalenderVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 6100L;

    /**
     * 黄历信息
     */
    @JSONField(name = "almanac")
    public AlmanacInfo almanac;
    /**
     * 日历类型：0-普通日 1-法定假日 2-调休补班
     */
    @JSONField(name = "calendarType")
    public long calendarType;
    /**
     * 公历日期
     */
    @JSONField(name = "day")
    public long day;
    /**
     * 一年中的第几天
     */
    @JSONField(name = "dayInYear")
    public long dayInYear;
    /**
     * 日期备注，例如：劳动节、调休补班
     */
    @JSONField(name = "dayNote")
    public String dayNote;
    /**
     * 节日
     */
    @JSONField(name = "festivals")
    public List<String> festivals;
    /**
     * 儒略日
     */
    @JSONField(name = "julianDay")
    public double julianDay;
    /**
     * 是否为闰年
     */
    @JSONField(name = "leapYear")
    public boolean leapYear;
    /**
     * 农历
     */
    @JSONField(name = "lunar")
    public LunarInfo lunar;
    /**
     * 该月最大天数
     */
    @JSONField(name = "maxDayInMonth")
    public long maxDayInMonth;
    /**
     * 公历月份
     */
    @JSONField(name = "month")
    public long month;
    /**
     * 节气
     */
    @JSONField(name = "solarTerm")
    public String solarTerm;
    /**
     * 节气第几天
     */
    @JSONField(name = "solarTermDay")
    public long solarTermDay;
    /**
     * 星座
     */
    @JSONField(name = "starSign")
    public String starSign;
    /**
     * 星期
     */
    @JSONField(name = "week")
    public String week;
    /**
     * 一年中的第几周
     */
    @JSONField(name = "weekInYear")
    public long weekInYear;
    /**
     * 公历年份
     */
    @JSONField(name = "year")
    public long year;

    @NonNull
    @Override
    public String toString() {
        return "BaseQzdCalenderDayVo{" +
               "almanac=" + almanac +
               ", calendarType=" + calendarType +
               ", day=" + day +
               ", dayInYear=" + dayInYear +
               ", dayNote='" + dayNote + '\'' +
               ", festivals=" + festivals +
               ", julianDay=" + julianDay +
               ", leapYear=" + leapYear +
               ", lunar=" + lunar +
               ", maxDayInMonth=" + maxDayInMonth +
               ", month=" + month +
               ", solarTerm='" + solarTerm + '\'' +
               ", solarTermDay=" + solarTermDay +
               ", starSign='" + starSign + '\'' +
               ", week='" + week + '\'' +
               ", weekInYear=" + weekInYear +
               ", year=" + year +
               "} ";
    }

    @Override
    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}
