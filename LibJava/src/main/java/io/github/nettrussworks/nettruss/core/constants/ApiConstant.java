package io.github.nettrussworks.nettruss.core.constants;

public class ApiConstant {
    public enum AppCategory {
        NOT_CATEGORY(null),
        PROTOCOL_APP("sys"),
        MEDIA_APP("media"),
        MAP_APP("map"),
        OTHER_APP("other");

        private final String value;

        public String getValue() {
            return value;
        }

        AppCategory(String value) {
            this.value = value;
        }
    }

    public final static class Apps {
        public static final String API_LIST = "/client/app/list";
        public static final String API_LIST_BY_CAR_ID = "/client/app/listBySerialno";
    }

    public final static class Themes {
        public static final String API_AUTH = "/client/theme/auth";
        public static final String API_LIST = "/client/theme/list";
        public static final String API_LIST_BY_CAR_ID = "/client/theme/listBySerialno";
        public static final String API_UPDATE_HEAT = "/client/theme/updateThemeHeat";
    }

    public final static class Log {
        public static final String API_AUTH = "/client/deviceLog/auth";
        public static final String API_GENERATE = "/client/deviceLog/get";
        public static final String API_SUCCESS = "/client/deviceLog/success";
    }

    public static final class Weather {
        public static final String API_PHENOMENA = "/weather/weather";
        public static final String API_LIVING_INDEX = "/weather/livingIndex";
        public static final String API_AIR = "/weather/air";
    }

    public final static class Tool {
        public static final String API_LOCATION = "/tool/location";
        public static final String API_GEO_IP = "/tool/geoIPInfo";
    }

    public static final class Ota {
        public static final String API_CHECK = "/client/ota/checkUpdate";
    }

    public static final class Calendar {
        public static final String API_MONTH = "/calendar/month";
        public static final String API_TODAY = "/calendar/today";
        public static final String API_DAY = "/calendar/day";
    }
}
