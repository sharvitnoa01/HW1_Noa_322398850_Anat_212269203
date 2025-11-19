
public class File {
	private String fileName;
	private String fileType;
	
	public String getFileName()
	{
		return fileName;
	}
	public void setFileName(String fileName)
	{
		if(fileName==null||fileName.trim().isEmpty())
			throw new IllegalArgumentException("fileName cannot be null or empty");
		this.fileName=fileName;
	}
	public String getFileType()
	{
		return fileType;
	}
	public void setFileType(String fileType)
	{
		if(fileType==null||fileType.trim().isEmpty())
			throw new IllegalArgumentException("fileType cannot be null or empty");
		this.fileType=fileType;
	}
	public File(String fileName,String fileType)
	{
		setFileName(fileName);
		setFileType(fileType);
	}
	
	@Override
	public String toString()
	{
		return "file Name " + fileName + " file type " + fileType;
	}

}
