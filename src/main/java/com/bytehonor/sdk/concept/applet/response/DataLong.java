package com.bytehonor.sdk.concept.applet.response;

import java.io.Serializable;

/**
 * 长整数结果包装对象。
 *
 * @author lijianqiang
 *
 */
public class DataLong implements Serializable {

    private static final long serialVersionUID = -6318191886336616923L;

    private Long result;
    
    public DataLong() {
        this.result = 0L;
    }

    public static DataLong of(Long result) {
        DataLong data = new DataLong();
        data.setResult(result);
        return data;
    }

    public Long getResult() {
        return result;
    }

    public void setResult(Long result) {
        this.result = result;
    }

}
