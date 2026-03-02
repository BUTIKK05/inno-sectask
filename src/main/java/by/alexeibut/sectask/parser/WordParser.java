package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.entity.*;

public class WordParser extends AbstractParser {

    @Override
    public void parse(String text, TextComponent parent) {

        if (isWord(text))
        {
            TextComposite word = new TextComposite(TextComponentType.WORD);
            parent.add(word);
            next.parse(text, word);
        } else {
            next.parse(text, parent);
        }
    }

    private boolean isWord(String text) {
        return text.matches("\\w+");
    }
}