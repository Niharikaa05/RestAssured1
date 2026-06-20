package com.restassured.demo1;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetRequest {
	
	public static void main(String[] args) {
		Response response = RestAssured.get("https://dummy.restapiexample.com/api/v1/employees");
		
		System.out.println("Status Code:"+ response.getStatusCode());
		
		System.out.println("complete response:");
		System.out.println(response.asPrettyString());
		
		System.out.println("Responnse Body");
		System.out.println(response.getBody().asPrettyString());
		
		System.out.println(response.getStatusLine());
		
		
	}

}
