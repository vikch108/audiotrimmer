package services;

import javax.sound.sampled.AudioFormat;

public class AudioTrimService {

    public byte[] trim(
            byte[] audioBytes,
            float startRatio,
            float endRatio,
            AudioFormat format
    ) {

        if (audioBytes == null) return null;

        int frameSize = format.getFrameSize();

        int start =
                (int) (startRatio * audioBytes.length);

        int end =
                (int) (endRatio * audioBytes.length);

        // Align to frame boundary
        start = start - (start % frameSize);
        end = end - (end % frameSize);

        // Safety checks
        start = Math.max(0, start);
        end = Math.min(audioBytes.length, end);

        if (end <= start) {
            return new byte[0];
        }

        int length = end - start;

        byte[] trimmed = new byte[length];

        System.arraycopy(
                audioBytes,
                start,
                trimmed,
                0,
                length
        );

        return trimmed;
    }
}