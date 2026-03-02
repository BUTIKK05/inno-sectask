package by.alexeibut.sectask.reader;

import by.alexeibut.sectask.exception.TextFileReadException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileReader {

    public String read(String path) throws TextFileReadException {
        try {
            return Files.readString(Path.of(path));
        } catch (IOException e) {
            throw new TextFileReadException(
                    "Failed to read file: " + path, e
            );
        }
    }
}