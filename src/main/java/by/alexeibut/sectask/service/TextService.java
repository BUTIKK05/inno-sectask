package by.alexeibut.sectask.service;

import by.alexeibut.sectask.entity.TextComponent;

public interface TextService {

    int countSymbols(TextComponent text);

    void swapFirstLastWord(TextComponent text);
}