package com.restassured.demo1;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetRequest3 {
	
	public static void main(String[] args) {
		Response response = RestAssured.get("https://reqbin.com/echo");
		
		System.out.println("Status Code:"+ response.getStatusCode());
		
		System.out.println("complete response:");
		System.out.println(response.asPrettyString());
		
		System.out.println("Responnse Body");
		System.out.println(response.getBody().asPrettyString());
		
		System.out.println(response.getStatusLine());
		
		
	}

}
