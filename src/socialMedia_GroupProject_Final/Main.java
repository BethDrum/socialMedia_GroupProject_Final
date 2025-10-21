package socialMedia_GroupProject_Final;
import java.util.Set;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Main {
	SoundEffects soundEffect = new SoundEffects();
	
	/**
	* A method which will act as a 'go back' button after the user clicks something on the main menu, taking them to a different menu. 
	* Clicking this button leads the user back to the main menu.
	*
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - The soundEffects variable used to run sound effects.
	* @param main - An instance of main, used to return the user to the main menu when they click the 'go back' button.
	* @param f1 - Other userS.
	* @param u1 - The current user.
	*/
	public void goBack(JFrame frame, SoundEffects soundEffect, Main main, User f1, User u1){
		JButton goBack = new JButton("GO BACK?");
        goBack.setBounds(350, 400, 100, 25);
        goBack.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                frame.getContentPane().removeAll();
                frame.revalidate();
                frame.repaint();
                soundEffect.soundClip("buttonPress.wav");
                main.runMenu(frame, soundEffect, main, f1, u1);
            }  
        }); 
        frame.add(goBack);
	}

	/**
	* A method used to add friends to the current user account.
	*
	* @param u1 - The current user
	* @param f1 - Other users
	* @param soundEffect - Used to run sound effects.
	*/
	public void addFriend(User u1, User f1, SoundEffects soundEffect){
		try {
			if (u1 != null) {
				if (u1.addFriend(f1)) {
					System.out.println("Friend Added");
					soundEffect.soundClip("addFriend.wav");
				}else {
					throw new Exception("failedAdd");
				}
			}else {
				throw new Exception("noUser");
			}
		}catch (Exception e) {
			String message = e.getMessage();
			if (message.equals("failedAdd")) {
				System.out.println("Error adding the specified friend.");
			}else if (message.equals("noUser")) {
				System.out.println("Error as there has been no user created.");
			}
		}
	}

	/**
	* A method used to remove a friend from the current user account.
	*
	* @param u1 - The current user.
	* @param s - The Scanner variable used to take in the user's input.
	*/
	public void removeFriend(User u1, Scanner s){
		System.out.print("Enter the username of the friend you wish to remove: ");
	    String removeName = s.nextLine();
	    soundEffect.soundClip("buttonPress.wav");
	    try {
	        if (u1 != null) {
			    if (u1.removeFriend(removeName)) {
			    		soundEffect.soundClip("removeFriend.wav");
			    		System.out.println("Success removing friend");
			    }
				else {
			    	throw new Exception("failedRemove");
			    }
	        	}
				else {
			    	throw new Exception("noUser");
			    }
	        	}
				catch (Exception e) {
	        		String message = e.getMessage();
					if (message.equals("failedRemove")) {
						System.out.println("Error removing the specified friend.");
					}
					else if (message.equals("noUser")) {
						System.out.println("Error as there has been no user created.");
					}
	        	}
	}
	
	/**
    * A method that displays all of the current users friends.
	*
	* @param u1 - The current user.
	*/
	public void displayAllFriends(User u1){
		try {
			if (u1 != null) {
				u1.displayFriends();
			}else {
				throw new Exception();
			}
		}catch (Exception e) {
			System.out.println("There has been no user created so, no friends can be displayed");
		}
	}
	
	/**
    * A method that runs the 'user options' menu after the user clicks that option on the main menu.
	*
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - SoundEffects variable used to run sound effects.
	* @param lbl1 - The main header - 'app name' - on top of the page.
	* @param lbl2 - The subheading - 'slogan' - on top of the page.
	* @param main - An instance of main, used to run the goBack method.
	* @param f1 - Other users.
	* @param u1 - Current user.
	*/
	public void userOptions(JFrame frame, SoundEffects soundEffect, JLabel lbl1, JLabel lbl2, Main main, User f1, User u1){
		// resetting the page
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();

        // adding the title n subtitle back in for consistency
        frame.add(lbl1);
        frame.add(lbl2);

		Scanner s = new Scanner(System.in);
		
		JButton btn1 = new JButton("VIEW ALL USERS");
        btn1.setBounds(195, 110, 200, 50);
        btn1.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                u1.printSetUser();
            }  
        }); 
        frame.add(btn1);
        
		JButton btn2 = new JButton("DISPLAY YOUR PROFILE");
        btn2.setBounds(195, 170, 200, 50);
        btn2.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.println("Here is your profile:");
                u1.displayUser();
            }  
        }); 
        frame.add(btn2);

		JButton btn3 = new JButton("EDIT YOUR PROFILE");
        btn3.setBounds(405, 170, 200, 50);
        btn3.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.println("What would you like to modify?");
				System.out.println("1. USERNAME");
				System.out.println("2. DISPLAY NAME");
				System.out.println("3. WORKPLACE");
				System.out.println("4. HOMETOWN");

				int mod = 0;
					
				mod = (Integer.parseInt(s.nextLine()));
				u1.editUser(mod);
            }  
        }); 
        frame.add(btn3);

		JButton btn4 = new JButton("SWITCH USER");
        btn4.setBounds(405,110, 200, 50);
        btn4.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                u1.prepSaves(u1);
				System.out.println("Please enter username of user to become: ");
	        	String switchingUser = s.nextLine();
	        	u1.load(switchingUser, true);
	        	u1.displayUser();
	        	u1.displayFriends();
            }  
        }); 
        frame.add(btn4);
        
        JButton btn5 = new JButton("ADD NEW USER");
        btn5.setBounds(300, 230, 200, 50);
        btn5.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                
                Random rand = new Random();
            	try {
	            	int id = rand.nextInt(999999);
	            	System.out.println("Enter a username: ");
	            	String newUsername = s.nextLine();
	            	System.out.println("Enter a display name: ");
	            	String newDispName = s.nextLine();
	            	System.out.println("Enter a workplace: ");
	            	String newWorkplace = s.nextLine();
	            	System.out.println("Enter a hometown: ");
	            	String newHometown = s.nextLine();
	            	
	            	User u2 = new User();
	            	u2.setupUser(id, newUsername, newDispName, newWorkplace, newHometown);
	            	u1.addFriend(u2);
	            	u1.removeFriend(newUsername);
	            	System.out.print("The user has been added");
            	}catch (Exception e2) {
            		System.out.print("Error adding new user");
            	}
            }  
        }); 
        frame.add(btn5);

		main.goBack(frame, soundEffect, main, f1, u1);
	}

	/**
	* A method that runs the 'friend options' menu after the user clicks that option on the main menu.
	*
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - SoundEffects variable used to run sound effects.
	* @param lbl1 - The main header - 'app name' - on top of the page.
	* @param lbl2 - The subheading - 'slogan' - on top of the page.
	* @param main - An instance of main, used to run the goBack method.
	* @param f1 - Other users.
	* @param u1 - Current user.
	*/
	public void friendOptions(JFrame frame, SoundEffects soundEffect, JLabel lbl1, JLabel lbl2, Main main, User f1, User u1){
		// resetting the page
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();

        // adding the title n subtitle back in for consistency
        frame.add(lbl1);
        frame.add(lbl2);

		Scanner s = new Scanner(System.in);

		JButton btn1 = new JButton("ADD A FRIEND");
        btn1.setBounds(195, 110, 200, 50);
        btn1.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				//main.addExistingFriend(f1, u1, soundEffect, s);
                try {
        			if (u1 != null) {
        				//get username
        				System.out.println("Enter the username of the user you wish to be friends with: ");
        				String addFUser = s.nextLine();
        				
        				if (u1.addExistingFriend(addFUser)) {
        					System.out.println("Friend Added");
        					soundEffect.soundClip("addFriend.wav");
        				}else {
        					throw new Exception("failedAdd");
        				}
        			}
        		}catch (Exception ex) {
        			System.out.println("Error adding the specified friend.");
        		}
            }  
        }); 
        frame.add(btn1);

		JButton btn2 = new JButton("REMOVE A FRIEND");
        btn2.setBounds(405, 110, 200, 50);
        btn2.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				main.removeFriend(u1, s);
            }  
        }); 
        frame.add(btn2);

		JButton btn3 = new JButton("VIEW YOUR FRIENDS");
        btn3.setBounds(195, 170, 200, 50);
        btn3.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				main.displayAllFriends(u1);
            }  
        }); 
        frame.add(btn3);

		JButton btn4 = new JButton("ADD 5 FRIENDS");
        btn4.setBounds(405,170, 200, 50);
        btn4.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				User f2 = new User();
	        	User f3 = new User();
	        	User f4 = new User();
	        	User f5 = new User();
	        	//add 5 friends
	        	//work match
	        	f1.setupUser(489391, "Georgiana", "iLoveCardboard", "waterBootles.co", "Fife");
	        	u1.addFriend(f1);
	        	//home match
	        	f2.setupUser(489392, "Francine", "frankiePops", "lightsAndMites.com", "Buckinghamshire");
	        	u1.addFriend(f2);
	        	//all match
	        	f3.setupUser(489393, "Barty", "frolickingBumpkin", "waterBootles.co", "Buckinghamshire");
	        	u1.addFriend(f3);
	        	//no match
	        	f4.setupUser(489394, "Harold", "hIsForHarry", "grapesNotLates.scot", "Dunfirmline");
	        	u1.addFriend(f4);
	        	//no match
	        	f5.setupUser(489395, "Felicity", "imNotAWall", "LudovickIsOurQueen.co.uk", "BackOfBeyond");
	        	u1.addFriend(f5);
	        	System.out.println("5 friends have been added. \n");
            }  
        }); 
        frame.add(btn4);

		JButton btn5 = new JButton("RECCOMMEND FRIENDS");
        btn5.setBounds(300,230, 200, 50);
        btn5.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                System.out.println("Your recommended friends from the remaining users are:\n");
				u1.recommendFriends();
            }  
        }); 
        frame.add(btn5);

		main.goBack(frame, soundEffect, main, f1, u1);
	}

	/**
	* A method that runs the 'filter & compare' menu after the user clicks that option on the main menu.
	*
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - SoundEffects variable used to run sound effects.
	* @param lbl1 - The main header - 'app name' - on top of the page.
	* @param lbl2 - The subheading - 'slogan' - on top of the page.
	* @param main - An instance of main, used to run the goBack method.
	* @param f1 - Other users.
	* @param u1 - Current user.
	*/
	public void filterAndCompare(JFrame frame, SoundEffects soundEffect, JLabel lbl1, JLabel lbl2, Main main, User f1, User u1){
		// resetting the page
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();

        // adding the title n subtitle back in for consistency
        frame.add(lbl1);
        frame.add(lbl2);

		Scanner s = new Scanner(System.in);

		JButton btn1 = new JButton("FILTER FRIENDS BY WORKPLACE");
        btn1.setBounds(195, 110, 410, 50);
        btn1.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.print("Enter the workplace to filter by");
	        	String filterWork = s.nextLine();
	        	soundEffect.soundClip("buttonPress.wav");
	        	System.out.println("The friends you have in the same workplace are: \n");
	        	u1.filterWorkplace(filterWork);
            }  
        }); 
        frame.add(btn1);

		JButton btn2 = new JButton("FILTER FRIENDS BY HOMETOWN");
        btn2.setBounds(195, 170, 410, 50);
        btn2.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.print("Enter the hometown to filter by");
	        	String filterHome = s.nextLine();
	        	soundEffect.soundClip("buttonPress.wav");
	        	System.out.println("The friends you have in the same hometown are: \n");
	        	u1.filterHometown(filterHome);
            }  
        }); 
        frame.add(btn2);
		
		JButton btn3 = new JButton("COMPARE A USER TO YOUR FRIENDS");
        btn3.setBounds(195, 230, 410, 50);
        btn3.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.println("Enter the friends username to compare with;");
					String chosenFriend = s.nextLine();
					soundEffect.soundClip("buttonPress.wav");
					
					String output = "";
					output = u1.compareName(chosenFriend);
					//print results
			    	if (output.equals("work&home")) {
			    		System.out.println("Both the workplace and hometown match. Both users work at: "+u1.getWorkplace()+", Both users live in: "+u1.getHometown());
			    	}
					else if (output.equals("work")) {
			    		System.out.println("The workplaces match. Both users work at: "+u1.getWorkplace());
			    	}
					else if (output.equals("home")) {
			    		System.out.println("The hometowns match. Both users live in: "+u1.getHometown());
			    	}
					else if (output.equals("noFriend")) {
			    		System.out.println("The friend does not exist in this users friendlist.");
			    	}
					else if (output.equals("nothing")){
			    		System.out.println("Both users have nothing in common. Neither their workplace nor their hometowns are the same.");
			    	}
            }  
        }); 
        frame.add(btn3);

		main.goBack(frame, soundEffect, main, f1, u1);
	}

	/**
	* A method that runs the 'admin options' menu after the user clicks that option on the main menu.
	*
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - SoundEffects variable used to run sound effects.
	* @param lbl1 - The main header - 'app name' - on top of the page.
	* @param lbl2 - The subheading - 'slogan' - on top of the page.
	* @param main - An instance of main, used to run the goBack method.
	* @param f1 - Other users.
	* @param u1 - Current user.
	*/
	public void adminOptions(JFrame frame, SoundEffects soundEffect, JLabel lbl1, JLabel lbl2, Main main, User f1, User u1){
		// resetting the page
        frame.getContentPane().removeAll();
        frame.revalidate();
        frame.repaint();

        // adding the title n subtitle back in for consistency
        frame.add(lbl1);
        frame.add(lbl2);

		Scanner s = new Scanner(System.in);

		JButton btn1 = new JButton("REMOVE USER");
        btn1.setBounds(195, 110, 200, 50);
        btn1.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				System.out.println("Enter username of user to remove: ");
				String userToRemove = s.nextLine();
				if (u1.removeUser(userToRemove)) {
					System.out.print("The user has been removed.");
				}
				else {
					System.out.print("Error removing user");
				}
            }  
        }); 
        frame.add(btn1);

		JButton btn2 = new JButton("MANUALLY PREPARE SAVES");
        btn2.setBounds(405, 110, 200, 50);
        btn2.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				u1.prepSaves(u1);
				System.out.println("Saved.\n");
            }  
        }); 
        frame.add(btn2);

		main.goBack(frame, soundEffect, main, f1, u1);
	}
	
	/**
	* A method that runs the main menu GUI when the program is booted up.
	* @param frame - The GUI frame used throughout the program.
	* @param soundEffect - The soundEffects variable used to run sound effects.
	* @param main - An instance of main passed through the menu options.
	* @param f1 - Other users
	* @param u1 - Current user
	*/
	public void runMenu(JFrame frame, SoundEffects soundEffect, Main main, User f1, User u1){
		
		//setting up the title
        JLabel lbl1 = new JLabel("~ Chats with Dave ~");
        lbl1.setBounds(260, 10, 500, 100);
        lbl1.setFont(new Font ("Cooper Black", Font.BOLD, 35));
        lbl1.setForeground(Color.BLUE);
        frame.add(lbl1);

        // subtitle
        JLabel lbl2 = new JLabel("Yap and Chat");
        lbl2.setBounds(315, 35, 500, 100);
        lbl2.setFont(new Font ("Trebuchet MS", Font.ITALIC, 17));
        lbl2.setForeground(Color.DARK_GRAY);
        frame.add(lbl2);

        // USER OPTIONS
        JButton btn1 = new JButton("USER OPTIONS");
        btn1.setBounds(300, 110, 200, 50);
        btn1.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
				main.userOptions(frame, soundEffect, lbl1, lbl2, main, f1, u1);
            }  
        }); 
        frame.add(btn1);

		// FRIEND OPTIONS
        JButton btn2 = new JButton("FRIEND OPTIONS");
        btn2.setBounds(90, 170, 200, 50);
        btn2.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                main.friendOptions(frame, soundEffect, lbl1, lbl2, main, f1, u1);
            }  
        }); 
        frame.add(btn2);

		// FILTER & COMPARE
        JButton btn3 = new JButton("FILTER & COMPARE");
        btn3.setBounds(300, 170, 200, 50);
        btn3.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                main.filterAndCompare(frame, soundEffect, lbl1, lbl2, main, f1, u1);
            }  
        }); 
        frame.add(btn3);

		// ADMIN OPTIPNS
        JButton btn4 = new JButton("ADMIN OPTIONS");
        btn4.setBounds(510, 170, 200, 50);
        btn4.addActionListener(new ActionListener(){  
            public void actionPerformed(ActionEvent e){  
                soundEffect.soundClip("buttonPress.wav");
                main.adminOptions(frame, soundEffect, lbl1, lbl2, main, f1, u1);
            }  
        }); 
        frame.add(btn4);
		
		//layout
		frame.setLayout(null);

		//make visible
		frame.setVisible(true); 
    }
      
	/**
	 * The main method
	 */
	public static void main(String[] args) {
        // used to set up jframe gui - do NOT change or edit
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run(){
                //initialise variables
				Main main = new Main();
        		SoundEffects soundEffect = new SoundEffects();
		        User f1 = new User();
		        User u1 = new User();
		        boolean firstRun = true;
		        
		      //set up base user and 3 friends
                u1.setupUser(1207489, "Janice", "diva12", "waterBootles.co", "Buckinghamshire");
                if (firstRun) {
                    User f0 = new User();
                    f0.setupUser(1207489, "Janice", "diva12", "waterBootles.co", "Buckinghamshire");
                    firstRun = u1.addUser(f0);
                }
				
				User f7 = new User();
				User f8 = new User();
				User f9 = new User();
				f7.setupUser(489391, "Cornelious", "cornOnTheCob", "iLoveCardboard", "Fife");
				f8.setupUser(489391, "Agitha", "aggieMaggie", "waterBootles.co", "Buckinghamshire");
				f9.setupUser(489391, "Dorothy", "dontForgetTheShoes", "phonesRus", "Edinburgh");
		    	u1.addFriend(f7);
		    	u1.addFriend(f8);
		    	u1.addFriend(f9);
		    	
		    	//display the user and their friends
		    	System.out.println("The current selected user is: ");
		    	u1.displayUser();
		    	System.out.println("The current selected users friends are: ");
		    	u1.displayFriends();
		    	System.out.println("\n\nSOUND IS RECOMMENDED FOR BEST EXPERIENCE");

                //sets up the gui - only here to remain consistent across pages
                JFrame frame = new JFrame("Our Social Media App");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(800, 500);
                //play boot up sound
		        soundEffect.soundClip("bootUp.wav");
				main.runMenu(frame, soundEffect, main, f1, u1);
            }
        });
    }
}
