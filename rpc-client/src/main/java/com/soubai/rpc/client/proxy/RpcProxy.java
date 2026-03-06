package com.soubai.rpc.client.proxy;

import com.soubai.rpc.client.transport.RpcClient;
import com.soubai.rpc.common.RpcRequest;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class RpcProxy {

    public static <T> T create(Class<T> interfaceClass) {

        return (T) Proxy.newProxyInstance(
                interfaceClass.getClassLoader(),
                new Class[]{interfaceClass},
                new InvocationHandler() {

                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

                        RpcRequest request = new RpcRequest(interfaceClass.getName(),method.getName(),method.getParameterTypes(),args);

                        RpcClient client = new RpcClient();

                        return client.sendRequest(request, "localhost", 9000);
                    }
                }
        );
    }
}