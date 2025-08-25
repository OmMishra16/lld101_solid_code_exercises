public class Demo06 {
    public static void main(String[] args) {
        Aviary aviary = new Aviary();
        
        FlyingBird flyingBird = new FlyingBird();
        Penguin penguin = new Penguin();
        
        aviary.release(flyingBird);
        aviary.release(penguin);
        
        aviary.releaseFlyingBird(flyingBird);
    }
}
