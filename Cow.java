class Cow extends Livestock {

    public Cow(String name, int age) {
        super(name, age, "ows");
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": mmmuuuu");
    }
}