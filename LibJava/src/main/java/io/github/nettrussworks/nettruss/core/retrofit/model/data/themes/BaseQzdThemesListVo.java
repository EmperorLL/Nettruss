package io.github.nettrussworks.nettruss.core.retrofit.model.data.themes;

import android.annotation.SuppressLint;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.Locale;

public class BaseQzdThemesListVo extends BaseQzdThemesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 2001L;

    @JSONField(name = "checksum")
    public String checksum;
    @JSONField(name = "createTime")
    public Date createTime;
    @JSONField(name = "heat")
    public String heat;
    @JSONField(name = "isDark")
    public String isDark;
    @JSONField(name = "packageName")
    public String packageName;
    @JSONField(name = "preview")
    public String preview;
    @JSONField(name = "remark")
    public String remark;
    @JSONField(name = "size")
    public Long size;
    @JSONField(name = "themeDescription")
    public String themeDescription;
    @JSONField(name = "themeFile")
    public String themeFile;
    @JSONField(name = "themeid")
    public Long themeid;
    @JSONField(name = "themeName")
    public String themeName;
    @JSONField(name = "themeVersionid")
    public Long themeVersionid;
    @JSONField(name = "version")
    public String version;

    public boolean isNewerThan(Long version) {
        try {
            long ver = Long.parseLong(this.version);
            return ver > version;
        } catch (Exception ignore) {
            return false;
        }
    }

    public boolean isDarkMode() {
        if (isDark == null || isDark.isBlank()) return false;
        return "1".equals(isDark);
    }

    @SuppressLint("DefaultLocale")
    public String heatFormat() {
        if (!fromServer) return "";
        if (heat == null || !heat.matches("\\d+")) return "-";
        try {
            long c = Long.parseLong(heat);
            if (Locale.getDefault().getLanguage().equals("zh")) {
                if (c <= 9999) return String.valueOf(c);
                double w = c / 10000.0;
                return w > 999 ? "999w+" : String.format("%.1fw+", w);
            } else {
                if (c < 1000) return String.valueOf(c);
                if (c < 1_000_000) return String.format("%.1fK", c / 1000.0);
                if (c < 1_000_000_000) return String.format("%.1fM", c / 1_000_000.0);
                double b = c / 1_000_000_000.0;
                return b > 999 ? "999B+" : String.format("%.1fB", b);
            }
        } catch (NumberFormatException e) {
            return "-";
        }
    }

    @NonNull
    @Override
    public String toString() {
        return "QzdThemeVo{" +
               "checksum='" + checksum + '\'' +
               ", createTime=" + createTime +
               ", packageName='" + packageName + '\'' +
               ", preview='" + preview + '\'' +
               ", remark='" + remark + '\'' +
               ", size=" + size +
               ", themeDescription='" + themeDescription + '\'' +
               ", themeFile='" + themeFile + '\'' +
               ", themeid=" + themeid +
               ", themeName='" + themeName + '\'' +
               ", themeVersionid=" + themeVersionid +
               ", version='" + version + '\'' +
               '}';
    }

    @Override
    public String toJsonString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " =\n" +
               JSON.toJSONString(this, true);
    }

    @Deprecated
    public String toJsonStringOld() {
        return getClass().getName() + "@" + Integer.toHexString(hashCode()) + " = {\n" +
               "\t\"checksum\": \"" + checksum + "\",\n" +
               "\t\"createTime\": " + createTime + ",\n" +
               "\t\"packageName\": \"" + packageName + "\",\n" +
               "\t\"preview\": \"" + preview + "\",\n" +
               "\t\"remark\": \"" + remark + "\",\n" +
               "\t\"size\": " + size + ",\n" +
               "\t\"themeDescription\": \"" + themeDescription + "\",\n" +
               "\t\"themeFile\": \"" + themeFile + "\",\n" +
               "\t\"themeid\": " + themeid + ",\n" +
               "\t\"themeName\": \"" + themeName + "\",\n" +
               "\t\"themeVersionid\": " + themeVersionid + ",\n" +
               "\t\"version\": \"" + version + "\",\n" +
               "}";
    }
}
