package by.alexeibut.sectask.entity;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {

    private final List<TextComponent> children = new ArrayList<>();
    private final TextComponentType type;

    public TextComposite(TextComponentType type) {
        this.type = type;
    }

    @Override
    public void add(TextComponent component) {
        children.add(component);
    }

    @Override
    public List<TextComponent> getChildren() {
        return children;
    }

    @Override
    public TextComponentType getType() {
        return type;
    }

    @Override
    public String build() {
        StringBuilder sb = new StringBuilder();
        for (TextComponent child : children) {
            sb.append(child.build());

            if (type == TextComponentType.LEXEME ||
                    type == TextComponentType.SENTENCE ||
                    type == TextComponentType.PARAGRAPH) {
                sb.append(" ");
            }
        }
        return sb.toString().trim();
    }
}