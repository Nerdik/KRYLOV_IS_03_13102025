abstract class Animal {
    String name;
    int distance;
    static int amountOfAnimals;

    public Animal (String name, int distance) {
        this.name = name;
        this.distance = distance;
        amountOfAnimals ++;
    }

    void run() {
        System.out.printf("%s пробежал %s м. \n", name, distance);
    }

    void swim() {
        System.out.printf("%s проплыл %s м. \n", name, distance);
    }
}
