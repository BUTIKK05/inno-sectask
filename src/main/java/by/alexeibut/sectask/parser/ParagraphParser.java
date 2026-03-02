package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.constant.RegexConstant;
import by.alexeibut.sectask.entity.*;

public class ParagraphParser extends AbstractParser {

    @Override
    public void parse(String text, TextComponent parent) {

        String[] paragraphs = text.split("\n");
        for (String p : paragraphs)
        {
            TextComposite paragraph = new TextComposite(TextComponentType.PARAGRAPH);
            parent.add(paragraph);
            next.parse(p, paragraph);
        }
    }
}