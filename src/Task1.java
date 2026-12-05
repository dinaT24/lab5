import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class Task1 {
    public static final String TEXT = "Искусство сопровождает человека с древних времён. "
            + "Первые рисунки на стенах пещер показывают, что человек всегда хотел рассказать о мире и о своей жизни. "
            + "Со временем искусство стало разнообразнее: появились живопись, музыка, театр, литература и кино. "
            + "Каждый вид искусства по-своему передаёт чувства и мысли человека. "
            + "Искусство помогает увидеть привычный мир по-новому и понять других людей. "
            + "Поэтому искусство остаётся важной частью жизни каждого человека.";

    public static void main(String[] args) {
        List<String> words = getWords(TEXT);

        TreeSet<String> uniqueWords = new TreeSet<>(words);

        System.out.println("Текст:");
        System.out.println(TEXT);
        System.out.println();
        System.out.println("Общее количество слов: " + words.size());
        System.out.println("Количество уникальных слов: " + uniqueWords.size());
        System.out.println("Уникальные слова по алфавиту:");
        for (String word : uniqueWords) {
            System.out.println(word);
        }
    }

    public static List<String> getWords(String text) {
        List<String> words = new ArrayList<>();
        String[] parts = text.toLowerCase().split("[^\\p{L}\\p{N}-]+");
        for (String part : parts) {
            if (!part.isEmpty()) {
                words.add(part);
            }
        }
        return words;
    }
}