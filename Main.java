interface Employee {
    String getName();
    String getBirthDate();
    String getPosition();
    void work();        
    double calculateSalary(); 
}

public class Main {
    public static void main(String[] args) {

        Employee manager = new Employee() {
            private final String name = "Иванов Иван Иванович";
            private final String birthDate = "12.03.1985";
            private final String position = "Менеджер";

            @Override
            public String getName() { return name; }

            @Override
            public String getBirthDate() { return birthDate; }

            @Override
            public String getPosition() { return position; }

            @Override
            public void work() {
                System.out.println(position + " управляет командой и планирует задачи.");
            }

            @Override
            public double calculateSalary() {
                return 85000.0;
            }
        };

        Employee developer = new Employee() {
            private final String name = "Асилбек Мансуров Джамшид угли";
            private final String birthDate = "24.09.2001";
            private final String position = "Разработчик";

            @Override
            public String getName() { return name; }

            @Override
            public String getBirthDate() { return birthDate; }

            @Override
            public String getPosition() { return position; }

            @Override
            public void work() {
                System.out.println(position + " пишет код и исправляет ошибки.");
            }

            @Override
            public double calculateSalary() {
                return 120000.0;
            }
        };

        printEmployee(manager);
        printEmployee(developer);
    }

    public static void printEmployee(Employee e) {
        System.out.println("\n=== Сотрудник ===");
        System.out.println("ФИО: " + e.getName());
        System.out.println("Дата рождения: " + e.getBirthDate());
        System.out.println("Должность: " + e.getPosition());
        System.out.println("Зарплата: " + e.calculateSalary() + " руб.");
        e.work();
    }
}
