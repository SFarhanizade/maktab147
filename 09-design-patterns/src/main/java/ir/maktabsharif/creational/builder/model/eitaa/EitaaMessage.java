package ir.maktabsharif.creational.builder.model.eitaa;

import ir.maktabsharif.creational.builder.model.Message;

public class EitaaMessage implements Message {
    private final String text;
    private final Object image;
    private final Object video;

    public EitaaMessage(String text, Object image, Object video) {
        this.text = text;
        this.image = image;
        this.video = video;
    }

    @Override
    public String toString() {
        return "EitaaMessage{" +
               "text='" + text + '\'' +
               ", image=" + image +
               ", video=" + video +
               '}';
    }
}
