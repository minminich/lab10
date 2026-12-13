import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in, "UTF-8");
    private static final University university = new University();
    private static boolean echo;  

    public static void main(String[] args) {
        echo = args.length > 0 && args[0].equals("--echo");
        university.addEmployee(new AdministrativeEmployee(1, "Иванов И.И.", "ivanov@vsu.ru"));

        while (true) {
            System.out.println("\n1-факультет 2-кафедра 3-адм. сотрудник 4-науч. сотрудник 5-курс");
            System.out.println("6-преподаватель 7-назначить курс 8-проект 9-участие в проекте 10-показать всё 0-выход");
            String cmd = read("Команда");
            if (cmd.equals("0")) break;
            try {
                run(cmd);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести число");
            } catch (DateTimeParseException e) {
                System.out.println("Ошибка: дата должна быть в формате ГГГГ-ММ-ДД");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void run(String cmd) {
        switch (cmd) {
            case "1" -> {
                university.addFaculty(read("Название факультета"), readInt("Соц. код декана"),
                        read("Первая кафедра"), read("Адрес кафедры"));
                System.out.println("Факультет добавлен");
            }
            case "2" -> {
                Faculty f = found(university.findFaculty(read("Факультет")), "Факультет не найден");
                f.addInstitute(read("Название кафедры"), read("Адрес"));
                System.out.println("Кафедра добавлена");
            }
            case "3" -> {
                int ssNo = readInt("Соц. код");
                if (university.findEmployee(ssNo) != null) {
                    throw new IllegalArgumentException("Сотрудник с таким соц. кодом уже есть");
                }
                university.addEmployee(new AdministrativeEmployee(ssNo, read("Имя"), read("E-mail")));
                System.out.println("Сотрудник добавлен");
            }
            case "4", "6" -> hire(cmd.equals("6"));
            case "5" -> {
                university.addCourse(new Course(readInt("Номер курса"), read("Название"),
                        Float.parseFloat(read("Часов в неделю"))));
                System.out.println("Курс добавлен");
            }
            case "7" -> {
                Employee e = university.findEmployee(readInt("Соц. код преподавателя"));
                if (!(e instanceof Lecturer lecturer)) {
                    throw new IllegalArgumentException("Преподаватель не найден");
                }
                lecturer.teach(found(university.findCourse(readInt("Номер курса")), "Курс не найден"));
                System.out.println("Курс назначен");
            }
            case "8" -> {
                university.addProject(new Project(read("Название проекта"),
                        LocalDate.parse(read("Дата начала")), LocalDate.parse(read("Дата окончания"))));
                System.out.println("Проект добавлен");
            }
            case "9" -> {
                Employee e = university.findEmployee(readInt("Соц. код сотрудника"));
                if (!(e instanceof ResearchAssociate researcher)) {
                    throw new IllegalArgumentException("Научный сотрудник не найден");
                }
                Project p = found(university.findProject(read("Название проекта")), "Проект не найден");
                researcher.joinProject(p, readInt("Количество часов"));
                System.out.println("Участие записано");
            }
            case "10" -> System.out.println(university.getInfo());
            default -> System.out.println("Нет такой команды");
        }
    }

    private static void hire(boolean isLecturer) {
        int ssNo = readInt("Соц. код");
        String name = read("Имя");
        String email = read("E-mail");
        String field = read("Область исследований");
        Institute institute = found(university.findInstitute(read("Кафедра")), "Кафедра не найдена");
        if (university.findEmployee(ssNo) != null) {
            throw new IllegalArgumentException("Сотрудник с таким соц. кодом уже есть");
        }
        if (isLecturer) {
            Course course = found(university.findCourse(readInt("Номер курса")), "Курс не найден");
            university.addEmployee(new Lecturer(ssNo, name, email, field, institute, course));
        } else {
            university.addEmployee(new ResearchAssociate(ssNo, name, email, field, institute));
        }
        System.out.println("Сотрудник добавлен");
    }

    private static <T> T found(T value, String message) {
        if (value == null) throw new IllegalArgumentException(message);
        return value;
    }

    private static String read(String prompt) {
        System.out.print(prompt + ": ");
        String line = in.hasNextLine() ? in.nextLine().trim() : "0";
        if (echo) System.out.println(line);
        return line;
    }

    private static int readInt(String prompt) {
        return Integer.parseInt(read(prompt));
    }
}
