package services;

import javax.sound.sampled.*;
import java.io.*;

public class AudioExportService {

    public void export(
            byte[] audioBytes,
            AudioFormat format,
            File output
    ) {

        try {

            ByteArrayInputStream bais =
                    new ByteArrayInputStream(audioBytes);

            AudioInputStream stream =
                    new AudioInputStream(
                            bais,
                            format,
                            audioBytes.length / format.getFrameSize()
                    );

            AudioSystem.write(
                    stream,
                    AudioFileFormat.Type.WAVE,
                    output
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}