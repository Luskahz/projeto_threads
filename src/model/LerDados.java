package model;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class LerDados extends Thread {

    Socket cliente;

    public LerDados(Socket cliente) {
        this.cliente = cliente;
    }
    
    public void run(){
        try {
            Scanner entrada = new Scanner(cliente.getInputStream());
            PrintStream saida = new PrintStream(cliente.getOutputStream());
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            
            System.out.println("Nova conexao com o cliente..." + cliente.getInetAddress().getHostAddress());
            System.out.println("Esse socket ficara' aberto ate' que o cliente se desconecte");
            
            String nome = "", endereco = "", cpf = "", dtNascimento = "";
            int idade = 0;
            float altura = 0;
            
            saida.println("Informe o Cpf da pessoa: ");
            if (entrada.hasNextLine()) {
                cpf = entrada.nextLine();
            }
          
            saida.println("Informe o Nome da pessoa: ");
            if (entrada.hasNextLine()) {
                nome = entrada.nextLine();
            }
            
            saida.println("Informe o Endereco da pessoa: ");
            if (entrada.hasNextLine()) {
                endereco = entrada.nextLine();
            }
            
            saida.println("Informe o Idade da pessoa: ");
            if (entrada.hasNextLine()) {
                String idadeString = entrada.nextLine();
                idade = Integer.parseInt(idadeString);
            }
            
            saida.println("Informe o Altura da pessoa: ");
            if (entrada.hasNextLine()) {
                String alturaString = entrada.nextLine();
                altura = Float.parseFloat(alturaString);
            }
            
            saida.println("Informe o Nascimento da pessoa: ");
            if (entrada.hasNextLine()) {
                dtNascimento = entrada.nextLine();
            }
            
            System.out.println("inserindo pessoa no banco de dados fisico....");
            Pessoa pessoa = new Pessoa(cpf, nome, endereco, idade, altura, dtNascimento);
            GravarDados rc = new GravarDados(pessoa, saida);
            rc.start(); //só vai sair da linha de baixo quando conseguir escrever no arquivo
            saida.println("Dado salvo filho");
            
            Date hora = Calendar.getInstance().getTime();
            String dataFormatada = sdf.format(hora);
            saida.println("Servidor ("+dataFormatada+"): " + "Pessoa salva por um cliente");
            entrada.close();
            saida.close();
        } catch (IOException ex) {
            Logger.getLogger(LerDados.class.getName()).log(Level.SEVERE, null, ex);
        }


    }
}
