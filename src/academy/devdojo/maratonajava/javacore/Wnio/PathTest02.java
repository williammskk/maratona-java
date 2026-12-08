package academy.devdojo.maratonajava.javacore.Wnio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class PathTest02 {
    public static void main(String[] args) throws IOException {
        Path pastaPath = Paths.get("pasta");
        if(Files.notExists(pastaPath)){
            Path directory = Files.createDirectory(pastaPath);
        }
        Path pastasPath = Paths.get("pasta/subpasta/subsubpasta");
        Path subdirectories = Files.createDirectories(pastasPath);

        Path filePath = Paths.get(pastasPath.toString(), "file.txt");
        if(Files.notExists(filePath)){
            Path arquivo = Files.createFile(filePath);
        }

        Path source = filePath;
        Path target = Paths.get(filePath.getParent().toString(), "file_renamed.txt");
        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
    }
}
