package personapp;

import java.time.LocalDateTime;

public class Person 
{
	private String FirstName;
	private String MiddleName;
	private String LastName;
	private String Street1;
	private String Street2;
	private String City;
	private String State;
	private String Zip;
	private String Phone;
	private String Email;
	public String Feedback = "";
	
	public Person()
	{
	    Feedback = "";
	    FirstName = "";
	    MiddleName = "";
	    LastName = "";
	    Street1 = "";
	    Street2 = "";
	    City = "";
	    State = "";
	    Zip = "";
	    Phone = "";
	    Email = "";
	    
	}
	
	//Overloaded constructor
	public Person(String firstName, String middleName, String lastName)
	{
		Feedback="";
		setFirstName(firstName);
		setMiddleName(middleName);
		setLastName(lastName);
		setEmail(Email);
		
	}
	
	public Person(String firstName, String middleName, String lastName, String street1, String street2, String city, String state, String zip, String email, String phone)
	{
		Feedback="";
		setFirstName(firstName);
		setMiddleName(middleName);
		setLastName(lastName);
		setStreet1(street1);
		setStreet2(street2);
		setCity(city);
		setState(state);
		setZip(zip);
		setPhone(phone);
		setEmail(email);
		
	}

	//Setters and Getters
	public String getFirstName() 
	{
		return FirstName;
	}
	public void setFirstName(String firstName) 
	{
		if (Validation.GotBadWord(firstName) == false && Validation.IsLengthBetween(firstName, 1, 20) == true) 
		{
			FirstName = firstName;
		} 
		else 
		{
			Feedback += "\nERROR: First Name is invalid.";
		}
	}
	public String getMiddleName() 
	{
		return MiddleName;
	}
	public void setMiddleName(String middleName) 
	{
		if (Validation.GotBadWord(middleName) == false) 
		{
			MiddleName = middleName;
		} 
		else 
		{
			Feedback += "\nERROR: Middle Name contains inappropriate words.";
		}
	}
	public String getLastName() 
	{
		return LastName;
	}
	public void setLastName(String lastName)
	{
		if (Validation.GotBadWord(lastName) == false && Validation.IsLengthBetween(lastName, 1, 40) == true)
		{
			LastName = lastName;
		} 
		else 
		{
			Feedback += "\nERROR: Last Name is invalid.";
		}
	}
	public String getStreet1()
	{
		return Street1;
	}
	public void setStreet1(String street1)
	{
		Street1 = street1;
	}
	public String getStreet2() 
	{
		return Street2;
	}
	public void setStreet2(String street2) 
	{
		Street2 = street2;
	}
	public String getCity() 
	{
		return City;
	}
	public void setCity(String city) 
	{
		City = city;
	}
	public String getState()
	{
		return State;
	}
	public void setState(String state) 
	{
		if (Validation.IsExactLength(state, 2) == true && Validation.IsAllDigits(state) == false) 
		{
			State = state.toUpperCase();
		} else {
			Feedback += "\nERROR: State must be exactly 2 letters (no numbers).";
		}
	}
	public String getZip() 
	{
		return Zip;
	}
	public void setZip(String zip)
	{
		if (Validation.IsValidZip(zip) == true)
		{
			Zip = zip;
		} 
		else 
		{
			Feedback += "\nERROR: Zip must be 5 digits.";
		}
	}
	public String getPhone() 
	{
		return Phone;
	}
	public void setPhone(String phone) 
	{
		if (Validation.IsValidAreaPhone(phone) == true) 
		{
			Phone = phone;
		} 
		else 
		{
			Feedback += "\nERROR: Phone must be 10 digits.";
		}
	}
	public String getEmail() 
	{
		return Email;
	}
	public void setEmail(String email)
	{
		if (Validation.IsLengthBetween(email, 8, 75) == true)
		{
			Email = email;
		} 
		else 
		{
			Feedback += "\nERROR: Email must be 8–75 characters.";
		}
	}

}
