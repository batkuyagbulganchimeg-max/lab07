public class Main {
    public static void main(String[] args) {

        Herd herd = new Herd();

        herd.addLivestock(new Horse("sharga", 5));
        herd.addLivestock(new Sheep("tsashan", 2));
        herd.addLivestock(new Camel("borhoi", 7));
        herd.addLivestock(new Goat("buulai", 3));
        herd.addLivestock(new Cow("tsoohor", 4));

        herd.dailyRoutine();
    }
}