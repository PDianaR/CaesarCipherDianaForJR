package manager;

import exception.FileProcessorException;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;

public class FileProcessor {

    public List<String> readFile(String fileName) {
        try {
            return Files.readAllLines(Path.of(fileName));
        } catch (IOException | InvalidPathException ex) {
            throw new FileProcessorException("Ошибка чтения файла: " + fileName, ex);
        }
    }

    public BufferedWriter openWriter(String fileName) {
        try {
            return Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8);
        } catch (IOException | InvalidPathException ex) {
            throw new FileProcessorException("Ошибка открытия файла: " + fileName, ex);
        }
    }
}
