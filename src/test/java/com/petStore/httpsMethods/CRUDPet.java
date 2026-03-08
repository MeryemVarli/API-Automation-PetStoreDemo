package com.petStore.httpsMethods;

import com.petStore.payloads.Payloads;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.HttpsRequests;

import java.io.File;

public class CRUDPet {




 @Test(description = "TCO4")
 public void createPet(){

     File petFile = new File("src/test/resources/PetStore/createPet.json");

     RestAssured.baseURI="https://petstore.swagger.io";
     RestAssured.basePath="v2/pet";

     //create a pet
    RestAssured.given().accept("application/json").contentType(ContentType.JSON)
            .body(petFile)
            .when().post()
            .then().statusCode(200).extract().response();

    //retrieve the pet

    Response response =  RestAssured.given().accept(ContentType.JSON)
             .when().get("/16")
             .then().statusCode(200)
             .body("id", Matchers.is(16))
             .body("name",Matchers.equalTo("Bowie"))
             .extract().response();


     //deserialization with jsonPath & validation
     JsonPath parsedResponse = response.jsonPath();
     int id = parsedResponse.get("id");
     Assert.assertTrue(id==16,"failed to validate id");
     System.out.println("id "+id);


     //updating the existing pet with the id
     String updatedPetName = "Pamuk";
     RestAssured.given().accept(ContentType.JSON).contentType(ContentType.JSON)
     .body(Payloads.getPetPayload(16,updatedPetName))
             .when().put()
             .then()
             .statusCode(200)
             .body("id",Matchers.is(16))
             .body("name",Matchers.equalTo(updatedPetName))
             .extract().response();


     //Delete the pet
     RestAssured.given().accept(ContentType.JSON).when().delete("/16").then().statusCode(200).extract().statusCode();


     //get method to make sure to get 404 error after deleting the pet
     RestAssured.given().accept(ContentType.JSON).when().get("/16").then().statusCode(404).extract().response();


 }

























}
