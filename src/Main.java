//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задача 1
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        // Задача 2
        String reportFullName = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + reportFullName);

        // Задача 3
        fullName = "Иванов Семён Семёнович";
        String replacedFullName = fullName.replace("ё", "е");
        System.out.println("Данные Ф. И. О. сотрудника — " + replacedFullName);
    }
}