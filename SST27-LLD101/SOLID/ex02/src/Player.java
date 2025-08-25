public class Player {
    private FrameDecoder decoder;
    private MediaRenderer renderer;
    private FrameCache cache;

    public Player(FrameDecoder decoder, MediaRenderer renderer, FrameCache cache) {
        this.decoder = decoder;
        this.renderer = renderer;
        this.cache = cache;
    }

    public void play(byte[] fileBytes) {
        Frame frame = decoder.decode(fileBytes);
        renderer.render(fileBytes);
        cache.cache(frame);
    }
}