package com.soubai.rpc.common;

import java.io.Serializable;

public class RpcResponse implements Serializable {

    private Object data;
    private String message;

    public RpcResponse() {}

    public RpcResponse(Object data, String message) {
        this.data = data;
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }
}