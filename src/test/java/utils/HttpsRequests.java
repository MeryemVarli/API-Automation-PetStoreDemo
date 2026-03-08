package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.time.format.DateTimeFormatter;
import java.util.Date;

import static io.restassured.RestAssured.given;

public class HttpsRequests {



   public static Response GET(){

       return given().accept(ContentType.JSON)
               .when().get()
               .then()
               .statusCode(200).extract().response();

   }



   public static Response GET (String endPoint){


       return given().accept(ContentType.JSON)
               .when().get(endPoint)
               .then().statusCode(200).extract().response();
   }



   public static Response GET(String tokenName, String token){

       return given().accept(ContentType.JSON)
               .header(tokenName,token)
               .when().get()
               .then().statusCode(200).extract().response();

   }


   public static Response POST(String endPoint,String payload){

       return given().accept(ContentType.JSON).contentType(ContentType.JSON)
               .body(payload)
               .when()
               .post(endPoint)
               .then().statusCode(200).extract().response();
   }



 public static Response POST(String endPoint, String tokenName, String token, String payload){

       return given().accept(ContentType.JSON)
               .header(tokenName,token)
               .contentType(ContentType.JSON)
               .body(payload)
               .when()
               .post(endPoint)
               .then()
               .statusCode(200).extract().response();
 }



 public static Response PUT(String id, String payload){

       return given().accept(ContentType.JSON).contentType(ContentType.JSON)
               .body(payload)
               .when()
               .put(id)
               .then()
               .statusCode(200).extract().response();
 }



 public static Response DELETE(String id){

       return RestAssured.given().accept(ContentType.JSON)
               .when()
               .delete(id)
               .then().statusCode(200).extract().response();
 }



 public static int generateDynamicId(){

       long now = System.currentTimeMillis();
       int id = (int) (now%1000000000);
       return id;
 }


}
