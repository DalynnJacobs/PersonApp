package personapp;

public class Validation {
		
		public static boolean IsValidInteger(String temp)
		{
			boolean result = false;
			int test;
			
			try
			{
				test = Integer.parseInt(temp);
				result = true;
			}
			catch(NumberFormatException e)
			{
				result = false;
			}
			finally
			{
				
			}
			return result;
			
		}
		
		public static boolean IsValidDouble(String temp)
		{
			boolean result = false;
			double test;
			
			try
			{
				test = Double.parseDouble(temp);
				result = true;
			}
			
			catch(NumberFormatException e)
			{
				result = false;
			}
			
			finally
			{
				
			}
			
			return result;
		}
		
		public static boolean IsValidFloat(String temp)
		{
			boolean result = false;
			float test;
			
			try
			{
				test = Float.parseFloat(temp);
				result = true;
			}
			
			catch(NumberFormatException e)
			{
				result = false;
			}
			
			finally
			{
				
			}
			
			return result;
		}
		
		public static boolean IsValidBoolean(String temp)
		{
			boolean result = false;
			boolean test;
			
			try
			{
				test = Boolean.parseBoolean(temp);
				result = true;
			}
			
			catch(NumberFormatException e)
			{
				result = false;
			}
			
			finally 
			{
				
			}
			
			return result;
		}
		
		public static boolean IsExactLength(String temp, int len)
		{
			boolean result = false;
			
			int length = temp.length();
				
				return(length == len);
			
		}
		
		public static boolean IsLengthBetween(String temp, int min, int max)
		{
			boolean result = false;
			int length = temp.length();
			
			return(length>=min&&length<=max);
			
		}
		
		public static boolean IsAllDigits(String temp)
		{
			boolean result = true;
			
			for(char tchar: temp.toCharArray())
			{
				if (Character.isDigit(tchar)==false)
					result = false;
			}
			
			return(result);
		}
		
		public static boolean IsValidZip(String temp)
		{
			return(IsAllDigits(temp)&&IsExactLength(temp, 5));
		}
		
		public static boolean IsValidArea(String temp)
		{
			return(IsAllDigits(temp)&&IsExactLength(temp, 3));
		}
		
		public static boolean IsValidAreaPhone(String temp)
		{
			return (IsAllDigits(temp)&& IsExactLength(temp, 10));
		}

		public static boolean GotBadWord(String input)
		{
			String[]badWords = {"poopy", "poop", "butt", "darn"};
			for(String word : badWords)
			{
				if (input.toLowerCase().contains(word))
				{
					return true;
				}
			}
			return false;
		}
		public static boolean IsWithinRange(int val, int min, int max)
		{
			return (val >= min && val <= max);
		}
		
		public static boolean IsItFilled(String value)
		{
		    return value != null && value.trim().length() > 0;
		}

	}

