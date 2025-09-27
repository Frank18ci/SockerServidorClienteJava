package com.rcf;

import com.rcf.cliente.ClienteMensaje;
import com.rcf.servidor.ServidorMensaje;

import java.io.IOException;

public class MainCliente {
    public static void main(String[] args) {
        try{
            ClienteMensaje cliente = new ClienteMensaje("localhost", 2999);
            cliente.enviarMensaje("Hola, este es un mensaje de prueba.");
            ClienteMensaje cliente2 = new ClienteMensaje("localhost", 2999);
            cliente2.enviarMensaje("Este es otro mensaje de prueba.");
        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}