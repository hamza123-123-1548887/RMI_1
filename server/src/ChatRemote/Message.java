package ChatRemote;

import java.io.Serializable;
import java.util.Date;

public class Message implements Serializable {
    String idSender;
    String messageBody;
    Date SendId;

    public Message(String idSender, String messageBody, Date sendId) {

        this.idSender = idSender;
        this.messageBody = messageBody;
        SendId = sendId;
    }

    public String getIdSender() {
        return idSender;
    }

    public void setIdSender(String idSender) {
        this.idSender = idSender;
    }

    public String getMessageBody() {
        return messageBody;
    }

    public void setMessageBody(String messageBody) {
        this.messageBody = messageBody;
    }

    public Date getSendId() {
        return SendId;
    }

    public void setSendId(Date sendId) {
        SendId = sendId;
    }

    @Override
    public String toString() {
        return "Message{" +
                "idSender='" + idSender + '\'' +
                ", messageBody='" + messageBody + '\'' +
                ", SendId=" + SendId +
                '}';
    }
}
