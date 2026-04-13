package ChatRemote;

import java.io.Serializable;
import java.util.Date;

public class Message implements Serializable {

    String idSender;
    String messageBody;
    Date SendDate;

    public Message(String idSender, String messageBody, Date sendDate) {
        this.idSender = idSender;
        this.messageBody = messageBody;
        this.SendDate = sendDate;

    }

    @Override
    public String toString() {
        return
                "idSender='" + idSender + '\'' +
                        ", messageBody='" + messageBody + '\'' +
                        ", SendDate=" + SendDate +'\n';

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

    public Date getSendDate() {
        return SendDate;
    }

    public void setSendDate(Date sendDate) {
        SendDate = sendDate;
    }
}