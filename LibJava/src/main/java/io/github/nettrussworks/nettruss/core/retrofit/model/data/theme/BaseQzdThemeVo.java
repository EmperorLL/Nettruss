package io.github.nettrussworks.nettruss.core.retrofit.model.data.theme;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

import io.github.nettrussworks.nettruss.core.retrofit.model.data.BaseVo;

@Deprecated
public class BaseQzdThemeVo extends BaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 2000L;

    public int progress = 0;
    public boolean isDownloading = false;
    public boolean isComplete = false;

    @JSONField(name = "checksum")
    public String checksum;
    @JSONField(name = "createTime")
    public Date createTime;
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

    public boolean fromServer = true;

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
