package io.github.nettrussworks.nettruss.core.retrofit.api.calender;

import java.util.List;

import io.github.nettrussworks.nettruss.core.BackendConnection;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.BaseQzdCalenderDayVo;
import retrofit2.Call;

public class CalenderApiService implements ICalenderApiService {
    public CalenderApiService() {
    }

    private static final class Holder {
        public static final CalenderApiService SERVICE = new CalenderApiService();
    }

    public static CalenderApiService get() {
        return Holder.SERVICE;
    }

    public ICalenderApiService getApiService() {
        return BackendConnection.getApiService(ICalenderApiService.class);
    }

    @Override
    public Call<ResultBean<List<BaseQzdCalenderDayVo>>>
    getMonthInfo(int year, int month) {
        return getApiService().getMonthInfo(year, month);
    }

    @Override
    public Call<ResultBean<BaseQzdCalenderDayVo>>
    getToday() {
        return getApiService().getToday();
    }

    @Override
    public Call<ResultBean<BaseQzdCalenderDayVo
            >> getDay(int year, int month, int day) {
        return getApiService().getDay(year, month, day);
    }
}
