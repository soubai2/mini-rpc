package com.soubai.rpc.server.service;

import com.soubai.rpc.common.service.HelloService;

public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Hello " + name;
    }

}