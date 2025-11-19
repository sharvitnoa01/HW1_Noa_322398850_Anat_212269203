import java.util.Scanner;
import java.util.*;
public abstract class Message {
	protected String sender;
	protected String content;
	protected Date sendDate;
	protected boolean isRead;
	public abstract String generatePreview();

	
	public boolean getIsRead()
	{
		return isRead;
	}
	public void setIsRead(boolean isRead)
	{
		this.isRead=isRead;
	}
	
	public String getSender()
	{
		return sender;
	}
	public String getContent()
	{
		return content;
	}
	public Date getSendDate()
	{
		return sendDate;
	}
	public void setSender(String sender)
	{
		if(sender==null||sender.trim().isEmpty())
			throw new IllegalArgumentException("name cannot be null or empty");
		this.sender=sender;
	}
	public void setContent(String content)
	{
		if(content==null||content.trim().isEmpty())
			throw new IllegalArgumentException("content cannot be null or empty");
		this.content=content;
	}
	public Message(String sender, String content,Date sendDate)
	{
		setSender(sender);
		setContent(content);
		this.sendDate=sendDate;
		setIsRead(false);
	}
	public Message(String sender, String content )
	{
		this.sendDate=new Date();
		setSender(sender);
		setContent(content);
		setIsRead(false);

	}
	
	
	@Override
	public String toString()
	{
		return"sender: " + sender+ ", content: "+ content+", Date: "+sendDate+ "the message is read: "+getIsRead();
	}
	public boolean find(ArrayList<String> words)
	{
		for(String word:words)
		{
			if(content.toLowerCase().contains(word.toLowerCase()))
				return true;
		}
		return false;
	}
	
	public void readMessage()
	{
		Scanner s=new Scanner(System.in);
		if(isRead)
		{
			System.out.println("The Message Is Already Seen");
		}
		else
		{
			System.out.println("You didn't read the Meassage- do you want to see it? yes-1 no-0");
			int show=s.nextInt();
			while(show!=1 && show!=0)
			{
				System.out.println("yes-1 no-0");
				show=s.nextInt();
			}
			if(show==1) 
			{
				System.out.println(getContent());
				setIsRead(true);
			}
			else
				System.out.println("OKAY:) DONT FORGET TO READ IT LATER");
		}
		
	}
	
}
