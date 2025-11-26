package model;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GravarDados extends Thread {

    Pessoa pessoa;
    PrintStream saida;
    String caminho = "base_pessoas.csv";
    String caminho_lock = "base_pessoas.lock";
    Path arquivo = Paths.get(caminho);
    Path lock = Paths.get(caminho_lock);

    public GravarDados(Pessoa pessoa, PrintStream saida) {
        this.pessoa = pessoa;
    }

    @Override
    public void run() {
        while(true){

        try{
            Files.createFile(lock);
            Files.writeString(arquivo, pessoa.linhaToSave() + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            Files.deleteIfExists(lock);
            break;
        } catch(FileAlreadyExistsException e){
            saida.println("Outro Usuario está escrevendo....Aguardando liberação do lock");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(GravarDados.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (IOException ex) {
            System.out.println("Outro erro cheff, deu bo aqui junta junta junta");
            break;
        }
            
        }
        
    }
}
