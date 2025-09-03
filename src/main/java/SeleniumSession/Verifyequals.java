package SeleniumSession;

public class Verifyequals {
	
	public static boolean verifyTitle(String Actvalue, String Expvalue)
	{
		if(Actvalue.contains("Account Login"))
		{
			System.out.println("actual title = " + Actvalue + " Expected title = " + Expvalue);
			return true;
		}
		return false;
	}
	
	
	public static boolean verifyURL(String ActURL,String ExpURL)
	{
		if(ActURL.contains(ExpURL))
		{
			System.out.println("actual URL = " + ActURL + " Expected title = " + ExpURL);
			return true;
		}
		return false;
	}

}
