package academy.devdojo.maratonajava.javacore.Vio.test.exercicios;

import java.io.File;
import java.io.IOException;

public class OrganizadorDeArquivos {
    public static void main(String[] args) throws IOException {
        File pasta = new File("rascunhos");
        boolean pastaFoiCriada = pasta.mkdir();
        System.out.println("Pasta criada? "+pastaFoiCriada);

        File arquivo = new File(pasta, "ideia.txt");
        boolean arquivoCriado = arquivo.createNewFile();
        System.out.println("Arquivo criado? "+arquivoCriado);
        boolean arquivoExiste = arquivo.exists();
        System.out.println("ideia.txt existe? "+arquivoExiste);

        File arquivoRenomeado = new File(pasta, "ideia_final.txt");
        boolean arquivoFoiRenomeado = arquivo.renameTo(arquivoRenomeado);
        System.out.println("Arquivo foi renomeado? "+arquivoFoiRenomeado);
        System.out.println("ideia.txt existe? "+arquivo.exists());
        System.out.println("ideia_final.txt existe? "+arquivoRenomeado.exists());

        File pastaRenomeada = new File("projetos");
        boolean pastaFoiRenomeado = pasta.renameTo(pastaRenomeada);
        System.out.println("Pasta renomeada? "+pastaFoiRenomeado);
    }
}
