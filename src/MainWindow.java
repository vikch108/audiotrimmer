
import controller.ControlPanel;
import services.*;
import ui.WaveformPanel;

import javax.swing.*;
import javax.sound.sampled.AudioFormat;
import java.awt.*;
import java.io.File;

public class MainWindow extends JFrame {

    private WaveformPanel waveformPanel;
    private ControlPanel controlPanel;

    // Services
    private AudioLoadService loadService;
    private AudioTrimService trimService;
    private AudioPreviewService previewService;
    private AudioExportService exportService;

    private byte[] trimmedAudio;

    public MainWindow() {

        setTitle("Audio Trimmer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        waveformPanel = new WaveformPanel();
        controlPanel = new ControlPanel();

        add(waveformPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        initializeServices();
        initializeActions();

        setSize(900, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeServices() {

        loadService = new AudioLoadService();
        trimService = new AudioTrimService();
        previewService = new AudioPreviewService();
        exportService = new AudioExportService();
    }

    private void initializeActions() {

        // Add Audio Button
        controlPanel.getAddAudioButton().addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                try {

                    File file = chooser.getSelectedFile();

                    loadService.load(file);

                    waveformPanel.setAudioBytes(
                            loadService.getAudioBytes()
                    );

                    controlPanel.enableActions();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });


        // Preview Button
        controlPanel.getPreviewButton().addActionListener(e -> {

            trimmedAudio = trimService.trim(
                    loadService.getAudioBytes(),
                    waveformPanel.getStartRatio(),
                    waveformPanel.getEndRatio(),
                    loadService.getAudioFormat()
            );

            previewService.preview(
                    trimmedAudio,
                    loadService.getAudioFormat()
            );
        });


        // Download Button
        controlPanel.getDownloadButton().addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showSaveDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();

                trimmedAudio = trimService.trim(
                        loadService.getAudioBytes(),
                        waveformPanel.getStartRatio(),
                        waveformPanel.getEndRatio(),
                        loadService.getAudioFormat()
                );

                exportService.export(
                        trimmedAudio,
                        loadService.getAudioFormat(),
                        file
                );
            }

        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MainWindow();
        });
    }
}