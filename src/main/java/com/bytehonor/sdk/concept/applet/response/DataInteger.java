package com.bytehonor.sdk.concept.applet.response;

import java.io.Serializable;

/**
 * 整数结果包装对象。
 *
 * @author lijianqiang
 *
 */
public class DataInteger implements Serializable {

    private static final long serialVersionUID = -3592186356812066966L;

    private Integer result;

    public DataInteger() {
        this.result = 0;
    }

    public static DataInteger of(Integer result) {
        DataInteger data = new DataInteger();
        data.setResult(result);
        return data;
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
    }

}
