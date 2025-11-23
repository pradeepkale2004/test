package NPTEL.WEEK7;
import java.util.Scanner;

public class W07_P1 {
	
  public static String findLongestWord(String text) {
  String longestWord = "";
  
//  // Split the text into words based on whitespace
  String[] words = text.split(" ");
  
//  // Iterate through each word to find the longest one
  for (String word : words) {
      if (word.length()>longestWord.length()) {
          longestWord = word;
      }
  }
  
  return longestWord;
}
	
	
	public static void main (String[]args) {
		Scanner sc= new Scanner(System.in);
		String text = sc.nextLine();
		
		String longestWord = findLongestWord(text);
		System.out.println("The longest word i stext is: "+longestWord );
	}

	
}
