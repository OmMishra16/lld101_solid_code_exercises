public class Demo02 {
    public static void main(String[] args) {
        FrameDecoder decoder = new FrameDecoder();
        MediaRenderer renderer = new MediaRenderer();
        FrameCache cache = new FrameCache();
        
        Player player = new Player(decoder, renderer, cache);
        player.play(new byte[]{1,2,3,4});
    }
}
