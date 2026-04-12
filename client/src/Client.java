

import ChatRemote.ChatRemote;
import ChatRemote.Message;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Date;


public class Client extends JFrame{
    JButton send;
    JTextArea ta;
    JTextField tf;
    String id;
    ChatRemote r = null;

    public Client(){
        String url = "rmi://localhost:9003/chat";
        try {
            r = (ChatRemote) Naming.lookup(url);
        } catch (NotBoundException | RemoteException e) {
            throw new RuntimeException(e);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        id=JOptionPane.showInputDialog("Saisir vote id");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(new Dimension(600,300));
        send=new JButton();
        send.setText("Send");
        send.setSize(new Dimension(20,30));
        this.add(send,BorderLayout.SOUTH);

        tf=new JTextField();
        tf.setSize(new Dimension(100,30));
        this.add(tf,BorderLayout.SOUTH);

        ta=new JTextArea();
        ta.setSize(new Dimension(550,300));
        this.add(ta,BorderLayout.CENTER);

        send.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                System.out.println();
                new Thread(new Runnable() {
                        @Override
                        public void run() {
                            while (true) {
                                String newMess = tf.getText();
                                Date sendingDate=new Date();
                                try {
                                    Message m=new Message(id,newMess,sendingDate);
                                    r.setMessage(m);
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }
                            }

                        }
                }).start();
                new Thread(new Runnable() {
                        @Override
                        public void run() {
                            while(true){
                                try {
                                    JScrollPane jp=new JScrollPane();

                                    ta.setText(r.getAllMessage().toString());
                                    jp.add(ta);
                                } catch (RemoteException e) {
                                    throw new RuntimeException(e);
                                }}
                        }
                }).start();
            }
        });
    }

    public static void main(String[] args) {
        Client c=new Client();
        c.setVisible(true);


    }
}
