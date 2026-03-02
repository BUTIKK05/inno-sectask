package by.alexeibut.sectask.entity;

import java.util.Collections;
import java.util.List;

public class TextLeaf implements TextComponent {

    private final String value;
    private final TextComponentType type;

    public TextLeaf(String value, TextComponentType type) {
        this.value = value;
        this.type = type;
    }

    @Override
    public void add(TextComponent component) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<TextComponent> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public TextComponentType getType() {
        return type;
    }

    @Override
    public String build() {
        return value;
    }
}