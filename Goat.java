class Goat extends Livestock {

    public Goat(String name, int age) {
        super(name, age, "ows");
    }

    @Override
    public void makeSound() {
        System.out.println(name + ":maaiii");
    }
}