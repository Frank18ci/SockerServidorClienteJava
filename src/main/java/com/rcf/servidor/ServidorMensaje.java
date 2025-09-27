package com.rcf.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorMensaje {
    private Integer puerto;
    private Boolean prendido;
    private ServerSocket serverSocket;
    public ServidorMensaje(Integer puerto) throws IOException {
        this.puerto = puerto;
        this.serverSocket = new ServerSocket(this.puerto);
        System.out.println(String.format("Servidor iniciado en el puerto %d", this.puerto));
    }
    public void iniciarServido(){
        this.prendido = true;
        System.out.println("El servidor ha sido iniciado");
        while (this.prendido) {
            try{
                Socket conexionEntrante = this.serverSocket.accept();
                String hostCliente = conexionEntrante.getInetAddress().getHostAddress();
                System.out.println("Conexion entrante desde: " + hostCliente);
                InputStream flujoEntrada = conexionEntrante.getInputStream();
                InputStreamReader isr = new InputStreamReader(flujoEntrada);
                BufferedReader br = new BufferedReader(isr);
                String mensaje = br.readLine();
                System.out.println("Mensaje recibido: " + mensaje);
                br.close();
                isr.close();
                flujoEntrada.close();
                conexionEntrante.close();
            } catch (IOException e) {
                System.out.println("Error al aceptar la conexion entrante: " + e.getMessage());
                this.prendido = false;
            }
        }
    }
    public void apagarServidor() throws IOException {
        this.prendido = false;
        this.serverSocket.close();
        System.out.println("El servidor ha sido apagado");
    }
}
