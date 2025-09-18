package io.github.nettrussworks.nettruss.core.retrofit.model;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;

public class ResultBean<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 10L;

    @JSONField(name = "code")
    public String code;

    @JSONField(name = "data")
    public T data;

    @JSONField(name = "message")
    public String message;

    public boolean isSuccess() {
        return "00000".equals(code);
    }

    public boolean isDataEmpty() {
        return data == null;
    }

    public boolean isPerfectResult() {
        return isSuccess() && !isDataEmpty();
    }

    @NonNull
    public String toString() {
        return "ResultBean{" +
               "code='" + code + '\'' +
               ", data=" + data +
               ", message='" + message + '\'' +
               '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this,true);
    }
}
