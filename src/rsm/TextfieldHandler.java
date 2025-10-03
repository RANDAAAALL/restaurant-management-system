package rsm;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextfieldHandler {
	static String whiteSpaceRegex = "\\s";
	static String specialCharsRegex = "[!@#$%^&*()_+=\\-\\[\\]{};':\"\\\\|,.<>/?]";
	static String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"; 
	static String dotComDomainRegex = "\\.(com|COM)$";
	
	 public static boolean isValidFname(String Fname) {
		 
		 if(Fname.length() >= 2) {
			 
			 Pattern whiteSpaceFnamePattern = Pattern.compile(whiteSpaceRegex);
			 Matcher whiteSpaceFnameMatcher = whiteSpaceFnamePattern.matcher(Fname);
			 
			 
			 Pattern speacialCharsFnamePattern = Pattern.compile(specialCharsRegex);
			 Matcher speacialCharsFnameMatcher = speacialCharsFnamePattern.matcher(Fname);
			 
			 
			 // return true if no whitespace and special chars are found
			 return !Fname.isEmpty() && !whiteSpaceFnameMatcher.find()  && !speacialCharsFnameMatcher.find();
		 }
		 else {
			 return false;
		 }
	    }
	
 	 public static boolean isValidLname(String Lname) {
 		 
		    if(Lname.length() >= 2) {
		    	Pattern whiteSpaceLnamePattern = Pattern.compile(whiteSpaceRegex);
		    	Matcher whiteSpaceLnameMatcher = whiteSpaceLnamePattern.matcher(Lname);
		    	
		    	Pattern speacialCharsLnamePattern = Pattern.compile(specialCharsRegex);
		    	Matcher speacialCharsLnameMatcher = speacialCharsLnamePattern.matcher(Lname);
		    	
		    	
		    	// return true if no whitespace and special chars are found
		    	return !Lname.isEmpty() && !whiteSpaceLnameMatcher.find() && !speacialCharsLnameMatcher.find();
		    
		    }
		    else{
		    	return false;
		    }
	    }
	 
	 
	
 	 public static boolean isValidEmail(String email) {
	   
        Pattern emailPattern = Pattern.compile(emailRegex);
        Matcher emailMatcher = emailPattern.matcher(email);

        Pattern dotComDomainPattern = Pattern.compile(dotComDomainRegex);
        Matcher dotComDomainMatcher = dotComDomainPattern.matcher(email);


        Pattern whiteSpacePattern = Pattern.compile(whiteSpaceRegex);
        Matcher whiteSpaceMatcher = whiteSpacePattern.matcher(email);


        // return true if value isn't empty, @ and dotCom are found
        return !email.isEmpty() && emailMatcher.matches() && dotComDomainMatcher.find() && !whiteSpaceMatcher.find();
    }
 	 
 	  public static boolean isValidPassword(String Password) {
 		 
 		 if (Password.length() >= 8) {
 			 	
 	            String combinedPattern = whiteSpaceRegex + "|" + specialCharsRegex;
 	            Pattern pattern = Pattern.compile(combinedPattern);
 	            Matcher matcher = pattern.matcher(Password);

 	            // return true if Password value isn't empty, no white space or special characters are found
 	            return !Password.isEmpty() &&!matcher.find();
 	        } else {
 	            return false;
 	        }
 	    }
	 
     public static boolean isPwordAndConfirmPwordMatch(String Password, String ConfirmPassword) {
		 
		 if (Password.length() >= 8) {
			 	
	            String combinedPattern = whiteSpaceRegex + "|" + specialCharsRegex;
	            Pattern pattern = Pattern.compile(combinedPattern);
	            Matcher matcher = pattern.matcher(Password);

	            // return true if Password value of Password isn't empty, no white space, special characters and Password equals to Confirm Password
	            return !Password.isEmpty() &&!matcher.find() && !ConfirmPassword.isEmpty() && Password.equals(ConfirmPassword);
	        } else {
	            return false;
	        }
	    }
	 
	 
	 public static boolean isValidRecoveryCode(String recoveryCode) {
		 
		 if(recoveryCode.length() >= 6) {
			 String combinePattern = whiteSpaceRegex + "|" + specialCharsRegex;
			 Pattern pattern = Pattern.compile(combinePattern);
			 Matcher matcher = pattern.matcher(recoveryCode);
			 
			 // return true if value isn't empty, no whitespace and special are found
			 return !recoveryCode.isEmpty() && !matcher.find();
		 }
		 else {
			 return false;
		 }
		 
	 }	 
}
	 
	
	 
