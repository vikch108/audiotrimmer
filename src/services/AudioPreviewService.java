
package services;

import javax.sound.sampled.*;
import java.io.ByteArrayInputStream;

public class AudioPreviewService {

    public void preview(
            byte[] audioBytes,
            AudioFormat format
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

            Clip clip = AudioSystem.getClip();
            clip.open(stream);
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}