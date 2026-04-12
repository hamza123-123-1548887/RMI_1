package ChatRemote;

import java.awt.*;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface ChatRemote extends Remote {
    public void  setMessage(Message  m) throws RemoteException;
    public ArrayList<Message> getAllMessage() throws RemoteException;


}

