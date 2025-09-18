package io.github.nettrussworks.nettruss.core.retrofit.model.data.apps;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

public class BaseQzdAppsListVo extends BaseQzdAppsVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1001L;

    @JSONField(name = "apkFile")
    public String apkFile;
    @JSONField(name = "appDescription")
    public String appDescription;
    @JSONField(name = "appIcon")
    public String appIcon;
    @JSONField(name = "appId")
    public String appId;
    @JSONField(name = "appName")
    public String appName;
    @JSONField(name = "checksum")
    public String checksum;
    @JSONField(name = "createTime")
    public Date createTime;
    @JSONField(name = "packageName")
    public String packageName;
    @JSONField(name = "remark")
    public String remark;
    @JSONField(name = "size")
    public Long size;
    @JSONField(name = "version")
    public String version;
    @JSONField(name = "appVersionId")
    public Long appVersionId;

    public boolean isNewerThan(Long version) {
        try {
            long ver = Long.parseLong(this.version);
            return ver > version;
        } catch (Exception ignore) {
            return false;
        }
    }

    @NonNull
    @Override
    public String toString() {
        return "QzdAppVo{" +
               "apkFile='" + apkFile + '\'' +
               ", appDescription='" + appDescription + '\'' +
               ", appIcon='" + appIcon + '\'' +
               ", appId='" + appId + '\'' +
               ", appName='" + appName + '\'' +
               ", checksum='" + checksum + '\'' +
               ", createTime=" + createTime +
               ", packageName='" + packageName + '\'' +
               ", remark='" + remark + '\'' +
               ", size=" + size +
               ", version='" + version + '\'' +
               ", appVersionId=" + appVersionId +
               '}';
    }

    @Override
    public String toJsonString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " =\n" +
               JSON.toJSONString(this, true);
    }

    @Deprecated
    public String toJsonStringOld() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " = {\n" +
               "\t\"apkFile\":\"" + apkFile + "\",\n" +
               "\t\"appDescription\":\"" + appDescription + "\",\n" +
               "\t\"appIcon\":\"" + appIcon + "\",\n" +
               "\t\"appId\":\"" + appId + "\",\n" +
               "\t\"appName\":\"" + appName + "\",\n" +
               "\t\"checksum\":\"" + checksum + "\",\n" +
               "\t\"createTime\":" + createTime + ",\n" +
               "\t\"packageName\":\"" + packageName + "\",\n" +
               "\t\"remark\":\"" + remark + "\",\n" +
               "\t\"size\":" + size + ",\n" +
               "\t\"version\":\"" + version + "\",\n" +
               "\t\"appVersionId\":" + appVersionId + ",\n" +
               '}';
    }
}
