package model;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;



public class Servidor {

    public static void main(String[] args) throws IOException {
        ServerSocket servidor = new ServerSocket(12345);
        System.out.println("Porta 12345 aberta! Aguardando conexao...");

       while(true){
        Socket cliente = servidor.accept();
        LerDados tcn = new LerDados(cliente);
        tcn.start();
       }

    }
}

