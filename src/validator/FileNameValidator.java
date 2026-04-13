package validator;

import exception.FileProcessorException;

import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

public class FileNameValidator {
    private static final List<String> FORBIDDEN_DIR_FILES = List.of( ".bash_profile", ".something", ".app",
           ".localized", "/System", "/Library", "/bin", "/sbin", "/usr", "/private/var", "/private/tmp", "/Users",
            ".bash_history", ".bashrc", "etc", "proc", "System32", "Widows", "WinSxS", "Page file");

    /** Проверяет путь для чтения: существует ли файл,
     * является ли путь файлом, есть ли разрешение на чтение файла
    */
    public void validateForReading(String fileName) {
        Path path = validatePath(fileName);

        if (!Files.exists(path)) {
            throw new FileProcessorException("Файл по данному пути не найден: " + fileName);
        }
        if (Files.isDirectory(path)) {
            throw new FileProcessorException("Указана директория, а не файл: " + fileName);
        }
        if (!Files.isReadable(path)) {
            throw new FileProcessorException("Нет разрешения на чтение файла: " + fileName);
        }
    }

    /** Проверяет путь для записи: существует ли файл,
     * если существует - является ли файлом, есть ли разрешения на запись в файл
    */

    public void validateForWriting(String fileName) {
        Path path = validatePath(fileName);

        if (Files.exists(path)) {
            if (!Files.isDirectory(path)) {
                throw new FileProcessorException("Нельзя писать в директорию: " + fileName);
            }
            if (!Files.isWritable(path)) {
                throw new FileProcessorException("Нет разрешения на запись в файл: " + fileName);
            }
        }
    }

    /** Проверяет путь на допустимые директории и файл
    */

    public Path validatePath(String fileName) {
        String stringSeparator = Pattern.quote(FileSystems.getDefault().getSeparator());
        for (String str : fileName.split(stringSeparator)) {
            if (FORBIDDEN_DIR_FILES.contains(str)) {
                throw new FileProcessorException("Введенный путь содержит запрещенный фрагмент " + str);
            }
        }
        try {
            return Path.of(fileName);
        } catch (InvalidPathException ex) {
            throw new FileProcessorException("Недопустимый путь " + fileName, ex);
        }
    }
}
