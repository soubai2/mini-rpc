package com.soubai.rpc.client.transport;

import com.soubai.rpc.common.RpcRequest;
import com.soubai.rpc.common.RpcResponse;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class RpcClient {

    public Object sendRequest(RpcRequest request, String host, int port) {

        try (Socket socket = new Socket(host, port)) {

            // 发送请求
            ObjectOutputStream outputStream =
                    new ObjectOutputStream(socket.getOutputStream());

            outputStream.writeObject(request);
            outputStream.flush();

            // 接收响应
            ObjectInputStream inputStream =
                    new ObjectInputStream(socket.getInputStream());

            RpcResponse response = (RpcResponse) inputStream.readObject();

            return response.getData();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}