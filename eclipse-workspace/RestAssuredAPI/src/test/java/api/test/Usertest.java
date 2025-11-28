package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class Usertest {
	
	
	static Faker faker;
	
	static User userPayload;
	@BeforeClass
	public void setupdata()
	{
		faker=new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(2, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
	}
	
	@Test(priority=1)
	
	public static void validatePost()
	{
		Response response=UserEndpoints.createUser(userPayload);
		
	 response.then().log().all();
	 Assert.assertEquals(response.getStatusCode(), 200);
	}
	
@Test(priority=2)
	
	public static void validateget()
	{
		Response response=UserEndpoints.readUser(userPayload.getUsername());
		
	 response.then().log().all();
	 Assert.assertEquals(response.getStatusCode(), 200);
	}
	
@Test(priority=3)

public static void validateput()
{
	try {
		userPayload.setFirstname(faker.name().firstName());
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		
		Response response=UserEndpoints.updateUser(userPayload.getUsername(), userPayload);
		 response.then().log().all();
		 Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}

@Test(priority=4)
public static void validatedelete()
{
//	try {
//		userPayload.setFirstname(faker.name().firstName());
//	} catch (Exception e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//		
		Response response=UserEndpoints.deleteUser(userPayload.getUsername());
		 response.then().log().all();
		 Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}

