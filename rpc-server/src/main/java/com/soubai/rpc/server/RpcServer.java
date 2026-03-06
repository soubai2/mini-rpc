package com.soubai.rpc.server;

import com.soubai.rpc.common.RpcRequest;
import com.soubai.rpc.common.RpcResponse;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Method;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class RpcServer {

    // 服务注册表
    private static final Map<String, Object> serviceMap = new HashMap<>();

    // 注册服务
    public static void register(String interfaceName, Object service) {
        serviceMap.put(interfaceName, service);
    }

    public static void start(int port) throws Exception {

        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("RPC Server started on port " + port);

        while (true) {

            Socket socket = serverSocket.accept();

            ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
            RpcRequest request = (RpcRequest) input.readObject();

            Object service = serviceMap.get(request.getInterfaceName());

            RpcResponse response;

            if (service == null) {
                response = new RpcResponse(null, "service not found");
            } else {

                Method method = service.getClass().getMethod(
                        request.getMethodName(),
                        request.getParamTypes()
                );

                Object result = method.invoke(service, request.getParams());

                response = new RpcResponse(result, "success");
            }

            ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
            output.writeObject(response);
            output.flush();

            socket.close();
        }
    }
}