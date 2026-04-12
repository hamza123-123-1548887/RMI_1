import ChatRemote.ChatRemote;
import ChatRemote.Message;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class ChatImplementation extends UnicastRemoteObject implements ChatRemote {
    ArrayList<Message> litsmesage=new ArrayList<>();
    ArrayList<String> idUser=new ArrayList<>();

    protected ChatImplementation() throws RemoteException {
    }

    @Override
    public void setMessage(Message msg) throws RemoteException {
        this.litsmesage.add(msg);

    }

    @Override
    public ArrayList<Message> getAllMessage(String id) throws RemoteException {
        ArrayList<Message>idrMessage=new ArrayList<>();
        for(Message msg :litsmesage){
            if(msg.getIdReciver().equals(id))
                idrMessage.add(msg);

        }
        return idrMessage;

    }

    @Override
    public void setConnecterUser(String ids) throws RemoteException {
        this.idUser.add(ids);

    }

    @Override
    public ArrayList<String> getConnecterUser() throws RemoteException {
        return this.idUser;
    }
}
