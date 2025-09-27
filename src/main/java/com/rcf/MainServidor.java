package com.rcf;

import com.rcf.servidor.ServidorMensaje;

import java.io.IOException;

public class MainServidor {
    public static void main(String[] args) {
        try{
            ServidorMensaje miServidor = new ServidorMensaje(2999);
            miServidor.iniciarServido();
        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}