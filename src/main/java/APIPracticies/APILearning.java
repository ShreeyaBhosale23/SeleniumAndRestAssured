package APIPracticies;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Utilities.BookingResponse;
import Utilities.Bookingdates;
import Utilities.UserPojo;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APILearning {
	
	static ObjectMapper objMapper=new ObjectMapper();
	
	public static String requestBodyProvider() throws IOException {
		return FileUtils.readFileToString(new File("C:/Shreeya/Workspace/LearningProject/src/main/java/APIPracticies/RequestBody.json"), StandardCharsets.UTF_8);
	}
	
	public static String postAPIHit(String url,String requestBody) {
		Response response= RestAssured.given()
					.contentType("application/json")
					.body(requestBody)
					.when().post(url);
		System.out.println(response.statusCode());
		return response.asPrettyString();	   
	}
	
	public static String postAPIHit(String url) {
		File requestBodyFile=new File("C:/Shreeya/Workspace/LearningProject/src/main/java/APIPracticies/RequestBody.json");
		Response response= RestAssured.given()
					.contentType("application/json")
					.body(requestBodyFile)
					.when().post(url);
		System.out.println(response.statusCode());
		return response.asPrettyString();	   
	}
	
	public static String postAPIHitObject(String url,String requestBody) {
		Response response= RestAssured.given()
				.contentType("application/json")
				.body(requestBody)
				.when().post(url);
			System.out.println(response.statusCode());
			return response.asPrettyString();	
	}
	
	public static String requestBody(UserPojo user) throws JsonProcessingException {
		String reqeustBody=objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
		//System.out.println(reqeustBody);
		return reqeustBody;
	}

	public static void main(String[] args) throws IOException {
		/*
		 * String requestBody=requestBodyProvider(); String
		 * response=postAPIHit("https://restful-booker.herokuapp.com/booking");
		 * System.out.println(response); JsonPath js=new JsonPath(response); Integer
		 * bookingId=js.get("bookingid"); System.out.println("Booking id : "+bookingId);
		 */
		
		Bookingdates book=new Bookingdates("2025-08-01","2025-09-01");
		UserPojo userObj=new UserPojo("Siddhesh","Kangutkar",2000,true,"Breakfast",book);
		
		String response=postAPIHitObject("https://restful-booker.herokuapp.com/booking",requestBody(userObj));
		System.out.println(response);
		
		BookingResponse obj=objMapper.readValue(response, BookingResponse.class);
		System.out.println(obj.getBookingid());
		System.out.println(obj.getBooking().getBookingdates().getCheckin());
		
	}
}
