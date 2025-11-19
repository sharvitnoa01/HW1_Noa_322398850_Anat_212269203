import java.util.*;
public class PhoneMessage extends Message implements IDigital  {
	private String phoneNumber;
	private App app;
	
	public String getPhoneNumber()
	{
		return phoneNumber;
	}
	public App getApp()
	{
		return app;
	}
	public void setPhoneNumber(String phoneNumber)throws PhoneException
	{
		boolean valid=true;;
		for(int i=0;i<phoneNumber.length();i++)
		{
			if(phoneNumber.charAt(i)<'0'||phoneNumber.charAt(i)>'9')
				valid=false;
		}
		if(phoneNumber.length()!=10||!valid)
			throw new PhoneException("PHONE NUMBER HAS TO BE 10 NUMBERS!");
		this.phoneNumber=phoneNumber;
	}
	public PhoneMessage(String sender,String content,Date sendDate,String phoneNumber,App app)throws PhoneException
	{
		super(sender,content,sendDate);
		setPhoneNumber(phoneNumber);
		this.app=app;
	}
	public PhoneMessage(String sender,String content,String phoneNumber)throws PhoneException
	{
		super(sender,content);
		setPhoneNumber(phoneNumber);
		this.app=App.WHATSAPP;
	}
	@Override
	public String toString()
	{
		return super.toString()+ " phone number: "+getPhoneNumber()+" ,App: "+getApp();
	}
	@Override
	public String generatePreview()
	{
		return "[Phone Message] from app: "+getApp();
	}
	public String printCommunicationMethod()
	{
		return "Sent via PHONE from app: "+getApp();
	}
}
