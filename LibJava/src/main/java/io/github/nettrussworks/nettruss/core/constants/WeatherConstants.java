package io.github.nettrussworks.nettruss.core.constants;

import android.content.Context;
import android.graphics.drawable.Drawable;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;

import java.util.Locale;

public class WeatherConstants {
    /// ### 气象大数据平台天气现象数据模型
    /// > 详情请[点击查看](http://www.weatherdt.com/help.html#jksm)
    public static class WeatherDt {
        public enum Phenomena {
            SUNNY(                  0,   false,"sub_weather_0_icon","晴", "Sunny"),
            CLOUDY(                 1,   false,"sub_weather_1_icon","多云", "Cloudy"),
            OVERCAST(               2,   false,"sub_weather_2_icon","阴", "Overcast"),
            SHOWER(                 3,   false,"sub_weather_3_icon","阵雨", "Shower"),
            THUNDERSHOWER(          4,   false,"sub_weather_4_icon","雷阵雨",       "Thundershower"),
            THUNDERSHOWER_WITH_HAIL(5,   false,"sub_weather_5_icon","雷阵雨伴有冰雹", "Thundershower with hail"),
            SLEET(                  6,   false,"sub_weather_6_icon","雨夹雪", "Sleet"),
            LIGHT_RAIN(             7,   false,"sub_weather_7_icon","小雨", "Light rain"),
            MODERATE_RAIN(          8,   false,"sub_weather_8_icon","中雨", "Moderate rain"),
            HEAVY_RAIN(             9,   false,"sub_weather_9_icon","大雨", "Heavy rain"),
            STORM(                  10,  false,"sub_weather_10_icon","暴雨", "Storm"),
            HEAVY_STORM(            11,  false,"sub_weather_11_icon","大暴雨", "Heavy storm"),
            SEVERE_STORM(           12,  false,"sub_weather_12_icon","特大暴雨", "Severe storm"),
            SNOW_FLURRY(            13,  false,"sub_weather_13_icon","阵雪", "Snow flurry"),
            LIGHT_SNOW(             14,  false,"sub_weather_14_icon","小雪", "Light snow"),
            MODERATE_SNOW(          15,  false,"sub_weather_15_icon","中雪", "Moderate snow"),
            HEAVY_SNOW(             16,  false,"sub_weather_16_icon","大雪", "Heavy snow"),
            SNOWSTORM(              17,  false,"sub_weather_17_icon","暴雪", "Snowstorm"),
            FOGGY(                  18,  false,"sub_weather_18_icon","雾", "Foggy"),
            ICE_RAIN(               19,  false,"sub_weather_19_icon","冻雨", "Ice rain"),
            DUST_STORM(             20,  false,"sub_weather_20_icon","沙尘暴", "Dust storm"),
            LIGHT_TO_MODERATE_RAIN( 21,  false,"sub_weather_21_icon","小到中雨", "Light to moderate rain"),
            MODERATE_TO_HEAVY_RAIN( 22,  false,"sub_weather_22_icon","中到大雨", "Moderate to heavy rain"),
            HEAVY_RAIN_TO_STORM(    23,  false,"sub_weather_23_icon","大到暴雨", "Heavy rain to storm"),
            STORM_TO_HEAVY_STORM(   24,  false,"sub_weather_24_icon","暴雨到大暴雨", "Storm to heavy storm"),
            HEAVY_TO_SEVERE_STORM(  25,  false,"sub_weather_25_icon","大暴雨到特大暴雨", "Heavy to severe storm"),
            LIGHT_TO_MODERATE_SNOW( 26,  false,"sub_weather_26_icon","小到中雪", "Light to moderate snow"),
            MODERATE_TO_HEAVY_SNOW( 27,  false,"sub_weather_27_icon","中到大雪", "Moderate to heavy snow"),
            HEAVY_SNOW_TO_SNOWSTORM(28,  false,"sub_weather_28_icon","大到暴雪", "Heavy snow to snowstorm"),
            DUST(                   29,  false,"sub_weather_29_icon","浮尘", "Dust"),
            SAND(                   30,  false,"sub_weather_30_icon","扬沙", "Sand"),
            SANDSTORM(              31,  false,"sub_weather_31_icon","强沙尘暴", "Sandstorm"),
            DENSE_FOG(              32,  false,"sub_weather_32_icon","浓雾", "Dense fog"),
            STRONG_FOG(             49,  false,"sub_weather_49_icon","强浓雾", "Strong fog"),
            HAZE(                   53,  false,"sub_weather_53_icon","霾", "Haze"),
            MODERATE_HAZE(          54,  false,"sub_weather_54_icon","中度霾", "Moderate haze"),
            SEVERE_HAZE(            55,  false,"sub_weather_55_icon","重度霾", "Severe haze"),
            EXTREME_HAZE(           56,  false,"sub_weather_56_icon","严重霾", "Severe haze"),
            DENSE_FOGGY(            57,  false,"sub_weather_57_icon","大雾", "Dense fog"),
            EXTRA_HEAVY_FOG(        58,  false,"sub_weather_58_icon","特强浓雾", "Extra heavy fog"),
            UNKNOWN(                99,  false,"sub_weather_99_icon","无", "Unknown"),
            RAIN(                   301, false,"sub_weather_301_icon","雨", "Rain"),
            SNOW(                   302, false,"sub_weather_302_icon","雪", "Snow");

            private final int code;
            private final boolean night;
            private final String drawableName;
            private final String chineseName;
            private final String englishName;

            Phenomena(int code, boolean night, String drawableName, String chineseName, String englishName) {
                this.code = code;
                this.night = night;
                this.drawableName = drawableName;
                this.chineseName = chineseName;
                this.englishName = englishName;
            }

            public int getCode() {
                return code;
            }

            public boolean isNight() {
                return night;
            }

            @Deprecated
            public String getChineseName() {
                return chineseName;
            }

            @Deprecated
            public String getEnglishName() {
                return englishName;
            }

            public String getName() {
                if (Locale.getDefault().getLanguage().equals(Locale.CHINA.getLanguage())) {
                    return this.chineseName;
                } else {
                    return this.englishName;
                }
            }

            public String getDrawableName() {
                return drawableName;
            }

            @DrawableRes
            public int getDrawableId(@NonNull Context context) {
                return context.getResources().getIdentifier(
                        getDrawableName(),
                        "drawable",
                        context.getPackageName()
                );
            }

            public Drawable getDrawable(@NonNull Context context) {
                return ResourcesCompat.getDrawable(
                        context.getResources(),
                        getDrawableId(context),
                        context.getTheme()
                );
            }

            public static int getDrawableIdFromCode(@NonNull Context context, int code, boolean isNight) {
                return context.getResources().getIdentifier(
                        fromCode(code, isNight).getDrawableName(),
                        "drawable",
                        context.getPackageName()
                );
            }

            public static Drawable getDrawableFromCode(@NonNull Context context, int code, boolean isNight) {
                return ResourcesCompat.getDrawable(
                        context.getResources(),
                        getDrawableIdFromCode(context, code, isNight),
                        context.getTheme()
                );
            }

            public static Phenomena fromCode(int code, boolean isNight) {
                if (code == 0) {
                    for (Phenomena phenomenon : values()) {
                        if (phenomenon.getCode() == code && phenomenon.isNight() == isNight) {
                            return phenomenon;
                        }
                    }
                    throw new IllegalArgumentException("Unknown code: " + code);
                }
                for (Phenomena phenomenon : values()) {
                    if (phenomenon.getCode() == code) {
                        return phenomenon;
                    }
                }

                throw new IllegalArgumentException("Unknown code: " + code);
            }
        }

        public enum WindDirection {
            NO_WIND(    0, "无持续风向", "No wind"),
            NORTH_EAST( 1, "东北风", "Northeast"),
            EAST(       2, "东风", "East"),
            SOUTH_EAST( 3, "东南风", "Southeast"),
            SOUTH(      4, "南风", "South"),
            SOUTH_WEST( 5, "西南风", "Southwest"),
            WEST(       6, "西风", "West"),
            NORTH_WEST( 7, "西北风", "Northwest"),
            NORTH(      8, "北风", "North"),
            WHIRL_WIND( 9, "旋转风", "Whirl wind");

            private final int code;
            private final String cnName;
            private final String enName;
            WindDirection(int code, String cnName, String enName) {
                this.code = code;
                this.cnName = cnName;
                this.enName = enName;
            }

            public int getCode() {
                return this.code;
            }

            @Deprecated
            public String getCnName() {
                return this.cnName;
            }

            @Deprecated
            public String getEnName() {
                return this.enName;
            }

            public String getName() {
                if (Locale.getDefault().getLanguage().equals(Locale.CHINA.getLanguage())) {
                    return this.cnName;
                } else {
                    return this.enName;
                }
            }

            public static WindDirection fromCode(int code) {
                for (WindDirection direction : values()) {
                    if (direction.getCode() == code) {
                        return direction;
                    }
                }
                throw new IllegalArgumentException("Unknown code: " + code);
            }
        }

        public enum WindForce {
            MS_0_3(0,   "微风",       "< 5.4 m/s"),
            MS_3_4(1,   "3 ~ 4 级",   "5.5 ~ 7.9 m/s"),
            MS_4_5(2,   "4 ~ 5 级",   "8.0 ~ 10.7 m/s"),
            MS_5_6(3,   "5 ~ 6 级",   "10.8 ~ 13.8 m/s"),
            MS_6_7(4,   "6 ~ 7 级",   "13.9 ~ 17.1 m/s"),
            MS_7_8(5,   "7 ~ 8 级",   "17.2 ~ 20.7 m/s"),
            MS_8_9(6,   "8 ~ 9 级",   "20.8 ~ 24.4 m/s"),
            MS_9_10(7,  "9 ~ 10 级",  "24.5 ~ 28.4 m/s"),
            MS_10_11(8, "10 ~ 11 级", "28.5 ~ 32.6 m/s"),
            MS_11_12(9, "11 ~ 12 级", "32.7 ~ 36.9 m/s");

            private final int code;
            private final String cnName;
            private final String enName;
            WindForce(int code, String cnName, String enName) {
                this.code = code;
                this.cnName = cnName;
                this.enName = enName;
            }

            public int getCode() {
                return this.code;
            }

            @Deprecated
            public String getCnName() {
                return this.cnName;
            }

            @Deprecated
            public String getEnName() {
                return this.enName;
            }

            public String getName() {
                if (Locale.getDefault().getLanguage().equals(Locale.CHINA.getLanguage())) {
                    return this.cnName;
                } else {
                    return this.enName;
                }
            }

            public static WindForce fromCode(int code) {
                for (WindForce force : values()) {
                    if (force.getCode() == code) {
                        return force;
                    }
                }
                throw new IllegalArgumentException("Unknown code: " + code);
            }
        }
    }
}
