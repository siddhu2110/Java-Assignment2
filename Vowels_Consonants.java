import java.util.*;
class Vowels_Consonants{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string: ");
		String s=sc.nextLine();
		s=s.toLowerCase();
		int vowel=0;
		int consonant=0;
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z'){
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
				vowel++;
				}
			else{
				consonant++;
				}
		}
	}
	
		System.out.println(vowel);
		System.out.println(consonant);


	}
}