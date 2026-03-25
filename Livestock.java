abstract class Livestock {

    protected String name;
    protected int age;
    protected String food; 

    public Livestock(String name, int age, String food) {
        this.name = name;
        this.age = age;
        this.food = food;
    }

    public abstract void makeSound();

    public void graze() {
        System.out.println(name + " tal deeguur belchine");
    }

    // Overloading
    public void graze(String food) {
        System.out.println(name + " " + food + " idej baina");
    }
}