package io.github.nettrussworks.nettruss.core.retrofit.model.data.log;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

public class BaseQzdLogGenerateVo extends BaseQzdLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 3100L;

    @JSONField(name = "contentType")
    public String contentType;
    @JSONField(name = "expiration")
    public Date expiration;
    @JSONField(name = "fileName")
    public String fileName;
    @JSONField(name = "fileType")
    public String fileType;
    @JSONField(name = "method")
    public String method;
    @JSONField(name = "temporaryUrl")
    public String temporaryUrl;

    @NonNull
    @Override
    public String toString() {
        return "BaseQzdLogGenerateVo{" +
                "contentType='" + contentType + '\'' +
                ", expiration=" + expiration.toString() +
                ", fileName='" + fileName + '\'' +
                ", fileType='" + fileType + '\'' +
                ", method='" + method + '\'' +
                ", temporaryUrl='" + temporaryUrl + '\'' +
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
                "\t\"contentType\" : \"" + contentType + "\",\n" +
                "\t\"expiration\" : \"" + expiration.toString() + "\",\n" +
                "\t\"fileName\" : \"" + fileName + "\",\n" +
                "\t\"fileType\" : \"" + fileType + "\",\n" +
                "\t\"method\" : \"" + method + "\",\n" +
                "\t\"temporaryUrl\" : \"" + temporaryUrl + "\"\n" +
                "}";
    }
}
