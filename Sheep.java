class Sheep extends Livestock {

    public Sheep(String name, int age) {
        super(name, age, "ows");
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": maaaii");
    }
}