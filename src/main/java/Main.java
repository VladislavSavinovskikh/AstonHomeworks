public class Main {
    static void main(String[] args) {
        try {
            CustomHashMap<String, String> customHashMap = new CustomHashMap<>();

            customHashMap.put("First Key", "First Value");
            customHashMap.put("Second Key", "Second Value");
            customHashMap.put("Third Key", "Third Value");
            customHashMap.put("Fourth Key", "Fourth Value");

            System.out.println(customHashMap.values());
            System.out.println(customHashMap.keySet());

            customHashMap.put("First Key", "New Value");
            customHashMap.remove("Fourth Key");

            System.out.println(customHashMap.isEmpty());
            System.out.println(customHashMap.size());

            System.out.println(customHashMap.values());
            System.out.println(customHashMap.keySet());

            System.out.println(customHashMap.get("First Key"));
        }
        catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
