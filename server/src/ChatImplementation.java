import ChatRemote.ChatRemote;
import ChatRemote.Message;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class ChatImplementation extends UnicastRemoteObject implements ChatRemote {
    ArrayList<Message> litsmesage=new ArrayList<>();

    protected ChatImplementation() throws RemoteException {
    }

    @Override
    public void setMessage(Message msg) throws RemoteException {
        this.litsmesage.add(msg);

    }

    @Override
    public ArrayList<Message> getAllMessage() throws RemoteException {
        return this.litsmesage;

    }
}
