import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task2 {
    public static void main(String[] args) {
        // список слов берётся из задачи 1
        List<String> words = Task1.getWords(Task1.TEXT);

        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCount.entrySet());
        entries.sort((a, b) -> {
            if (!b.getValue().equals(a.getValue())) {
                return b.getValue() - a.getValue();
            }
            return a.getKey().compareTo(b.getKey());
        });

        System.out.println("Всего разных слов в Map: " + wordCount.size());
        System.out.println("5 слов с наибольшим количеством вхождений:");
        for (int i = 0; i < 5 && i < entries.size(); i++) {
            Map.Entry<String, Integer> entry = entries.get(i);
            System.out.println((i + 1) + ". " + entry.getKey() + " - " + entry.getValue());
        }
    }
}