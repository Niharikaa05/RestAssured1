package com.restassured.demo1;

import static io.restassured.RestAssured.*;

import io.restassured.response.Response;


public class GetRequest4 {
	
	public static void main(String[] args) {
		Response response = given().when().get("https://dummy.restapiexample.com/api/v1/employee/1").then().extract().response();System.out.println("Status code "+response.getStatusCode());
		
		System.out.println("complete response: ");
		System.out.println(response.asPrettyString());
		
		System.out.println("Response body: ");
		System.out.println(response.getBody().asPrettyString());
		
		System.out.println("Status line: "+ response.getStatusLine());
		
		System.out.println("Content Type "+response.getContentType());	
		
		System.out.println("Response Time "+ response.getTime()+ "ms");
	}
	

}