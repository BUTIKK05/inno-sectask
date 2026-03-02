package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.entity.*;

public class SymbolParser extends AbstractParser {

    @Override
    public void parse(String text, TextComponent parent) {

        for (char ch : text.toCharArray())
        {
            parent.add(new TextLeaf(Character.toString(ch), TextComponentType.SYMBOL)
            );
        }
    }
}