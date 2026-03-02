package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.entity.*;

public class TextParser extends AbstractParser {

    public TextComponent parse(String text)
    {
        TextComposite root = new TextComposite(TextComponentType.TEXT);
        next.parse(text, root);
        return root;
    }

    @Override
    public void parse(String text, TextComponent parent) {
        next.parse(text, parent);
    }
}