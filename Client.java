package chatting;

//JFrame swing package ke andr aata hai
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.*;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.*;
import java.net.*;
import java.io.*;

public class Client implements ActionListener {

    JTextField text ;
    static JPanel a1 ;
    static Box vertical = Box.createVerticalBox();
     static JFrame f = new JFrame();
    static DataOutputStream dout;
    // constructor taaki jaise hi class run krarein tabhi
    // frame dhikna shuru ho jaaye
    Client() {

        f.setLayout(null);

        JPanel p1 = new JPanel();
        p1.setBackground(Color.PINK);
        // jb set layout null th hme hrr chiz ko specifically btana pdtha hai ki konsi
        // chiz kh hogi
        p1.setBounds(0, 0, 450, 70);
        p1.setLayout(null);
        // add function ka use krke aap kisi bhi component ko frame ke upr set kr skte
        // ho
        f.add(p1);

        // image hme file directory ke andr se chahiye toh classloader ke andr static
        // methid hota hai jisme hme address pass krna hota hai image ka
        ImageIcon i1 = new ImageIcon(getClass().getResource("/icons/3.png"));
        Image i2 = i1.getImage().getScaledInstance(25, 25, Image.SCALE_DEFAULT);
        // wapis se image icon ka object banan pdega
        ImageIcon i3 = new ImageIcon(i2);
        // image ko frame pr set krne ke liye ek aur class ka object bana padhta hai
        JLabel back = new JLabel(i3);
        back.setBounds(5, 20, 25, 25);
        // image ko hme panel ke upr add krna hia toh
        p1.add(back);
        back.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent ae) {
                System.exit(0);
            }

        });

        ImageIcon i4 = new ImageIcon(getClass().getResource("/icons/2.png"));
        Image i5 = i4.getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel profile = new JLabel(i6);
        profile.setBounds(40, 10, 50, 50);
        p1.add(profile);

        ImageIcon i7 = new ImageIcon(getClass().getResource("/icons/video.png"));
        Image i8 = i7.getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel video = new JLabel(i9);
        video.setBounds(300, 20, 30, 30);
        p1.add(video);

        ImageIcon i10 = new ImageIcon(getClass().getResource("/icons/phone.png"));
        Image i11 = i10.getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        ImageIcon i12 = new ImageIcon(i11);
        JLabel phone = new JLabel(i12);
        phone.setBounds(360, 20, 30, 30);
        p1.add(phone);

        ImageIcon i13 = new ImageIcon(getClass().getResource("/icons/3icon.png"));
        Image i14 = i13.getImage().getScaledInstance(10, 25, Image.SCALE_DEFAULT);
        ImageIcon i15 = new ImageIcon(i14);
        JLabel morevert = new JLabel(i15);
        morevert.setBounds(420, 20, 10, 25);
        p1.add(morevert);

        JLabel name = new JLabel("Nandini");
        name.setBounds(110, 15, 100, 18);
        name.setForeground(Color.white);
        name.setFont(new Font("SAN_SERIF", Font.BOLD, 18));
        p1.add(name);

        JLabel status = new JLabel("Active Now");
        status.setBounds(110, 35, 100, 18);
        status.setForeground(Color.white);
        status.setFont(new Font("SAN_SERIF", Font.BOLD, 14));
        p1.add(status);

        a1 = new JPanel();
        a1.setBounds(5, 75, 440, 570);
        f.add(a1);

        text = new JTextField();
        text.setBounds(5, 655, 310, 40);
        text.setFont(new Font("SAN_SERIF", Font.PLAIN, 16));
        f.add(text);

        JButton send = new JButton ("Send");
        send.setBackground(Color.PINK);
        send.setForeground (Color. WHITE);
        send.addActionListener(this);
        send.setFont (new Font ("SAN SERIF", Font. PLAIN, 16));
        f.add(send) ;
        send.setBounds (320, 655, 123, 40) ;

        // frame ke size ko set krne ke liye
        f.setSize(450, 700);

        // frame by default left top pr khulta hai kyunki wohi uska origin hota hai
        // but we can chance opening location
        f.setLocation(800, 50);

        // frame ka backgorund color change kr liye
        // ye aati awt package ke andr
        f.getContentPane().setBackground(Color.WHITE);
        // setVisible last mei likhna bcoz saare changes hone ke baad user
        // ko dhikana hota hai

        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        try {
            
            String out = text.getText();
            JPanel p2= formatLabel(out);
    
            a1.setLayout(new BorderLayout());
    
            JPanel right= new JPanel(new BorderLayout());
            right.add(p2,BorderLayout.LINE_END);//last mei laane ke liye text ko
            vertical.add(right);
            vertical.add(Box.createVerticalStrut(15));//do messsages ke bich ka distance/space
    
            a1.add(vertical, BorderLayout.PAGE_START); 
            dout.writeUTF(out);
            text.setText("");   // textbox clear
    
            f.repaint();
            f.invalidate();
            f.validate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static JPanel formatLabel(String out){
        //return type panel hia 
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel output = new JLabel("<html><p style = \"width : 150px\" > "+ out + "</p></html>");
        output.setFont(new Font("Tahoma",  Font.PLAIN,16));
        output.setBackground(new Color(230, 230, 250));
        output.setOpaque(true);
        output.setBorder(new EmptyBorder(15,15,15,50));

        panel.add(output);

        Calendar cal =  Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:MM");

        JLabel time = new JLabel();
        time.setText(sdf.format(cal.getTime()));
        panel.add(time);
        return panel;

    }
    public static void main(String[] args) {
        // Anonymous Object : Anonymous object ek temporary object hota hai jo
        // sirf ek baar use karne ke liye create kiya jata hai.
        new Client();

        try{
            //locahost , khn pr chl rha hai
            Socket s = new Socket("127.0.0.1" , 6001);
            DataInputStream din = new DataInputStream(s.getInputStream());
            dout = new DataOutputStream(s.getOutputStream());
            while (true) {
                a1.setLayout(new BorderLayout());
                    // client ne jo msg bheja wo iske andr hai
                    String msg = din.readUTF();
                    JPanel panel = formatLabel(msg);

                    JPanel left = new JPanel(new BorderLayout());
                    left.add(panel, BorderLayout.LINE_START);
                    vertical.add(left);

                    vertical.add(Box.createVerticalStrut(15));
                    a1.add(vertical , BorderLayout.PAGE_START);
                    // to refersh the frame
                    f.validate();
                }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
