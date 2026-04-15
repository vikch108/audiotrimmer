package services;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class AudioLoadService {

    private byte[] audioBytes;
    private AudioFormat audioFormat;

    public void load(File file)
            throws UnsupportedAudioFileException, IOException {

        AudioInputStream stream =
                AudioSystem.getAudioInputStream(file);

        audioFormat = stream.getFormat();

        audioBytes = stream.readAllBytes();
    }

    public byte[] getAudioBytes() {
        return audioBytes;
    }

    public AudioFormat getAudioFormat() {
        return audioFormat;
    }
}