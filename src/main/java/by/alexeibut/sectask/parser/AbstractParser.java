package by.alexeibut.sectask.parser;

import by.alexeibut.sectask.entity.TextComponent;

public abstract class AbstractParser {

    protected AbstractParser next;

    public void setNext(AbstractParser next) {
        this.next = next;
    }

    public abstract void parse(String text, TextComponent parent);
}