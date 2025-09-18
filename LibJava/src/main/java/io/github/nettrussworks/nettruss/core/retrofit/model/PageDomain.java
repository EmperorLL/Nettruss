package io.github.nettrussworks.nettruss.core.retrofit.model;

import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class PageDomain<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 100L;

    @JSONField(name = "current")
    public int current;

    @JSONField(name = "size")
    public int size;

    @JSONField(name = "total")
    public Long total;

    @JSONField(name = "records")
    public List<T> records;

    @JSONField(name = "orderByColumn")
    public String orderByColumn;

    @JSONField(name = "sort")
    public String sort;

    @JSONField(name = "reasonable")
    public Boolean reasonable;

    public boolean isRecordsEmpty() {
        return records == null || records.isEmpty();
    }

    @NonNull
    @Override
    public String toString() {
        return "PageDomain{" +
               "current=" + current +
               ", size=" + size +
               ", total=" + total +
               ", records=" + records +
               ", orderByColumn='" + orderByColumn + '\'' +
               ", sort='" + sort + '\'' +
               ", reasonable=" + reasonable +
               '}';
    }

    public String toJsonString() {
        return JSON.toJSONString(this, true);
    }
}
