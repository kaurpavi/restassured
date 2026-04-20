package resassuredapitesting;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.PropertyReader;

public class TC_002_RegisterPOST {
	
	@Test
	public void postRegister()
	{
		RestAssured.baseURI="https://reqres.in/api/register";
		
		RequestSpecification request=RestAssured.given();
		request.headers("Content-Type","application/json").
				header("accept","application/json");
		request.header(PropertyReader.getPropertyValue("header_name"),PropertyReader.getPropertyValue("header_value")).when().get(PropertyReader.getPropertyValue("base_path"));
		
		JSONObject requestParams=new JSONObject();
		requestParams.put("email", "eve.holt@reqres.in");
		requestParams.put("password", "pistol");
		
		request.body(requestParams.toJSONString());
		//request.params("email","xyz@abc.com","password","xyz123");
		Response response=request.request(Method.POST);
	
		
		
		String responseBody=response.getBody().prettyPrint();
		System.out.println("Response Body :" +responseBody);
		
		//get the id  and token value 
		//int id=response.jsonPath().get("id");
		//String token=response.jsonPath().get("token");
		
		/*System.out.println("Token  :" +token);
		System.out.println("ID :" +id);*/
		int statusCode=response.getStatusCode();
		
		Assert.assertEquals(statusCode,200);
		String statusLine=response.getStatusLine();
		
		Assert.assertEquals(statusLine,"HTTP/1.1 200 OK");	
		
	}

}

