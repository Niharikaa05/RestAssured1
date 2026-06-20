package com.restassuredusingTestNG;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class executeTestCases {
	
	public void setup() {
		RestAssured.baseURI= "https://jsonplaceholder.typicode.com";
		RestAssured.basePath ="";
	}
	
	
	
	@Test
	public void TraditionalWay() {
		
Response response = RestAssured.get("https://dummy.restapiexample.com/api/v1/employees");
		
		System.out.println("Status Code:"+ response.getStatusCode());
		
		System.out.println("complete response:");
		System.out.println(response.asPrettyString());
		
		System.out.println("Responnse Body");
		System.out.println(response.getBody().asPrettyString());
		
		System.out.println(response.getStatusLine());
		
		
	}
public void BDDApproach() {
		
	   System.out.println("===BDD Approach===\n");

       JSONObject requestBody = new JSONObject();
       requestBody.put("title", "Test Post BDD");
       requestBody.put("body", "This is a test Post body using BDD");
       requestBody.put("userId", 2);

       System.out.println("Request Body: " + requestBody.toString());

       given()
           .log().all()
           .header("Content-Type", "application/json")
           .body(requestBody.toString())
       .when()
           .post("/posts")
       .then()
           .log().all()
           .statusCode(201)
           .statusLine(containsString("201"))
           .contentType("application/json")
           .body("title", equalTo("Test Post BDD"))
           .body("body", equalTo("This is a test Post body using BDD"))
           .body("userId", equalTo(2))
           .body("id", notNullValue())
           .time(lessThan(5000L));

       System.out.println("completed BDD approach");
	}
//public void priority3() {
	
}


