package io.github.nettrussworks.nettruss.core.retrofit.receiver.calender;

import io.github.nettrussworks.nettruss.core.retrofit.receiver.BaseQzdReceiver;

public abstract class BaseCalenderReceiver<T> extends BaseQzdReceiver<T> {

    public static final int INVALID_VALUE = -1;

    /**
     * 获取日历信息
     * <p>
     *
     * 注意：
     *
     * @param year  年份
     * @param month 月份
     * @param day   日
     *
     */
    public final void fetch(int year, int month, int day) {
        if (isFetching) return;
        fetchExecute();
        execute(year, month, day);
    }

    /**
     * 获取日历信息
     *
     * @param year  年份
     * @param month 月份
     */
    protected abstract void execute(int year, int month, int day);
}
