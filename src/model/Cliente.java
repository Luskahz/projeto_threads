package model;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) throws UnknownHostException, IOException {
        Socket cliente = new Socket("127.0.0.1", 12345);
        System.out.println("Solicitando entrada no servidor...");
        System.out.println("O cliente se conectou ao servidor!");
        
        Scanner entrada = new Scanner(cliente.getInputStream());
        PrintStream saida = new PrintStream(cliente.getOutputStream());
        Scanner teclado = new Scanner(System.in);
        

        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());
        
        
        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());
        
        
        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());

        
        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());

        
        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());

        
        if (entrada.hasNextLine()) {
            System.out.print(entrada.nextLine());
        }
        saida.println(teclado.nextLine());

        teclado.close();
        saida.close();
        entrada.close();
    }
}
