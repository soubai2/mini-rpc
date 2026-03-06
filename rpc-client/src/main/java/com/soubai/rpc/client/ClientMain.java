package com.soubai.rpc.client;

import com.soubai.rpc.client.proxy.RpcProxy;
import com.soubai.rpc.common.service.HelloService;

public class ClientMain {

    public static void main(String[] args) {

        HelloService helloService = RpcProxy.create(HelloService.class);

        String result = helloService.sayHello("rpc");

        System.out.println(result);
    }
}