package by.alexeibut.sectask.parser;

public class ParserFactory {

    public static TextParser buildParser() {
        TextParser text = new TextParser();
        ParagraphParser paragraph = new ParagraphParser();
        SentenceParser sentence = new SentenceParser();
        LexemeParser lexeme = new LexemeParser();
        WordParser word = new WordParser();
        SymbolParser symbol = new SymbolParser();

        text.setNext(paragraph);
        paragraph.setNext(sentence);
        sentence.setNext(lexeme);
        lexeme.setNext(word);
        word.setNext(symbol);
        return text;
    }
}