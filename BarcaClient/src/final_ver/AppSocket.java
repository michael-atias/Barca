package final_ver;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketAddress;

public class AppSocket 
{
    private Socket socket;
    private ObjectOutputStream os;
    private ObjectInputStream is;
    private Socket cmdSocket;
    private ObjectOutputStream cmdOs;
    private ObjectInputStream cmdIs;
    

    public AppSocket(Socket socket, Socket socket2)
    {
        this.socket = socket;
        this.cmdSocket = socket2;
        try {    
            os = new ObjectOutputStream(this.socket.getOutputStream());
            is = new ObjectInputStream(this.socket.getInputStream());
        } catch (IOException ex) 
        {
            System.out.println("IOException: Client.AppSocket.constructor() (first)!");
        }
        try {
            cmdOs = new ObjectOutputStream(this.cmdSocket.getOutputStream());
            cmdIs = new ObjectInputStream(this.cmdSocket.getInputStream());
        } catch (IOException ex) {
            System.out.println("IOException: Client.AppSocket.constructor() (second)!");
        }
    }
    
    //מחזירה את האייפי של המחשב שהתחבר
    public SocketAddress getRemoteAddress()
    {
        return socket.getRemoteSocketAddress();
    }
    
    //שליחת הודעה
    public void writeMessage(Message.Subjets subj)
    {
        writeMessage(new Message(subj));
    }
    
    //שליחת הודעה
    public void writeMessage(Message msg)
    {
        if(socket.isClosed())
                return;
        try {
            os.writeObject(msg);
            os.flush();
        } catch (IOException ex)
        {
        }
    }
    
    //האזנה לקבלת הודעות
    public Message readMessage()
    {
        Message msg = null;
        try 
        {
            msg = (Message)is.readObject();
        } catch (Exception ex) 
        {
        }
        return msg;
    }
    
    //האזנה לקבלת הודעת סגירה
    public Message readMessageCmd()
    {
        Message msg = null;
        try 
        {
            msg = (Message)cmdIs.readObject();
        } catch (Exception ex) 
        {
        }
        return msg;
    }
    
    //שליחת הודעת סגירה
    public void writeMessageCmd(Message msg)
    {
        try {
            cmdOs.writeObject(msg);
            cmdOs.flush();
        } catch (IOException ex)
        {
        }
    }
    
    //בודק אם הסוקט סגור
    public boolean isClosed()
    {
        return socket.isClosed();
    }
    
    //ניתוק מהשרת
    public void close()
    {
        try {
            socket.close();
            cmdSocket.close();
        } catch (IOException ex) 
        {
        }
    }
}