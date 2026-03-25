class Camel extends Livestock implements WorkRole {

    public Camel(String name, int age) {
        super(name, age, "ows");
    }

    @Override
    public void makeSound() {
        System.out.println(name + ":builna");
    }

    @Override
    public String performTask() {
        return "temeeg achilgad heregledeg.";
    }
}