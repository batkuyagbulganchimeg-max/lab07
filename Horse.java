class Horse extends Livestock implements WorkRole {

    public Horse(String name, int age) {
        super(name, age, "ows"); 
    }

    @Override
    public void makeSound() {
        System.out.println(name + ":yntsgaana");
    }

    @Override
    public String performTask() {
        return "moriig unalgad heregledeg.";
    }
}