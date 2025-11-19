import java.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
        ArrayList<Message> messages = new ArrayList<Message>();

		try {
            messages.add(new BoardMessage("Ruppin", "you have homework", new Date(), Priority_Type.URGENT));
            messages.add(new BoardMessage("Ruppin", "you got 100 in java", new Date(), Priority_Type.SPAM));

            ArrayList<File> attachments1 = new ArrayList<File>();
            attachments1.add(new File("Java_Homework", "pdf"));
            attachments1.add(new File("Algorithms_Homework", "pdf"));

            ArrayList<File> attachments2 = new ArrayList<File>();
            attachments2.add(new File("Java_Lecture3", "ppt"));

            messages.add(new EmailMessage("student1", "homework for tommorow", new Date(), "school", attachments1));
            messages.add(new EmailMessage("student2", "java Lecture", new Date(), "school", attachments2));
            messages.add(new PhoneMessage("Anat", "hi , do you want to eat ice cream?", new Date(), "0528973882", App.INSTEGRAM));
            messages.add(new PhoneMessage("Noa", "yes , lets go now", new Date(), "0500000000", App.INSTEGRAM));

        } catch (PhoneException pe) {
            System.out.println("Phone Exception: " + pe.getMessage());
        } catch (IllegalArgumentException ie) {
            System.out.println("Illegal Argument: " + ie.getMessage());
        }

        String menu = "\nMENU: Choose an option:)\n1.ADD MESSAGE\n2.DELETE MESSAGE\n3.PRINT ALL MESSAGES\n4.HOW MUCH MESSAGE WITH YOUR WORDS\n5.PRINT DIGITAL MESSAGES ONLY\n6.SHOW NUMBER OF UNREADEN MESSAGES\n7.EXIT";
        Scanner s = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println(menu);
            try {
                choice = s.nextInt();
                if (choice < 1 || choice > 7) {
                    System.out.println("CHOOSE AN OPTION FROM THE MENU:\n");
                    continue;
                }
                if (choice == 7) {
                    System.out.println("BYEEEEEEE:)))))");
                    break;
                }

                switch (choice) {
                    case 1: {
                    	messages.add(createMessage());
                        break;
                    }
                    case 2:
                    	if(messages.isEmpty()) {

                			System.out.println("No messages to delete");

                			break;

                		}

                		System.out.println("choose index message to delete");

                		for (int i = 0; i < messages.size();i++) 

                			System.out.println(i + ": " + messages.get(i).generatePreview());

                		

                		System.out.println("put the index:");				

                		int indexToDelete = s.nextInt();

                		s.nextLine();

                		

                		if(indexToDelete < 0 || indexToDelete >= messages.size()) {

                			System.out.println("invalid index");

                		}else {

                			messages.remove(indexToDelete);

                			System.out.println("The message was successfully deleted");

                		}
                    
                    
                        break;
                    case 3:
                    	if(messages.isEmpty())
                    	{
                    		System.out.println("there are no messages");
                    		break;
                    	}
                    	System.out.println("THIS ARE ALL YOUR MESSAGES:");
                    	for(int i=0;i<messages.size();i++) {
                    		
                    			System.out.println(i + ": "+ messages.get(i)); 
          	
                    	}
                        break;
                    case 4:
                    	System.out.println("FIND HOW MANY MESSAGES HAVE THESE WORDS:");
                    	s.nextLine();
                    	System.out.println("Please enter the words you want, one per line. Press ENTER on empty line to finish.");

                    	ArrayList<String> words = new ArrayList<>();
                    	String input = s.nextLine().trim();

                    	while (!input.equals("")) {
                    	    words.add(input);
                    	    input = s.nextLine().trim();
                    	}

                    	int count = 0;
                    	for (int i = 0; i < messages.size(); i++) {
                    	    if (messages.get(i).find(words)) {
                    	        count++;
                    	    }
                    	}

                    	System.out.println("THE NUMBER OF MESSAGES THAT HAVE THESE WORDS IS: " + count);
                    	break;
                    case 5:
                    	System.out.println("Digital messages only:");
        				for(Message m : messages) {
        					if(m instanceof IDigital) {
        						IDigital digital = (IDigital) m;
        						System.out.println(m.generatePreview() + " | " + digital.printCommunicationMethod());
        					}
        				}
        				break;

                    case 6:
                    	int counter=0;
                    	for(int i=0;i<messages.size();i++)
                    	{
                    		if(!messages.get(i).getIsRead())
                    			counter++;
                    	}
                    	System.out.println("YOU HAVE "+counter+ " UNREADEN MESSAGES");
                    	int number=0;
                    	while(number<1||number>messages.size())
                    	{
                    		System.out.println("Choose a message to read from 1 to "+messages.size());
                        	number=s.nextInt();
                    	}                   	
                    	messages.get(number-1).readMessage();
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 7.");
                s.next();
            }
            
        }
        s.close();
    }
    public static Message createMessage() {
        Scanner ss = new Scanner(System.in);
        int messageType = 0;

        while (true) {
            System.out.println("Choose a message to create: Board-Message-1, Email-Message-2, Phone-Message-3");
            try {
                messageType = ss.nextInt();
                ss.nextLine();
                if (messageType >= 1 && messageType <= 3) break;
                else System.out.println("YOU HAVE TO CHOOSE 1, 2, OR 3!");
            } catch (InputMismatchException e) {
                System.out.println("INVALID INPUT: please enter a number!");
                ss.nextLine();
            }
        }

        String name;
        String content;

        while (true) {
            System.out.println("Enter your NAME: ");
            name = ss.nextLine();
            if (name.isEmpty()) {
                System.out.println("Sender name cannot be empty!");
                continue;
            }
            break;
        }
        while (true) {
            System.out.println("Enter the CONTENT of your message: ");
            content = ss.nextLine();
            if(content.isEmpty()) {
                System.out.println("Message content cannot be empty!");
                continue;
            }
            break;
        }
        switch (messageType) {

            case 1:
                Priority_Type priorityType = null;
                while (true) {
                    try {
                        System.out.println("Enter the PRIORITY of your message: (URGENT, REGULAR, SPAM)");
                        String priority = ss.nextLine();
                        priorityType = Priority_Type.valueOf(priority.toUpperCase());
                        BoardMessage newBoard = new BoardMessage(name, content, new Date(), priorityType);
                        System.out.println("YOU CREATED A *BOARD MESSAGE* :)");
                        return newBoard;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid PRIORITY!");
                    }
                }

            case 2:
                String subject;
                while (true) {
                    try {
                        System.out.println("Enter the SUBJECT of your message: ");
                        subject = ss.nextLine();
                        EmailMessage newEmail = new EmailMessage(name, content, subject);
                        System.out.println("YOU CREATED A *EMAIL MESSAGE* :)");
                        return newEmail;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid SUBJECT! Cannot be empty.");
                    }
                }

            case 3:
                String phoneNumber;
                App app = null;                
                        while (true) {
                            try {
                                System.out.println("Enter the APP you want to use (WHATSAPP, INSTAGRAM, FACEBOOK):");
                                String appType = ss.nextLine();
                                app = App.valueOf(appType.toUpperCase());
                                break;
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid APP!");
                            }
                        }
                        while(true) {
                        	try {
                        		 System.out.println("Enter your PHONE NUMBER: ");
                                 phoneNumber = ss.nextLine();
                                 PhoneMessage newPhone = new PhoneMessage(name, content, new Date(), phoneNumber, app);
                                 System.out.println("YOU CREATED A *PHONE MESSAGE* :)");
                                 return newPhone;
                        	}catch (PhoneException e) {
                                System.out.println(e.getMessage() + " Try again");
                        }                        
                    }                    
        }
        ss.close();
        return null;
    }
} 
    

   
	
			