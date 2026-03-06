package com.soubai.rpc.server;

import com.soubai.rpc.common.service.HelloService;
import com.soubai.rpc.server.service.HelloServiceImpl;

public class ServerMain {

    public static void main(String[] args) throws Exception {

        RpcServer.register(
                HelloService.class.getName(),
                new HelloServiceImpl()
        );

        RpcServer.start(9000);
    }

}