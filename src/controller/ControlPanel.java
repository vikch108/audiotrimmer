package controller;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    private JButton addAudioButton;
    private JButton previewButton;
    private JButton downloadButton;

    public ControlPanel() {

        setLayout(new FlowLayout(FlowLayout.CENTER));

        addAudioButton = new JButton("Add Audio");
        previewButton = new JButton("Preview");
        downloadButton = new JButton("Download");

        previewButton.setEnabled(false);
        downloadButton.setEnabled(false);

        add(addAudioButton);
        add(previewButton);
        add(downloadButton);
    }

    public JButton getAddAudioButton() {
        return addAudioButton;
    }

    public JButton getPreviewButton() {
        return previewButton;
    }

    public JButton getDownloadButton() {
        return downloadButton;
    }

    public void enableActions() {
        previewButton.setEnabled(true);
        downloadButton.setEnabled(true);
    }
}