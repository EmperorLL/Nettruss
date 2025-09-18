package io.github.nettrussworks.nettruss.core.utils;


public enum YouDaoLangEnum {
    CHINESE_SIMPLIFIED("简体中文", "zh-CHS"),
    CHINESE_TRADITIONAL("繁体中文", "zh-CHT"),
    ENGLISH("英语", "en"),
    THAI("泰语", "th"),
    GERMAN("德语", "de"),
    ARABIC("阿拉伯语", "ar"),
    SPANISH("西班牙语", "es"),
    FRENCH("法语", "fr"),
    HINDI("印地语", "hi"),
    INDONESIAN("印度尼西亚语", "id"),
    ITALIAN("意大利语", "it"),
    JAPANESE("日语", "ja"),
    KOREAN("韩语", "ko"),
    DUTCH("荷兰语", "nl"),
    PORTUGUESE("葡萄牙语", "pt"),
    RUSSIAN("俄语", "ru"),
    VIETNAMESE("越南语", "vi"),
    AFRIKAANS("南非荷兰语", "af"),
    AMHARIC("阿姆哈拉语", "am"),
    AZERBAIJANI("阿塞拜疆语", "az"),
    BELARUSIAN("白俄罗斯语", "be"),
    BULGARIAN("保加利亚语", "bg"),
    BANGLA("孟加拉语", "bn"),
    BOSNIAN("波斯尼亚语", "bs"),
    CATALAN("加泰罗尼亚语", "ca"),
    CEBUANO("宿务语", "ceb"),
    CORSICAN("科西嘉语", "co"),
    CZECH("捷克语", "cs"),
    WELSH("威尔士语", "cy"),
    DANISH("丹麦语", "da"),
    GREEK("希腊语", "el"),
    ESPERANTO("世界语", "eo"),
    ESTONIAN("爱沙尼亚语", "et"),
    BASQUE("巴斯克语", "eu"),
    PERSIAN("波斯语", "fa"),
    FINNISH("芬兰语", "fi"),
    FIJIAN("斐济语", "fj"),
    FRISIAN("弗里西语", "fy"),
    IRISH("爱尔兰语", "ga"),
    SCOTS_GAELIC("苏格兰盖尔语", "gd"),
    GALICIAN("加利西亚语", "gl"),
    GUJARATI("古吉拉特语", "gu"),
    HAUSA("豪萨语", "ha"),
    HAWAIIAN("夏威夷语", "haw"),
    HEBREW("希伯来语", "he"),
    CROATIAN("克罗地亚语", "hr"),
    HAITIAN("海地克里奥尔语", "ht"),
    HUNGARIAN("匈牙利语", "hu"),
    ARMENIAN("亚美尼亚语", "hy"),
    ICELANDIC("冰岛语", "is"),
    JAVANESE("爪哇语", "jw"),
    GEORGIAN("格鲁吉亚语", "ka"),
    KAZAKH("哈萨克语", "kk"),
    KHMER("高棉语", "km"),
    KANNADA("卡纳达语", "kn"),
    KURDISH("库尔德语", "ku"),
    KYRGYZ("柯尔克孜语", "ky"),
    LATIN("拉丁语", "la"),
    LUXEMBOURGISH("卢森堡语", "lb"),
    LAO("老挝语", "lo"),
    LITHUANIAN("立陶宛语", "lt"),
    LATVIAN("拉脱维亚语", "lv"),
    MALAGASY("马尔加什语", "mg"),
    MAORI("毛利语", "mi"),
    MACEDONIAN("马其顿语", "mk"),
    MALAYALAM("马拉雅拉姆语", "ml"),
    MONGOLIAN("蒙古语", "mn"),
    MARATHI("马拉地语", "mr"),
    MALAY("马来语", "ms"),
    MYANMAR("缅甸语", "my"),
    NEPALI("尼泊尔语", "ne"),
    POLISH("波兰语", "pl"),
    ROMANIAN("罗马尼亚语", "ro"),
    SWAHILI("斯瓦希里语", "sw"),
    PUNJABI("旁遮普语", "pa");

    private final String label;
    private final String value;

    YouDaoLangEnum(String label, String value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public String getValue() {
        return value;
    }

    public static String getValueByLabel(String label) {
        for (YouDaoLangEnum youDaoLangEnum : YouDaoLangEnum.values()) {
            if (youDaoLangEnum.getLabel().equals(label)) {
                return youDaoLangEnum.getValue();
            }
        }
        return null;
    }

    public static YouDaoLangEnum getByLabel(String label) {
        for (YouDaoLangEnum youDaoLangEnum : YouDaoLangEnum.values()) {
            if (youDaoLangEnum.getLabel().equals(label)) {
                return youDaoLangEnum;
            }
        }
        return null;
    }

    public static YouDaoLangEnum getByValue(String value) {
        for (YouDaoLangEnum youDaoLangEnum : YouDaoLangEnum.values()) {
            if (youDaoLangEnum.getValue().equals(value)) {
                return youDaoLangEnum;
            }
        }
        return null;
    }
}
