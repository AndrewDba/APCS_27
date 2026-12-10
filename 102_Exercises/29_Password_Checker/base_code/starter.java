import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int strength1 = 0;
        for(i = 0; i < passwords.length; i++){
            if(passwords[i].length() >= 8){
                strength1++;
            }
        }
            System.out.println("There are " + strength1 + " passowrd of strength 1 with 8 or more characters");
            int strength2 = 0;
            for(i = 0; i < passwords.length; i++){
                String egg = passwords[i];
                if((egg.contains("!")) || (egg.contains("@")) || (egg.contains("#")) || (egg.contains("$")) || (egg.contains("%")) || (egg.contains("^")) || (egg.contains("&")) || (egg.contains("*"))){
                    strength2++;
                }
            }System.out.println("There are " + strength2 + " passwords of strength 2 with a special symbol");

            int strenght3 = 0;
            for(i = 0; i < passwords.length; i++){
                String potato = passwords[i];
                if(potato.length() >= 8 && (potato.contains("!") || potato.contains("@") || potato.contains("#") || potato.contains("$") || potato.contains("%") || potato.contains("^") || potato.contains("&") || potato.contains("*"))){
                    strenght3++;
                }

                    
            }System.out.println("There are " + strenght3 + " passwords of strength 3 with both strength 1 and 2");

            int noStrenght = 0;
            for(i = 0; i < passwords.length; i++){
                String chicken = passwords[i];
                if(chicken.length() < 8 && (!chicken.contains("!") || !chicken.contains("@") || !chicken.contains("#") || !chicken.contains("$") || !chicken.contains("%") || !chicken.contains("^") || !chicken.contains("&") || !chicken.contains("*"))){
                    noStrenght++;
                }
            }System.out.println("There are " + noStrenght + " with no strength");
	}
}
