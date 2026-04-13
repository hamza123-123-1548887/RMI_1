import ChatRemote.ChatRemote;
import ChatRemote.Message;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Date;

public class Client extends JFrame {
    JButton send;
    JTextArea ta;
    JTextField tf;
    String idS, idR;
    ChatRemote r = null;
    JSplitPane js;
    JList jl;
    volatile DefaultListModel model;


    public Client() {
        String url = "rmi://localhost:9003/chat";
        try {
            r = (ChatRemote) Naming.lookup(url);
        } catch (NotBoundException | RemoteException | MalformedURLException e) {
            throw new RuntimeException(e);
        }

        idS = JOptionPane.showInputDialog("Saisir votre id");
        try {
            r.setConnecterUser(idS);
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(new Dimension(600, 300));
        this.setTitle("Chat - " + idS);
        JPanel rp = new JPanel(new BorderLayout());
        JPanel rp1 = new JPanel(new BorderLayout());


        ta = new JTextArea();
        ta.setEditable(false);
        model = new DefaultListModel<>();
        jl = new JList<>();
        jl.setModel(model);

        jl.setPreferredSize(new Dimension(150, 200));

        tf = new JTextField();
        send = new JButton("Send");
        rp1.add(tf, BorderLayout.CENTER);
        rp1.add(send, BorderLayout.EAST);
        rp.add(new JScrollPane(ta), BorderLayout.CENTER);
        rp.add(rp1, BorderLayout.SOUTH);


        send.addActionListener(new ActionListener() {
                                   @Override
                                   public void actionPerformed(ActionEvent e) {

                                       try {
                                           String newMess = tf.getText();
                                           if (!newMess.isEmpty()) {
                                               r.setMessage(new Message(idS, newMess, new Date()));
                                           }
                                       } catch (RemoteException ex) {
                                           ex.printStackTrace();
                                       }
                                   }

                               }
        );
        jl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                super.mouseClicked(e);
                String ps;
                if (e.getClickCount() == 2) {
                    ps = jl.getSelectedValue().toString();
                    System.out.println(ps);
                    new Thread(() -> {
                        while (true) {
                            try {
                                ta.setText(r.getAllMessage(ps).toString());
                                Thread.sleep(100);
                            } catch (RemoteException | InterruptedException ex) {
                                ex.printStackTrace();
                            }
                        }
                    }).start();


                }

            }
        });
        new Thread(() -> {
            ArrayList<String> users = null;
            while (true) {

                try {
                    users = r.getConnecterUser();
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }

                model.clear();
                for (String user : users) {
                    model.addElement(user);
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }).start();


        js = new JSplitPane();
        js.setRightComponent(rp);
        js.setLeftComponent(jl);
        this.add(js);
        this.setVisible(true);

    }

    public static void main(String[] args) {
        new Client();
    }
}