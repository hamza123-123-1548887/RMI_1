package ChatRemote;

import java.io.Serializable;
import java.util.Date;

public class Message implements Serializable {
    String idReciver;
    String idSender;
    String messageBody;
    Date SendDate;

    public Message(String idSender, String messageBody, Date sendDate) {

        this.idSender = idSender;
        this.messageBody = messageBody;
        SendDate = sendDate;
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
        return SendDate;
    }

    public void setSendId(Date sendDate) {
        SendDate = sendDate;
    }
    public String getIdReciver() {
        return idReciver;
    }

    public void setIdReciver(String idReciver) {
        this.idReciver = idReciver;
    }

    @Override
    public String toString() {
        return "Message{" +
                "idSender='" + idSender + '\'' +
                ", messageBody='" + messageBody + '\'' +
                ", SendDate=" + SendDate +
                '}';
    }
}
