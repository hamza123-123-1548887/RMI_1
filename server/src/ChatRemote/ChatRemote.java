package ChatRemote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface ChatRemote extends Remote {
    public void  setMessage(Message  m) throws RemoteException;
    public ArrayList<Message> getAllMessage(String idr) throws RemoteException;
    public void setConnecterUser(String ids)throws RemoteException;
    public ArrayList<String> getConnecterUser()throws RemoteException;


}
