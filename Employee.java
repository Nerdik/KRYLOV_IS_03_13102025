class Employee {
    String name;
    String surname;
    String familyName;
    String position;
    String email;
    String phoneNumber;
    int salary;
    int age;

    public Employee (
        String name,
        String surname,
        String familyName,
        String position,
        String email,
        String phoneNumber,
        int salary,
        int age
    ) {
        this.name = name;
        this.surname = surname;
        this.familyName = familyName;
        this.position = position;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.salary = salary;
        this.age = age;
    }

    void info() {
        System.out.println("-------------------------------------------");
        System.out.printf("ФИО: %s %s %s\n", name, surname, familyName);
        System.out.printf("Должность: %s\n", position);
        System.out.printf("Адрес email: %s\n", email);
        System.out.printf("Телефон: %s\n", phoneNumber);
        System.out.printf("Зарплата: %s руб.\n", salary);
        System.out.printf("Возраст: %s лет\n", age);
        System.out.println("-------------------------------------------\n");
    }
}
