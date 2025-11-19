import java.util.*;
public class EmailMessage extends Message implements IDigital {
	private String subject;
	private ArrayList<File> attachments;
	
	public String getSubject()
	{
		return subject;
	}
	
	public ArrayList<File> getAttachments() 
	{
	    return attachments;
	}

	public void setAttachments(ArrayList<File> attachments)
	{
	    this.attachments = attachments;
	}
	    
	
	public void setSubject(String subject)
	{
		if(subject==null||subject.trim().isEmpty())
			throw new IllegalArgumentException("subject cannot be null or empty");
		this.subject=subject;
	}
	
	public EmailMessage(String sender,String content,Date sendDate,String subject, ArrayList<File>attachments)
	{
		super(sender,content,sendDate);
		setSubject(subject);
		setAttachments(attachments);
	}
	public EmailMessage(String sender,String content,String subject)
	{
		super(sender,content);
		setSubject(subject);
		setAttachments(new ArrayList<File>());
	}
	@Override
	public String toString()
	{
		StringBuilder str=new StringBuilder();
		for(File file :attachments)
		{
			str.append("file name: "+file.getFileName()+" , file type: "+file.getFileType());
		}
		
		return super.toString()+" subject "+getSubject()+ " , "+str;
	}
	public String printCommunicationMethod()
	{
		return "Sent via Email Server";
	}
	@Override
	public String generatePreview()
	{
		return"[Email] Subject "+getSubject()+" |From "+getSender();
	}
	public void addAttachment(File file)
	{
		attachments.add(file);
	}
	
	public void removeAttachment(File file)throws AttachmentException
	{
		boolean removed = attachments.removeIf(att -> att.equals(file));
		if(!removed) throw new AttachmentException("Attachment not found");
	}
	

}
