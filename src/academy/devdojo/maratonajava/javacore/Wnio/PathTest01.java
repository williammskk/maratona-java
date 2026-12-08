package academy.devdojo.maratonajava.javacore.Wnio;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathTest01 {
    public static void main(String[] args) {
        Path path1 = Paths.get("C:\\Users\\PC CASA\\Documents\\Intellij Idea Projects\\maratona-java\\file.txt");
        Path path2 = Paths.get("C:\\Users\\PC CASA\\Documents\\Intellij Idea Projects\\maratona-java","file.txt");
        Path path3 = Paths.get("C","Users\\PC CASA\\Documents\\Intellij Idea Projects\\maratona-java\\file.txt");
        Path path4 = Paths.get("C", "Users", "PC CASA", "Documents", "Intellij Idea Projects", "maratona-java", "file.txt");
        System.out.println(path1.getFileName().toFile().toPath());
        System.out.println(path2.getFileName().toFile().toPath());
        System.out.println(path3.getFileName().toFile().toPath());
        System.out.println(path4.getFileName().toFile().toPath());
    }
}
