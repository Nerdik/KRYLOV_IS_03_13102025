class Dog extends Animal {
    static int amountOfDogs;

    public Dog (String name, int distance) {
        super (name, distance);
        amountOfDogs ++;
    }

    @Override
    public void swim() {
        if (distance <= 10) {
            System.out.printf("%s проплыл %s м. \n", name, distance);
        } else {
            System.out.printf("%s не может проплыть такую дистанцию. \n", name);
        }
    }

    @Override
    public void run() {
        if (distance <= 500) {
            System.out.printf("%s пробежал %s м. \n", name, distance);
        } else {
            System.out.printf("%s не может пробежать такую дистанцию. \n", name);
        }
    }
}
