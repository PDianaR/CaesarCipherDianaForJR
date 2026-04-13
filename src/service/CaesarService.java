package service;

import alphabets.RuAlphabet;
import cipher.CaesarCipher;
import exception.FileProcessorException;
import manager.FileProcessor;
import validator.FileNameValidator;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CaesarService {
    FileProcessor fileProcessor;
    FileNameValidator fileNameValidator;
    CaesarCipher caesarCipher;

    public CaesarService() {
        this.fileProcessor = new FileProcessor();
        this.fileNameValidator = new FileNameValidator();
        this.caesarCipher = new CaesarCipher(new RuAlphabet());
    }

    public void encrypt(String inputFile, String outputFile, int key, boolean decryptFlag) {
        processFile(inputFile, outputFile, key, decryptFlag);
    }

    public void decrypt(String inputFile, String outputFile, int key, boolean decryptFlag) {
        processFile(inputFile, outputFile, key, decryptFlag);
    }


    private void processFile(String inputFile, String outputFile, int key, boolean decryptFlag) {
        fileNameValidator.validateForReading(inputFile);
        fileNameValidator.validateForWriting(outputFile);

        List<String> readLines = fileProcessor.readFile(inputFile);
        List<String> resultList = new ArrayList<>();

        for (String string : readLines) {
            if (!decryptFlag) {
                resultList.add(caesarCipher.encrypt(string, key));
            }  else {
                resultList.add(caesarCipher.decrypt(string, key));
            }
        }

        try (BufferedWriter bufferedWriter = fileProcessor.openWriter(outputFile)) {
            for (String string : resultList) {
                bufferedWriter.write(string);
                bufferedWriter.newLine();
            }
        } catch (IOException ex) {
            throw new FileProcessorException("Произошла ошибка записи в файл " + outputFile + ex);
        }
    }
}
