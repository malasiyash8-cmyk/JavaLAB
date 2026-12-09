import javax.swing.*;
import java.awt.*;
import java.io.*;

// Q8. Simple Notepad - Swing (File -> New, Open, Save, Exit)
public class Q08_SimpleNotepadSwing {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Notepad");
            frame.setSize(600, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JTextArea textArea = new JTextArea();
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

            JMenuBar menuBar = new JMenuBar();
            JMenu fileMenu = new JMenu("File");
            JMenuItem newItem = new JMenuItem("New");
            JMenuItem openItem = new JMenuItem("Open");
            JMenuItem saveItem = new JMenuItem("Save");
            JMenuItem exitItem = new JMenuItem("Exit");
            fileMenu.add(newItem);
            fileMenu.add(openItem);
            fileMenu.add(saveItem);
            fileMenu.addSeparator();
            fileMenu.add(exitItem);
            menuBar.add(fileMenu);
            frame.setJMenuBar(menuBar);

            JFileChooser chooser = new JFileChooser();

            newItem.addActionListener(e -> textArea.setText(""));

            openItem.addActionListener(e -> {
                if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                        textArea.read(br, null);
                        frame.setTitle("Simple Notepad - " + file.getName());
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Could not open file: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            saveItem.addActionListener(e -> {
                if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                        textArea.write(bw);
                        frame.setTitle("Simple Notepad - " + file.getName());
                        JOptionPane.showMessageDialog(frame, "File saved successfully.");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Could not save file: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            exitItem.addActionListener(e -> System.exit(0));

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
