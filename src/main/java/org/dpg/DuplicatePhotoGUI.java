package org.dpg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;

public class DuplicatePhotoGUI extends JFrame {

    private JTextArea outputArea;
    private JButton selectFolderButton;

    public DuplicatePhotoGUI() {
        setTitle("Duplicate Photo Segregator");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        selectFolderButton = new JButton("Select Folder");
        selectFolderButton.addActionListener(e -> chooseFolder());

        add(scrollPane, BorderLayout.CENTER);
        add(selectFolderButton, BorderLayout.SOUTH);
    }

    private void chooseFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFolder = chooser.getSelectedFile();
            outputArea.setText("Scanning folder: " + selectedFolder.getAbsolutePath() + "\n");
            segregateDuplicates(selectedFolder);
        }
    }

    private void segregateDuplicates(File folder) {
        File duplicatesFolder = new File(folder, "duplicates");
        if (!duplicatesFolder.exists()) {
            duplicatesFolder.mkdir();
        }

        Map<String, File> hashMap = new HashMap<>();
        File[] files = folder.listFiles();

        if (files == null) {
            outputArea.append("No files found.\n");
            return;
        }

        for (File file : files) {
            if (file.isFile()) {
                try {
                    String hash = getFileChecksum(file);
                    if (hashMap.containsKey(hash)) {
                        Path targetPath = Paths.get(duplicatesFolder.getAbsolutePath(), file.getName());
                        Files.move(file.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);
                        outputArea.append("Moved duplicate: " + file.getName() + "\n");
                    } else {
                        hashMap.put(hash, file);
                    }
                } catch (Exception ex) {
                    outputArea.append("Error processing: " + file.getName() + "\n");
                }
            }
        }

        outputArea.append("✅ Segregation complete.\n");
    }

    private String getFileChecksum(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("MD5");
        try (InputStream fis = new FileInputStream(file)) {
            byte[] byteArray = new byte[1024];
            int bytesCount;
            while ((bytesCount = fis.read(byteArray)) != -1) {
                digest.update(byteArray, 0, bytesCount);
            }
        }

        byte[] bytes = digest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DuplicatePhotoGUI gui = new DuplicatePhotoGUI();
            gui.setVisible(true);
        });
    }
}
