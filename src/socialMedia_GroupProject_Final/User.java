package socialMedia_GroupProject_Final;

import java.util.Set;
import java.util.HashSet;
import java.util.Set;
import java.util.HashSet;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Random;

public class User{
//create the variable
	private int userID;
	private String displayName;
	private String username; 
	private String workplace;
	private String hometown;
	private Set <User> friendList = new HashSet<User>();
	private Set <User> otherUsers = new HashSet<User>();
    private Set<User> saveLoadSet = new HashSet<User>();
	private Queue<User> saveQueue = new LinkedList<User>();
	private Set<User> userSet = new HashSet<User>();
	
	/**
	 * base constructor for a user
	 */
	public User(){
		userID = 0;
		displayName = "";
		username = "";
		workplace = "";
		hometown = "";
	} 
	
	/**
	 * constructor for new user with all values added
	 * 
	 * @param tempID, ID to set
	 * @param tempName, Name to set
	 * @param tempUsername, Username to set
	 * @param tempWork, Workplace to set
	 * @param tempHome, Hometown to set
	 */
	public User(int tempID, String tempName, String tempUsername, String tempWork, String tempHome){
		userID = tempID;
		displayName = tempName;
		username = tempUsername;
		workplace = tempWork;
		hometown = tempHome;
	}
	
	/**
	 * Method to set up a empty initialised user.
	 * 
	 * @param tempID - the ID to set the new user to
	 * @param tempName - the name to set the new user to
	 * @param tempUsername - the username to set the new user to
	 * @param tempWork - the workplace to set the new user to
	 * @param tempHome - the hometown to set the new user to
	 */
	public void setupUser(int tempID, String tempName, String tempUsername, String tempWork, String tempHome){
		userID = tempID;
		displayName = tempName;
		username = tempUsername;
		workplace = tempWork;
		hometown = tempHome;
	}
	
	//GET/SET METHODS
	
	/**
	 * Method to set a new ID
	 * 
	 * @param newID, the new ID to set
	 */
    public void setID(int newID){ 
		userID = newID;
	}
    
    /**
     * Method to get the ID
     * 
     * @return userID, the ID stored
     */
    public int getID(){
       return userID;
    }
    
    /**
     * Method to set a new display name 
     * 
     * @param newDisplayName, the new display name to set
     */
    public void setdisplayName(String newDisplayName){
       displayName = newDisplayName;
    }
    
    /**
     * Method to get the display name
     * 
     * @return displayName, the current stored display name
     */
    public String getDisplayName(){
       return displayName;
    }
    
    /**
     * Method to set a new username
     * 
     * @param newUsername, the new username to set
     */
    public void setUsername(String newUsername){
       username = newUsername;
    }
    
    /**
     * Method to get the username
     * 
     * @return username, the current stored username
     */
    public String getUsername(){
       return username;
    }
    
    /**
     * Method to set a new Workplace
     * 
     * @param newWork, the new workplace to set 
     */
    public void setWorkplace(String newWork){
        workplace = newWork;
    }
    
    /**
     * Method to get the current workplace
     * 
     * @return workplace, the stored workplace
     */
    public String getWorkplace(){
        return workplace;
    }
    
    /**
     * Method to set a new hometown
     * 
     * @param newHome, the new hometown to set
     */
    public void setHometown(String newHome){
        hometown = newHome;
    }
    
    /**
     * Method to get the current hometown
     * 
     * @return hometown, the current hometown 
     */
    public String getHometown() {
        return hometown;
    }
    
    //METHODS AFFECTING THE CURRENT MAIN USER   
    
    /**
	 * Method to display the user
	 */
	public void displayUser()
    {
		System.out.println("Name: " + getDisplayName());
        System.out.println("Username: " + getUsername());
        System.out.println("Workplace: " + getWorkplace());
        System.out.println("Hometown: " + getHometown());
    }
    
    /**
     * Method to allow the user to edit their profile
     * 
     * @param mod, the thing specified they wish to change (should be 1, 2, 3 or 4)
     */
    public void editUser(int mod)
	{
		Scanner s = new Scanner(System.in);
		switch(mod){
			case 1:
				//to change username
				System.out.println("Enter new username: ");
				String userNewUsername = "";
				userNewUsername = s.nextLine();
				setUsername(userNewUsername);
				break;
			case 2:
				//to change the display name
				System.out.println("Enter new display name: ");
				String userNewName = "";
				userNewName = s.nextLine();
				setdisplayName(userNewName);
				break;
			case 3:
				//to change the workplace
				System.out.println("Enter new workplace: ");
				String userNewWork = "";
				userNewWork = s.nextLine();
				setWorkplace(userNewWork);
				break;
			case 4:
				//to change the hometown
				System.out.println("Enter new hometown: ");
				String userNewHome = "";
				userNewHome = s.nextLine();
				setHometown(userNewHome);
				break;
		}
	}
    
    
    //METHODS AFFECTING MAINLY THE FRIEND LIST
    /**
     * Method to set an entire list
     * 
     * @param newFriendList
     */
    public void setFriendList(Set <User> newFriendList){
        friendList = newFriendList;
    }
    
    /**
     * Method to clear the list
     */
    public void clear() {
    	friendList.clear();
    }
    
    /**
     * Override toString, this is used in the display function working correct
     * 
     * @return, a string for the outputs to ensure they are formatted correctly when displaying the friendList
     */
    public String toString() {
    	return "Friends name: "+displayName+"    Friends username: "+username+"";
    }
    
    /**
     * Method to display the entire set
     * 
     */
    public void displayFriends() {
    	//run through the entire list, displaying each users name and username
		for (User user : friendList){
			System.out.print(user+"\n");
		}
	}
    
    /**
     * Method to add one item to the friend set
     * 
     * @returns true/false on if the new friend was added correctly or not
     */
    public boolean addFriend(User addedF){
    	if (!checkUser(addedF.getUsername())) {
    		otherUsers.add(addedF);
    		return friendList.add(addedF);  
    	}
    	//return false if failed add
    	return false;
    }
    
    /**
     * Method to remove one item from the friend set
     * 
     * @returns true/false on if the friend was removed correctly or not.
     */
    public boolean removeFriend(String removedF) {
    	//run through all the users in the friendlist to find the one to remove and delete them.
    	for (User user: friendList) {
    		if (user.getUsername().equals(removedF)) {
    			if (checkUser(user.getUsername())){
    				return friendList.remove(user);
    			}
    		}
	    }
    	//return false if failed removal
    	return false;
    }
    
    /**
     * Method to filter by workplace and display matching users
     * 
     * @param, aimPlace - the variable to find matches of
     */
    public void filterWorkplace(String aimPlace) {
    	//run through the set to filter
    	for (User user: friendList) {
    		//check if hometown of current place in set = the aim
			if (user.getWorkplace().equals(aimPlace)) {
				user.displayUser();
			}
		}
    }
    
    /**
     * Method to filter by hometowm and display matching users
     * 
     * @param, aimTown - the variable to find matches of
     */
    public void filterHometown(String aimTown) {
    	//run through the set to filter
    	for (User user: friendList) {
			//check if hometown of current place in set = the aim
			if (user.getHometown().equals(aimTown)) {
				user.displayUser();
			}
		}
    }
    
    /**
     * Method to compare two friends in the set, comparing with a given name
     * 
     * @param name1, the name of the user to compare to - this is their username
     * @return, a string value representative of the output found
     */
    public String compareName(String name1) {
    	//initialise values
    	boolean friendFound = false;
    	boolean workplaceFound = false;
    	boolean hometownFound = false;
 
    	//run through the set until a name match is found for the entered friend
    	for (User user: friendList) {
    		if (user.getUsername().equals(name1)) {
    			//set found to true
    			friendFound = true;
    			//compare their values to the main user to find what matches/doesnt match
    			if ((user.getWorkplace().equals(workplace)) && (user.getHometown().equals(hometown))) {
    				workplaceFound = true;
    				hometownFound = true;
    			}else if (user.getWorkplace().equals(workplace)){
    				workplaceFound = true;
    			}else if (user.getHometown().equals(hometown)) {
    				hometownFound = true;
    			}
    			break;
    		}
    	}
    	
		//return values
		if (workplaceFound && hometownFound) {
			return "work&home";
    	}else if (workplaceFound) {
    		return "work";
    	}else if (hometownFound) {
    		return "home";
    	}else if (!friendFound) {
    		return "noFriend";
    	}else {
    		return "nothing";
    	}
	}
    
    /**
     * Method to compare a user with users in the otherUsers set
     * 
     * @param name1, the name of the user to compare with
     * @param s, the user given to compare with the main user
     * @return, a string value representative of the output found
     */
    public void compareFriendData(String usernameF, Set<User> otherU, User currentU) {
    	//initialise values
    	boolean userFound = false;
    	boolean workplaceFound = false;
    	boolean hometownFound = false;
    	
    	//run through the set until a name match is found for the entered friend
    	for(User u: otherU) {
    		if (u.getUsername().equals(usernameF)) {
    			//set found to true
    			userFound = true;
    			//compare their values to the main user to find what matches/doesnt match
    			if ((u.getWorkplace().equals(currentU.getWorkplace())) && (u.getHometown().equals(currentU.getHometown()))) {
    				workplaceFound = true;
    				hometownFound = true;
    			}else if (u.getWorkplace().equals(currentU.getWorkplace())){
    				workplaceFound = true;
    			}else if (u.getHometown().equals(currentU.getHometown())) {
    				hometownFound = true;
    			}
    			break;
    		}
    	}
    	
    	//print results
    	if (workplaceFound && hometownFound) {
    		System.out.println("You work in the same company AND live in the same town! Both users work at: "+workplace+", Both users live in: "+hometown);
    	}
        else if (workplaceFound) {
    		System.out.println("You work in the same company! Both users work at: "+workplace);
    	}
        else if (hometownFound) {
    		System.out.println("You live in the same town! Both users live in: "+hometown);
    	}
        else if (!userFound) {
    		System.out.println("The user does not exist.");
    	}
        else {
    		System.out.println("While you could still be friends, both users have nothing in common.");
    	}
    }
    
    /**
     * Method to recommend friends based on their workplaces/hometown
     */
    public void recommendFriends()
    {    
    	//initialise new sets of users for this method
        Set<User> nFren = new HashSet<User>(friendList);
        Set<User> toRemove = new HashSet<User>();
        
      //add all users to new set sans the current user
        for(User n : otherUsers)
        {
            if(n.getID() != userID)
            {
                nFren.add(n);
            }
        }
        
       //find all people already present friendlist as they cannot be recommended as a new friend
        for(User m: friendList)
        {
            for(User l: nFren)
            {
                if(m.getID() == l.getID())
                {
                    toRemove.add(m);
                }
            }
        }
        nFren.removeAll(toRemove);
        //for all possible friends, print their usernames and why they may be a good match
        for(User b: nFren)
        {
        	System.out.print(b.getUsername()+": ");
        	b.compareFriendData(username, otherUsers, b);
        }
    } 

    
    /**
     * Method to check if a user exists in the friend list
     *
     *@param checkUsern, the username of the user we are checking the existence of
     *@return true/false - true if the user exists, false if the user doesn't exist
     */
    public boolean checkUser(String checkUsern) {
    	for (User user: friendList) {
    		if (user.getUsername().equals(checkUsern)) {
    			return true;
    		}
    	}
    	return false;
    }
    
    //ALL FOLLOWING METHODS INVOLVE THE OTHER USER SET
    /**
     * Method to print a given set, used mainly for the otherUsers set
     * 
     */
    public void printSetUser()
    {
        //to run through the set and display
    	for(User u: otherUsers)
        {
            System.out.println(u.getDisplayName());
            u.getData();
        }
    	System.out.println();
    }
    
    /**
     * Method to add a user to another users friend set
     * 
     * @param userF, the username of the friend to add
     * @return true/false on if the friend has been added or not
     */
    public boolean addExistingFriend(String userF) {
    	//call to class to add
    	return (addF(userF, otherUsers));
    	//return false if failed removal
    }
    
    /**
     * Method that works with addExistingFriend to go through the otherUsers set to find a user and add it as a friend to another user
     * 
     * @param userF, the username of the user to add as a friend
     * @param otherU, the otherUsers set
     * @return true/false, if the addition was a success or not 
     */
    public boolean addF(String userF, Set<User> otherU) {
    	//check if the user exists
    	if (!checkUser(userF)) {
    		for(User u: otherU) {
				if (u.getUsername().equals(userF)) {
					//add to friendlist
					return friendList.add(u);
				}
			}
    	}
    	return false;
    }
    
    /**
     * Method to get data to print out, used with the printSet method
     * 
     */
    public void getData() 
    {
        System.out.println(" ID: "+userID+" Name: "+displayName+" Username: "+username+" Workplace: "+workplace+" Hometown: "+hometown);
    }
    
    /**
     * Method used at very start to manually add a user to the main user set
     * @param u, the user to be added
     * @return false, to enure a user is not added this way again
     */
    public boolean addUser(User u) {
    	otherUsers.add(u);
    	return false;
    }
    
    
    /**
     * Method to remove a user from the User set
     * 
     * @param userToRemove
     * @return true/false, if the user was removed or not
     */
    public boolean removeUser(String userToRemove) {
    	//check if the user exists and remove if not
		for (User user : otherUsers) {
			if (user.getUsername().equals(userToRemove)) {
				friendList.remove(user);
				return otherUsers.remove(user); 
			}
		}
		return false; 
	} 
    
    /**
     * Methods used with the save method
     * @return
     */
    public Queue<User> getSaveQueue(){
    	return saveQueue;
    }
    
    public Set<User> getSaveLoadSet(){
    	return saveLoadSet;
    }
    
    /**
     * A method to set up the saving process. recursively adds all users in the friendList to a queue, ensuring they only appear once, then starts the save.
	 * 
	 * @param n - the current user being checked. - User
     */
    public void prepSaves(User n){
    	if(saveQueue.contains(n) || n == null) // 1
    	{
    		return;					
    	}
    	
    	else
    	{
    		saveQueue.add(n); //  2
    		
    		for(User x : n.friendList)	
    		{
    			prepSaves(x);	// 3 (recursion)
    					// 4
    		}
    		save();	
    	}
    	
    }
    
    /**
     * A method to begin the saving process. each user gets their own file named after their username, holding their own data. 
	 *
	 * @exception - IOException - in case something bugs during the saving process - prints an error message
     */
    public void save() 
    {
    	FileOutputStream outputStream = null;
    	PrintWriter printWriter = null;
    	
    	try
    	{
			for(User n : saveQueue)
			{
				outputStream = new FileOutputStream(n.getUsername()+".txt");
				printWriter = new PrintWriter(outputStream);
				printWriter.println("id:" + n.userID);
				printWriter.println("display:" + n.displayName);
				printWriter.println("user:" + n.username);
				printWriter.println("work:" + n.workplace);
				printWriter.println("home:" + n.hometown);
				for(User x : n.friendList)
				{
					printWriter.println("Friend:" + x.username);
				}
				printWriter.flush();
				
			}
    	}
    	
    	catch(IOException e)
    	{
    		System.out.println("Error found");
    	}
    	
    	finally
    	{
    		if (printWriter != null)
    		{
    			printWriter.close();
    		}
    	}
    }
    
    /**
     * a method to load in a user from their file. reads each line, and splits 
     * the data using : as a delimiter. checks to see what the keyword is and appropriately sets the data, or  in case of a friend, makes a new user object and recursively adds their data too.
	 * 
	 * @param - personName - the name of the user who's data is being saved - String
	 * @param - p - a variable to only allow one iteration of recursion, set to false afterwards - boolean
	 * @exception FileNotFoundException - if no file is found - prints error message saying no file found
	 * @exception IOException - if anything bugs while loading in - prints error message
     */
    public void load(String personName, boolean p){
    	FileReader fileReader = null;
		BufferedReader bufferedReader = null;
		String nextLine;
		String[] dataLine;
		
    	try{
    		friendList.clear();
			fileReader = new FileReader(personName + ".txt");
			bufferedReader = new BufferedReader(fileReader);
			nextLine = bufferedReader.readLine();
			dataLine = nextLine.split(":");
			while(nextLine != null){
				dataLine = nextLine.split(":");
				switch(dataLine[0]){
					case "id":
						userID = Integer.parseInt(dataLine[1]);
						break;
						
					case "display":
						displayName = dataLine[1];
						break;
						
					case "user":
						username = dataLine[1];
						break;
						
					case "work":
						workplace = dataLine[1];
						break;
						
					case "home":
						hometown = dataLine[1];
						break;
					
					case "Friend":
						User fren = new User();
						fren.load(dataLine[1], false);
							friendList.add(fren);
						
						break;	
					default:
				}
				nextLine = bufferedReader.readLine();
			}	
    	}
    	catch (FileNotFoundException e){
			System.out.println("An Error has occured: file not found");
		}
		catch (IOException e){
            System.out.println("Sorry, there has been a problem opening or reading from the file");
        }
		finally{
			if (bufferedReader != null){
				try {
					bufferedReader.close();
				}
	            catch (IOException e){
	            	System.out.println("An Error has Occured: problem closing file");
	            }
			}
		}
    }    
}
