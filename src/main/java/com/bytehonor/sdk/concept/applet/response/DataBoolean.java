package com.bytehonor.sdk.concept.applet.response;

import java.io.Serializable;

/**
 * 布尔结果包装对象。
 *
 * @author lijianqiang
 *
 */
public class DataBoolean implements Serializable {

    private static final long serialVersionUID = 8002495835746801370L;

    private Boolean result;

    public DataBoolean() {
        this.result = false;
    }

    public static DataBoolean yes() {
        return of(true);
    }
    
    public static DataBoolean no() {
        return of(false);
    }
    
    public static DataBoolean of(Boolean result) {
        DataBoolean data = new DataBoolean();
        data.setResult(result);
        return data;
    }
    
    public Boolean getResult() {
        return result;
    }

    public void setResult(Boolean result) {
        this.result = result;
    }

}
