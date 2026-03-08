package com.petStore.petSerialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.petStore.pojo.Category;
import com.petStore.pojo.PetPojo;
import com.petStore.pojo.Tags;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PetSerializationTest {




 @Test(description = "TC05")
 public void writeIntoJsonFile() throws IOException {

     PetPojo petPojo  = new PetPojo();
     petPojo.setId(160);
     petPojo.setName("Cici");
     petPojo.setStatus("available");

     Category category = new Category();
     category.setName("Pamuk");
     category.setId(1200);

     petPojo.setCategory(category);


     List<String> photoUrls = new ArrayList<>();
     photoUrls.add("a dog image");
     photoUrls.add("another dog image");
     photoUrls.add("another dog image");

     petPojo.setPhotoUrls(photoUrls);


     List<Tags> dogTags = new ArrayList<>();
     Tags tags = new Tags();
     tags.setId(3200);
     tags.setName("Brox");
     dogTags.add(tags);

     petPojo.setTags(dogTags);

     ObjectMapper objectMapper = new ObjectMapper(); //  ObjectMapper: This is from the Jackson library,
      File file = new File("src/test/resources/PetStore/createPet2.json"); // which is used to serialize (convert) Java objects into JSON format.
     objectMapper.writeValue(file,petPojo);


     RestAssured.baseURI="https://petstore.swagger.io";
     RestAssured.basePath="v2/pet/";

     Response response = RestAssured.given().accept("application/json").contentType(ContentType.JSON)
             .body(file)
             .when()
             .post()
             .then().statusCode(200).extract().response();


     Response response1 = RestAssured.given().accept(ContentType.JSON)
             .when().get("/160")
             .then().statusCode(200)
             .body("name", Matchers.equalTo("Cici"))
             .extract().response();

     System.out.println(response1.prettyPrint());
 }








}
