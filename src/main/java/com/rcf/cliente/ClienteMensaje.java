package com.rcf.cliente;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClienteMensaje {
    private String host;
    private Integer port;

    public ClienteMensaje(String host, Integer port) {
        this.host = host;
        this.port = port;
    }

    public void enviarMensaje(String mensaje) throws UnknownHostException, IOException {
        Socket socket = new Socket(host, port);

        OutputStream flujoSalida = socket.getOutputStream();
        PrintWriter printWriter = new PrintWriter(flujoSalida, true);
        printWriter.println(mensaje);

        System.out.println("Mensaje enviado: " + mensaje);

        printWriter.close();
        flujoSalida.close();
        socket.close();
    }
}
