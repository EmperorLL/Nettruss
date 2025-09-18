package io.github.nettrussworks.nettruss.core.retrofit.api.calender;

import java.util.List;

import io.github.nettrussworks.nettruss.core.constants.ApiConstant;
import io.github.nettrussworks.nettruss.core.retrofit.api.IBaseApiService;
import io.github.nettrussworks.nettruss.core.retrofit.model.ResultBean;
import io.github.nettrussworks.nettruss.core.retrofit.model.data.calender.BaseQzdCalenderDayVo;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ICalenderApiService extends IBaseApiService {

    @GET(ApiConstant.Calendar.API_MONTH)
    Call<ResultBean<List<BaseQzdCalenderDayVo>>>
    getMonthInfo(@Query("year") int year, @Query("month") int month);

    @GET(ApiConstant.Calendar.API_TODAY)
    Call<ResultBean<BaseQzdCalenderDayVo>>
    getToday();

    @GET(ApiConstant.Calendar.API_DAY)
    Call<ResultBean<BaseQzdCalenderDayVo>>
    getDay(@Query("year") int year, @Query("month") int month, @Query("day") int day);
}
