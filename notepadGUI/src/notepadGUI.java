import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.nio.file.*;
import java.io.*;

class Notepad extends JFrame
{
private JTextArea textArea;
private BorderLayout borderLayout;
private JMenuBar menuBar;
private JMenu Menu1,Menu2;
private JMenuItem exit;
private JMenuItem save;
private JMenuItem font;
private Font textFont;
private Container container;
private JScrollPane scrollPane;
Notepad()
{
super("MyNotepad");
textArea=new JTextArea();
menuBar=new JMenuBar();
borderLayout=new BorderLayout();
scrollPane=new JScrollPane(textArea,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
setLayout(borderLayout);
//add(textArea,BorderLayout.CENTER);
add(scrollPane);
textFont=new Font("serif",Font.PLAIN,24);
textArea.setFont(textFont);
Menu1=new JMenu("File");
Menu2=new JMenu("Edit");
menuBar=new JMenuBar();
Menu1.add(new JMenuItem("Open"));
Menu1.add(new JMenuItem("Recent"));
exit=new JMenuItem("Exit");
save=new JMenuItem("Save");
font=new JMenuItem("Font Size");
Menu1.add(exit);
Menu1.add(save);
Menu2.add(font);
menuBar.add(Menu1);
menuBar.add(Menu2);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setJMenuBar(menuBar);
Dimension dimension=Toolkit.getDefaultToolkit().getScreenSize();
int width=dimension.width/2-(800)/2;
int height=dimension.height/2-(600)/2;
setLocation(width,height);
setSize(800,600);
setVisible(true);
addActionListener();
}
public void addActionListener()
{
this.exit.addActionListener((e)->{
int response=JOptionPane.showConfirmDialog(null,"Sure! You Want to Close","Warning",JOptionPane.YES_NO_OPTION);
if(response==JOptionPane.YES_OPTION) System.exit(0);
else return;
});
this.save.addActionListener((actionEvent)->{
try
{
String fileName=JOptionPane.showInputDialog(null,"Enter File Name");
if(fileName==null) return;
Path path=Paths.get(fileName).toAbsolutePath().normalize();
String content=textArea.getText();
Files.write(path,content.getBytes());
JOptionPane.showMessageDialog(null,"File Saved Succefully");
System.exit(0);
}catch(IOException ioException)
{
System.out.println(ioException);
}
});
this.font.addActionListener((actionEvent)->{
String response=JOptionPane.showInputDialog(null,"Enter Font Size");
try
{
int fontSize=Integer.parseInt(response);
textArea.setFont(textArea.getFont().deriveFont(fontSize));
}catch(NumberFormatException nfe)
{
System.out.println(nfe.getMessage());
}
});
}
}
class MyNotepad
{
public static void main(String argv[])
{
Notepad notepad=new Notepad();
}
}