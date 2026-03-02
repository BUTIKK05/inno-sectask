package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.constant.RegexConstant;
import by.alexeibut.sectask.entity.*;

public class SentenceParser extends AbstractParser {

    @Override
    public void parse(String text, TextComponent parent) {
        for (String s : text.split(RegexConstant.SENTENCE_REGEX))
        {
            TextComposite sentence = new TextComposite(TextComponentType.SENTENCE);
            parent.add(sentence);
            next.parse(s, sentence);
        }
    }
}