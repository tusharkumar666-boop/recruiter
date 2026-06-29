package utilities;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomDataGenerator {

   
    
    public static String randomEmail() {
        return RandomStringUtils.randomAlphabetic(5).toLowerCase()
                + "@gmail.com";
    }
    
    public static String  randomString()
	{
		
		String generatedString=RandomStringUtils.randomAlphabetic(5);
				return generatedString;
	}
	
	public static String randomNumber()
	{
		
		String generatedNumber=RandomStringUtils.randomNumeric(10);
				return generatedNumber;
	}
}