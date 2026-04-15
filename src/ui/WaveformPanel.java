package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class WaveformPanel extends JPanel {

    private byte[] audioBytes;

    private int startMarker = 100;
    private int endMarker = 500;

    private boolean draggingStart = false;
    private boolean draggingEnd = false;

    public WaveformPanel() {

        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(800, 300));

        MouseAdapter mouseAdapter = new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                if (audioBytes == null) return;

                int x = e.getX();

                if (Math.abs(x - startMarker) < 10) {
                    draggingStart = true;
                }

                if (Math.abs(x - endMarker) < 10) {
                    draggingEnd = true;
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                draggingStart = false;
                draggingEnd = false;
            }

            @Override
            public void mouseDragged(MouseEvent e) {
            
                if (audioBytes == null) return;
            
                int x = Math.max(0, Math.min(e.getX(), getWidth()));
            
                if (draggingStart) {
                    startMarker = Math.min(x, endMarker - 10);
                    repaint();
                }
            
                if (draggingEnd) {
                    endMarker = Math.max(x, startMarker + 10);
                    repaint();
                }
            }
        };

        addMouseListener(mouseAdapter);
        addMouseMotionListener(mouseAdapter);
    }

    public void setAudioBytes(byte[] audioBytes) {
        this.audioBytes = audioBytes;
        repaint();
    }

    public byte[] getAudioBytes() {
        return audioBytes;
    }

    public float getStartRatio() {
        return (float) startMarker / getWidth();
    }

    public float getEndRatio() {
        return (float) endMarker / getWidth();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        if (audioBytes == null) {
            drawEmptyState(g2);
            return;
        }

        drawWaveform(g2);
        drawMarkers(g2);
    }

    private void drawEmptyState(Graphics2D g2) {

        g2.setColor(Color.GRAY);
        g2.setFont(new Font("Arial", Font.BOLD, 18));

        String text = "Add Audio to Start";

        FontMetrics fm = g2.getFontMetrics();

        int x = (getWidth() - fm.stringWidth(text)) / 2;
        int y = getHeight() / 2;

        g2.drawString(text, x, y);
    }

    private void drawWaveform(Graphics2D g2) {

        g2.setColor(Color.GREEN);

        int width = getWidth();
        int height = getHeight();

        int step = Math.max(1, audioBytes.length / width);

        for (int i = 0; i < width; i++) {

            int index = i * step;

            if (index >= audioBytes.length) break;

            int value = audioBytes[index];

            int y = (int) ((value / 128.0) * height / 2);

            g2.drawLine(
                    i,
                    height / 2 - y,
                    i,
                    height / 2 + y
            );
        }
    }

    private void drawMarkers(Graphics2D g2) {
    
        int width = getWidth();
    
        int safeStart = Math.max(0, Math.min(startMarker, width - 6));
        int safeEnd = Math.max(0, Math.min(endMarker, width - 6));
    
        g2.setStroke(new BasicStroke(3));
    
        // Start
        g2.setColor(Color.RED);
        g2.drawLine(safeStart, 0, safeStart, getHeight());
        g2.fillRect(safeStart - 3, 0, 6, getHeight());
    
        // End
        g2.setColor(Color.YELLOW);
        g2.drawLine(safeEnd, 0, safeEnd, getHeight());
        g2.fillRect(safeEnd - 3, 0, 6, getHeight());
    }
}