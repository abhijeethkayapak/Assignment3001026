package Task;

public class Consonants {
public static void main(String[] args) {
		
		//String str = "Education System";
	String str = "Education 124569";
		//System.out.println(countConsonants(str));
		//System.out.println(CountUpperCaseAndLowerCase(str));
		System.out.println(countDigits(str));
	}
	public static int countConsonants(String str) {
		
		int count = 0;
		str = str.toLowerCase();
		
		for(int i = 0; i < str.length()-1; i ++) {
			
			char ch = str.charAt(i);
			
			if(ch >= 'a' && ch <= 'z') {
				if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
				count++;
				}
			}
			
		}
		return count;
	}
	
	// Count uppercase and lowercase
    public static int CountUpperCaseAndLowerCase(String str) {

        int upperCase = 0;
        int lowerCase = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upperCase++;
            } else if (ch >= 'a' && ch <= 'z') {
                lowerCase++;
            }
        }

        System.out.println("Uppercase letters: " + upperCase);
        System.out.println("Lowercase letters: " + lowerCase);
		return 0;
    }
    
    //countDigits
    public static int countDigits(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                count++;
            }
        }
        return count;
    }
}



