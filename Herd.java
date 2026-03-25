import java.util.ArrayList;

class Herd {

    private ArrayList<Livestock> animals = new ArrayList<>();

    public void addLivestock(Livestock animal) {
        animals.add(animal);
    }

    public void dailyRoutine() {
        for (Livestock a : animals) {

            a.makeSound();      
            a.graze();           
            a.graze(a.food);     

            if (a instanceof WorkRole) {
                WorkRole w = (WorkRole) a;
                System.out.println(w.performTask());
            }

            System.out.println("------");
        }
    }
}