package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.constant.RegexConstant;
import by.alexeibut.sectask.entity.*;

public class LexemeParser extends AbstractParser {

    @Override
    public void parse(String text, TextComponent parent) {
        for (String lex : text.split("\\s+"))
        {
            TextComponent lexeme = new TextComposite(TextComponentType.LEXEME);
            parent.add(lexeme);
            if (next != null)
            {
                next.parse(lex, lexeme);
            }
        }
    }
}