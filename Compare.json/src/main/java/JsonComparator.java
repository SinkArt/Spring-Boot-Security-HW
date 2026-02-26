import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonComparator {

    public void compare(String name, String previousJson, String currentJson) {
    }import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.core.JsonProcessingException;

    public class JsonComparator {

        private final ObjectMapper mapper = new ObjectMapper();

        /**
         * Порівнює вміст двох JSON-рядків і виводить знайдені зміни.
         * @param name Назва конфігураційного файлу.
         * @param previousJson Попередній JSON (з історії).
         * @param currentJson Поточний JSON (щойно завантажений).
         */
        public void compare(String name, String previousJson, String currentJson) {
            if (previousJson == null || previousJson.isEmpty()) {
                System.out.println("\n[!] Конфіг " + name + ": Немає попередньої історії для порівняння.");
                return;
            }

            if (previousJson.equals(currentJson)) {
                System.out.println("\n[OK] Конфіг " + name + ": Без змін.");
                return;
            }

            System.out.println("\n[!!!] Конфіг " + name + ": ВИЯВЛЕНО ЗМІНИ!");

            try {
                // Перетворюємо JSON-рядки на JsonNode для зручного порівняння
                JsonNode prevNode = mapper.readTree(previousJson);
                JsonNode currNode = mapper.readTree(currentJson);

                // Оскільки просте порівняння об'єктів JsonNode є складним для виведення ДЕТАЛЬНИХ змін,
                // тут ми обмежуємося виведенням розміру, щоб вказати на факт зміни.
                // Для детального виведення змін потрібна спеціалізована бібліотека (наприклад, json-patch).

                if (prevNode.size() != currNode.size()) {
                    System.out.printf("  > Розмір об'єкта змінився: %d -> %d елементів.\n", prevNode.size(), currNode.size());
                } else {
                    System.out.println("  > Зміст файлу змінився (порівняння по рядку).");
                }
                // У реальному проекті тут би викликався рекурсивний метод порівняння вузлів.

            } catch (JsonProcessingException e) {
                System.err.println("Помилка обробки JSON для " + name + ": " + e.getMessage());
            }
        }
    }
}
