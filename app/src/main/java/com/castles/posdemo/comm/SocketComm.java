package com.castles.posdemo.comm;

import android.util.Log;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;

public class SocketComm {
    private String szIP = "";
    private String szPort = "";
    private Socket socket;
    private BufferedInputStream bufferedInputStream;
    private BufferedOutputStream bufferedOutputStream;

    public SocketComm(){

    }

    /**
     * method create socket to device to test if we can connect device or not
     */
    public int clientSocketOpen(String szIP, String szPort, int iSocketTimeout) throws Exception {

        this.szIP = szIP;
        this.szPort = szPort;

        Log.i("clientSocketOpen","IP/PORT:"+szIP + "/"+szPort);
        socket = new Socket();

        InetSocketAddress sockAdr = new InetSocketAddress(szIP, Integer.parseInt(szPort));

        socket.connect(sockAdr, iSocketTimeout);
        if (socket.isConnected()) {
            //DebugUtilEx.debugInfo(new Throwable(), "client socket connect success :" + szIP + ":" + szPort);


            // Set InputStream
            InputStream inputStream = socket.getInputStream();
            if (inputStream == null) {
                //DebugUtilEx.debugInfo(new Throwable(), "open: InputStream setting fail!");
                return -1;
            }
            bufferedInputStream = new BufferedInputStream(inputStream);

            // Set OutputStream
            OutputStream outputStream = socket.getOutputStream();
            if (outputStream == null) {
                //DebugUtilEx.debugInfo(new Throwable(), "open: OutputStream setting fail!");
                return -2;
            }
            bufferedOutputStream = new BufferedOutputStream(outputStream);

            return 0;
        }
        //DebugUtilEx.debugInfo(new Throwable(), "client socket connect fail :" + szIP + ":" + szPort);
        return -3;
    }

    public int read(byte[] buffer) {
        return read(buffer, 0);
    }

    public int read(byte[] buffer, int offset) {
        if (!socket.isConnected()) {
            return -1;
        }

        try {
            int readBytes = bufferedInputStream.read(buffer, offset, buffer.length);
            if (readBytes >= 0) {
                return readBytes;
            } else {
                return -1;
            }
        } catch (IOException e) {
            //DebugUtilEx.debugInfo(new Throwable(), String.valueOf(e));
            //DebugMsg.exception(e);
            return -1;
        } catch (Exception e) {
            //DebugUtilEx.debugInfo(new Throwable(), String.valueOf(e));
            //DebugMsg.exception(e);
            return -1;
        }
    }

    public int write(byte[] buffer, int len) {
        if (!socket.isConnected()) {
            return -1;
        }

        try {

            bufferedOutputStream.write(buffer, 0, len);
            bufferedOutputStream.flush();
        } catch (IOException e) {
            //DebugUtilEx.debugInfo(new Throwable(), String.valueOf(e));
            //DebugMsg.exception(e);
            return -1;
        } catch (Exception e) {
            //DebugUtilEx.debugInfo(new Throwable(), String.valueOf(e));
            //DebugMsg.exception(e);
            return -1;
        }

        return 0;
    }

    public boolean isOpen() {
        return !socket.isClosed();
    }

    public void close() throws IOException {
        if (socket != null) {
            socket.close();
        }
    }

    public boolean isConnected() {
        if (socket == null) {
            return false;
        }
        return socket.isConnected();
    }


}
