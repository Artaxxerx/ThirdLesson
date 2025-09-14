import java.util.*;


public class Main {
    public static void main(String[] args) {

        //Задача 1: Управление списком студентов
        List<Student> students = new ArrayList<>();

        Student student1 = new Student(1,"Степан", 1);
        Student student2 = new Student(2,"Николай", 2);
        Student student3 = new Student(3,"Михаил", 3);

        //Добавление студента в список
        StudentService.StudentAdd(students, student3);
        //Поиск студента по имени
        StudentService.StudentSearch(students, "Михаил");
        //Поиск студента по grade
        StudentService.SearchStudentByGrade(students, 3);
        //Удаление студента
        StudentService.StudentDelete(students, 3);
        System.out.println();

        //2 Уникальные элементы
        List<Integer> digits = new ArrayList<>();
        digits.add(1);
        digits.add(2);
        digits.add(3);
        digits.add(3);
        digits.add(2);
        digits.add(4);

        Set<Integer> uniqueDigits = new HashSet<>(digits);

        int uniqueNumbers = uniqueDigits.size();

        System.out.println("количество уникальных чисел " + uniqueNumbers);

        System.out.println();

        //3 Словарь перевода
        Map<String, String> dictionary = new HashMap<>();

        DictionaryService.addWord(dictionary, "Один", "One");
        DictionaryService.addWord(dictionary, "Два", "Two");
        DictionaryService.addWord(dictionary, "Три", "Three");
        DictionaryService.addWord(dictionary, "Четыре", "Four");
        DictionaryService.addWord(dictionary, "Пять", "Five");
        DictionaryService.addWord(dictionary, "Шесть", "Six");

        //Поиск слова в словаре
        DictionaryService.searchAWord(dictionary, "Три");

        //Удаление слова из словаря
        DictionaryService.removeAWord(dictionary, "One");
        System.out.println();

        //4 История операций
        List<Integer> history = new LinkedList<>();

        HistoryService.addOperation(history);
        HistoryService.lastOperation(history);
        HistoryService.removeLast(history);


        //5 Рейтинг игроков
        Set <Player> players = new TreeSet<>();

        players.add(new Player("Player1", 11));
        players.add(new Player("Player2", 452));
        players.add(new Player("Player3", 53));
        players.add(new Player("Player4", 12));
        players.add(new Player("Player5", 54));
        players.add(new Player("Player6", 64));


        for (Player player : players) {
            System.out.println(player.getScore());
        }
    }
}