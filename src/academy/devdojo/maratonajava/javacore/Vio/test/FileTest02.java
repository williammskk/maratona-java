package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.File;
import java.io.IOException;

public class FileTest02 {
    public static void main(String[] args) throws IOException {
        File pastaDiretorio = new File("pasta");
        boolean isDiretorioCreated = pastaDiretorio.mkdir();
        System.out.println("Diretório foi criado? "+isDiretorioCreated);

        File arquivoDiretorio = new File(pastaDiretorio, "arquivo.txt");
        boolean isArquivoCreated = arquivoDiretorio.createNewFile();
        System.out.println("arquivo.txt foi criado? "+isDiretorioCreated);


        File arquivoDiretorioRenomeado = new File(pastaDiretorio, "arquivo_renomeado.txt");
        boolean isArquivoRenomeadoCreated = arquivoDiretorio.renameTo(arquivoDiretorioRenomeado);
        System.out.println("arquivo.txt foi renomeado? "+isArquivoRenomeadoCreated);

        File pastaDiretorioRenomeado = new File("pasta_renomeada");
        boolean isDiretorioRenomeadoCreated = pastaDiretorio.renameTo(pastaDiretorioRenomeado);
        System.out.println("Diretório foi renomeado? "+isDiretorioRenomeadoCreated);
    }
}
