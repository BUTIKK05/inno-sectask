package by.alexeibut.sectask.service.impl;

import by.alexeibut.sectask.entity.*;
import by.alexeibut.sectask.service.TextService;

import java.util.List;

public class TextServiceImpl implements TextService {

    @Override
    public int countSymbols(TextComponent text) {
        return text.build().replaceAll("\\s+", "").length();
    }

    @Override
    public void swapFirstLastWord(TextComponent text) {
        for (TextComponent paragraph : text.getChildren()) {
            for (TextComponent sentence : paragraph.getChildren()) {

                List<TextComponent> lexemes = sentence.getChildren();
                if (lexemes.size() > 1) {

                    TextComponent first = lexemes.get(0);
                    TextComponent last =
                            lexemes.get(lexemes.size() - 1);

                    lexemes.set(0, last);
                    lexemes.set(lexemes.size() - 1, first);
                }
            }
        }
    }
}