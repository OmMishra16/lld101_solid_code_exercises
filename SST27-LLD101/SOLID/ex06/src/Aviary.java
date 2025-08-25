class Aviary {
    public void release(Bird bird) {
        bird.move();
        System.out.println("Released");
    }
    
    public void releaseFlyingBird(Flyable flyingBird) {
        flyingBird.fly();
        System.out.println("Released flying bird");
    }
}