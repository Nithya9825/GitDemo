package api.endpoints;

import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.response.Response;

public class UserEndpoints {
	
	//contains only CRUD operations
	
	//Create,read,update,delete
	
	
	public static Response createUser(User payload) {
		
		Response response=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		.when()
		.post(Routes.post_url);
		
		return response;
		
	}
	
	public static Response readUser(String username)
	{
		Response response=given()
		.pathParam("username", username)
		.when()
		.get(Routes.get_url);
		
		return response;

		
	}
	
	
	public static Response updateUser(String username,User payload)
	{
		Response response=given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("Un",username)
				.body(payload)
				.when()
				.put(Routes.update_url);
		
		return response;

		
	}
	
	public static Response deleteUser(String username)
	{
		Response response=given()
				.pathParam("username",username)
				.when()
				.delete(Routes.delete_url);
		
		return response;

		
	}
	
	

}
