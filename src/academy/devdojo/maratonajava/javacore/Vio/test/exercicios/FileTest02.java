package academy.devdojo.maratonajava.javacore.Vio.test.exercicios;

import java.io.File;
import java.io.IOException;

public class FileTest02 {
    public static void main(String[] args) throws IOException {
        File pastaDiretorio = new File("pasta");
        boolean isDiretorioCreated = pastaDiretorio.mkdir();
        System.out.println("Diretório criado?"+isDiretorioCreated+" "+isDiretorioCreated);

        File arquivoDiretorio = new File(pastaDiretorio, "arquivo.txt");
        boolean isArquivoCreated = arquivoDiretorio.createNewFile();
        System.out.println("Arquivo criado?"+isArquivoCreated+" "+isArquivoCreated);

        File arquivoDiretorioRenomeado = new File(pastaDiretorio, "arquivo_renomeado.txt");
        boolean isArquivoRenomeadoCreated = arquivoDiretorio.renameTo(arquivoDiretorioRenomeado);
        System.out.println("Arquivo Renomeado criado?"+isArquivoRenomeadoCreated+" "+arquivoDiretorio);

        File pastaDiretorioRenomeado = new File("pasta_renomeada");
        boolean isDiretorioRenomeadoCreated = pastaDiretorio.renameTo(pastaDiretorioRenomeado);
        System.out.println("Diretório Renomeado criado?"+isDiretorioRenomeadoCreated+" "+pastaDiretorio);
    }
}
