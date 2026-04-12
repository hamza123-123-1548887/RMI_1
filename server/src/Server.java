import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        System.out.println("Start Server");
        try {
            LocateRegistry.createRegistry(9003);//???

        String url="rmi://localhost:9003/chat";
        ChatImplementation chatImp=new ChatImplementation();
        Naming.rebind(url,chatImp);

    } catch (RemoteException e) {
        throw new RuntimeException(e);
    } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
