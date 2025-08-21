import javax.swing.*;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;


public class Main {

    public static JFrame jFrame = new JFrame();
    public static JPanel panel = new JPanel();
    public static void main(String[] args) throws IOException {
        jframe_windows();
    }

    public static void jframe_windows() throws IOException {

        File file = new File("C:\\Users\\user1\\text.txt");
        Path p_c = Paths.get("C:\\");
        Path p_d = Paths.get("D:\\");
        Path p_e = Paths.get("E:\\");
        Path p_f = Paths.get("F:\\");
        FileSystem fs = p_f.getFileSystem();
        FileStore fileStore1 = Files.getFileStore(Paths.get("C:\\"));
        FileStore fileStore2 = Files.getFileStore(Paths.get("D:\\"));
        FileStore fileStore3 = Files.getFileStore(Paths.get("E:\\"));
        FileStore fileStore4 = Files.getFileStore(Paths.get("F:\\"));
        String[] columnNames = {""
        };
        Object[] [] data ={

                {p_c.toString() + "" +  fileStore1.getTotalSpace()/1024/1024/1024 +  " GB "
                        + "  Total space on drive " + " "
                        + fileStore1.getUsableSpace()/1024/1024/1024 + "GB"
                },
                {p_d.toString() + "" + fileStore2.getTotalSpace()/1024/1024/1024 + " GB "
                        + " Total space on drive " + " " + fileStore2.getUsableSpace()/1024/1024/1024 + "GB"
                },

                {p_e.toString() + "" +  fileStore3.getTotalSpace()/1024/1024/1024 +  " GB "
                        + "  Total space on drive " + " "
                        + fileStore3.getUsableSpace()/1024/1024/1024 + "GB"
                },
                {p_f.toString() + "" + fileStore4.getTotalSpace()/1024/1024/1024 + " GB "
                        + " Total space on drive " + " " + fileStore4.getUsableSpace()/1024/1024/1024 + "GB"
                },

        };

        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write(p_c.toString() + "" +  fileStore1.getTotalSpace()/1024/1024/1024 +  " GB "
                + "  Total space on drive " + " "
                + fileStore1.getUsableSpace()/1024/1024/1024 + "GB"
                + p_d.toString() + "" + fileStore2.getTotalSpace()/1024/1024/1024 + " GB "
                + " Total space on drive " + " " + fileStore2.getUsableSpace()/1024/1024/1024 + "GB"
                + p_e.toString() + "" +  fileStore3.getTotalSpace()/1024/1024/1024 +  " GB "
                + "  Total space on drive " + " "
                + fileStore3.getUsableSpace()/1024/1024/1024 + "GB"
                +
                p_f.toString() + "" + fileStore4.getTotalSpace()/1024/1024/1024 + " GB "
                + " Total space on drive " + " " + fileStore4.getUsableSpace()/1024/1024/1024 + "GB" );

        fileWriter.flush();
        fileWriter.close();
        JTable table = new JTable(data,columnNames);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel.setLayout(new FlowLayout());
        jFrame.setSize(500, 500);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);
        table.setVisible(true);
        jFrame.setContentPane(panel);
        jFrame.setLocationRelativeTo(null);
        jFrame.setResizable(false);
        jFrame.setLocationByPlatform(true);
        jFrame.setVisible(true);
        jFrame.getContentPane().add(scrollPane);

    }




}