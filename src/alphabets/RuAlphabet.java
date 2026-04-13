package alphabets;

import exception.AlphabetsException;

import java.util.*;

public class RuAlphabet {
    private static final Character[] RU_CHARACTERS = {
            'а', 'б', 'в','г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т',
            'у', 'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я'
    };

    private static final Character[] SYMBOLS = {
            '.', ',', '«', '»', '"', '\'', ':', '-', '!', '?', ' '
    };


    private final List<Character> characterList;
    private final Map<Character, Integer> characterIntegerMap;

    public RuAlphabet() {
        this.characterList = new ArrayList<>();

        characterList.addAll(Arrays.asList(RU_CHARACTERS));
        characterList.addAll(Arrays.asList(SYMBOLS));

        characterIntegerMap = new HashMap<>();
        for (int i = 0; i < this.characterList.size(); i++) {
            characterIntegerMap.put(characterList.get(i), i);
        }
    }

    public int getSize() {
        return characterList.size();
    }

    public Character getCharByIndex(int index) {
        if (index < 0 || index >= characterList.size()) {
            throw new AlphabetsException("Некорректный индекс символа " + index +
                    ". Допустимое значение для индекса от 0 до " + (characterList.size() - 1));
        }
        return characterList.get(index);
    }

    public int getIndexByChar(Character character) {
        if (character == null || !characterIntegerMap.containsKey(character)) {
            throw new AlphabetsException("Некорректный символ " + character +
                    ". Символ не найден в списке допустимых символов" + characterIntegerMap.keySet());
        }
        return characterIntegerMap.get(character);
    }
}
