import java.util.Map;

public class DictionaryService {
    public static void addWord(Map<String, String> dictionaries, String key, String value) {
        if (!dictionaries.containsKey(key)) {
            dictionaries.put(key, value);
            System.out.println("Слово " + key + " добавлено в словарь.");
        }else {
            System.out.println("Слово " + key + " уже есть в словаре.");
        }
    }

    public static void removeAWord(Map<String, String> dictionaries, String key) {
        if (dictionaries.containsKey(key)) {
            dictionaries.remove(key);
        }else{
            System.out.println("Слова " + key + " нет в словаре.");
        }
    }

    public static void searchAWord(Map<String, String> dictionaries, String key) {
        for (Map.Entry<String, String> entry : dictionaries.entrySet()) {
            if(entry.getKey().equals(key)) {
                System.out.println(entry.getValue());
            }
        }
    }
}
