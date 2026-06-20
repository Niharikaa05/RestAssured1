package com.restassured.demo1;
import static io.restassured.RestAssured.*;
public class ValidationDemoClass {

	public static void main(String[]args) {
		given().when().get("https://dummy.restapiexample.com/api/v1/employee/1")
		.then().statusCode(200).statusLine("HTTP/1.1 200 OK").log().all();
			
		}
	}

