import java.util.*;

public class BoardMessage extends Message {

	private Priority_Type priority;
    
	
	public Priority_Type getPriority()
	{
		return priority;
	}
	public BoardMessage(String sender,String content,Date sendDate,Priority_Type priority)
	{
		super(sender,content,sendDate);
		this.priority=priority;
	}
	public BoardMessage(String sender,String content)
	{
		super(sender,content);
		this.priority=Priority_Type.REGULAR;
	}
	@Override
	public String toString()
	{
		return super.toString()+", Priority- Type "+priority;
	}
	@Override
	public String generatePreview()
	{
	    String content = getContent();
	    if (content.length() > 15) {
	        return "[Board] " + getSender() + ", " + content.substring(0, 15) + "...";
	    }
	    return "[Board] " + getSender() + ", " + content;
	}
	public boolean longOrShort()
	{
		if(getContent().length()>15)
			return true;
		return false;
	}
	
}
