package by.alexeibut.sectask.constant;

public final class RegexConstant {

    public static final String PARAGRAPH_REGEX = "\\n+";
    public static final String SENTENCE_REGEX = "(?<=[.!?])\\s+";
    public static final String LEXEME_REGEX = "\\s+";
    public static final String WORD_REGEX = "\\w+";
    public static final String SYMBOL_REGEX = ".";

    private RegexConstant() {}
}