class Cat extends Animal {
    static int amountOfCats;

    public Cat (String name, int distance) {
        super (name, distance);
        amountOfCats ++;
    }

    @Override
    public void swim() {
        System.out.printf("%s не умеет плавать. \n", name);
    }

    @Override
    public void run() {
        if (distance <= 200) {
            System.out.printf("%s пробежал %s м. \n", name, distance);
        } else {
            System.out.printf("%s не может пробежать такую дистанцию. \n", name);
        }
    }
}
