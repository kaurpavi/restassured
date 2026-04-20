package resassuredapitesting;

import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.PropertyReader;
import static org.hamcrest.Matchers.*;

public class TC_001_GETWeather {

	/*String baseuri;
	String base_path;
	String header_value;
	String header_name;
	String relative_path;*/
	//PropertyReader prop_read=new PropertyReader();

	@Test
	public void getResponseforUserID()
	{
		String baseURI=PropertyReader.getPropertyValue("baseuri");
		RestAssured.baseURI=baseURI;
		
		RequestSpecification request= (RequestSpecification) RestAssured.given();
				request.header("Content-Type", "application/json")
				.header("Accept", "application/json");
				request.header(PropertyReader.getPropertyValue("header_name"),PropertyReader.getPropertyValue("header_value")).when().get(PropertyReader.getPropertyValue("base_path"));
				//request.accept(ContentType.JSON).when().get("/users");


		Response response=request.request(Method.GET,PropertyReader.getPropertyValue("relative_path"));
		
		String responseBody=response.getBody().prettyPrint();
		//System.out.println("Response Body :" +responseBody);
		int statusCode=response.getStatusCode();
		//log all request and generate all response
		request.log().all()
			.when()
			.get(PropertyReader.getPropertyValue("base_path")+PropertyReader.getPropertyValue("relative_path"))
			.then()
			.log().all();


		Assert.assertEquals(statusCode,200);
		String statusLine=response.getStatusLine();
		
		Assert.assertEquals(statusLine,"HTTP/1.1 200 OK");

		//Assert the response contains
		request.get("/users/3").then().assertThat().body("data.id",equalTo(3))
				.body("data.email",equalTo("emma.wong@reqres.in"))
				.body("data.last_name",is(notNullValue()));

		
	}

}
