package by.alexeibut.sectask;

import by.alexeibut.sectask.entity.TextComponent;
import by.alexeibut.sectask.exception.TextFileReadException;
import by.alexeibut.sectask.parser.ParserFactory;
import by.alexeibut.sectask.reader.TextFileReader;
import by.alexeibut.sectask.service.TextService;
import by.alexeibut.sectask.service.impl.TextServiceImpl;

public class Main {

    public static void main(String[] args) {

        TextFileReader reader = new TextFileReader();
        String text;

        try {
            text = reader.read("input.txt");
        } catch (TextFileReadException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        TextComponent root = ParserFactory.buildParser().parse(text);

        System.out.println("Before");
        System.out.println(root.build());

        TextService service = new TextServiceImpl();

        System.out.println("Symbols count: " + service.countSymbols(root));

        service.swapFirstLastWord(root);

        System.out.println("After");
        System.out.println(root.build());
    }
}