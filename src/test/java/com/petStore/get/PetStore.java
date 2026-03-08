package com.petStore.get;

import com.aventstack.extentreports.Status;
import com.petStore.pojo.PetPojo;
import com.petStore.pojo.Tags;
import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ApiTestBase;
import utils.HttpsRequests;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PetStore extends ApiTestBase {



 @Test(description = "TC01")
 public void getDogWithPojo(){
 test.log(Status.INFO,"starting the test case TCO1");
     //parsing the response with Pojo

     RestAssured.baseURI="https://petstore.swagger.io";
     RestAssured.basePath="v2/pet/32";
 test.log(Status.INFO,"baseURI is "+RestAssured.baseURI+"and basePath is "+RestAssured.basePath);

   Response response = HttpsRequests.GET();
 test.log(Status.INFO,"response with status code "+response.getStatusCode());

   PetPojo parsedResponse = response.as(PetPojo.class);

     int id = parsedResponse.getId();
     String dogName = parsedResponse.getName();
     String status = parsedResponse.getStatus();

     Assert.assertTrue(id==32,"failed to validate id");
     System.out.println("id: "+id+"name is "+dogName+" "+status);


     int categoryId = parsedResponse.getCategory().getId();
     String categoryName = parsedResponse.getCategory().getName();

     List<String> photoUrls = parsedResponse.getPhotoUrls();

     List<Tags> tags = parsedResponse.getTags();

     for (int i=0;i<tags.size();i++){

         if (tags.get(i).getName().equals("Bowie")){
             System.out.println(tags.get(i).getId());
             System.out.println(tags.get(i).getName());
         }
     }

 }



 @Test(description = "TCO2")
 public void getPetWithJsonPath(){

     //JsonPath to deserialize the response

     RestAssured.baseURI="https://petstore.swagger.io";
     RestAssured.basePath="v2/pet";

     Response response = HttpsRequests.GET("32");
     test.log(Status.INFO,"Sending GET request to retrieve info for pet");
     //test.info("Base URI:"+RestAssured.baseURI); TO KEEP IN MIND

     JsonPath parsedResponse = response.jsonPath();

  String name =  parsedResponse.get("category.name");
     System.out.println("category name is :"+name);
     Assert.assertTrue(name.equals("Lilia"));

   int id = parsedResponse.get("id");
     System.out.println(id);

   List<String> photoUrls =parsedResponse.getList("photoUrls");
     System.out.println(photoUrls);
 test.log(Status.INFO,"printed photoUrls");
   List<Map<String, Objects>> tags = parsedResponse.getList("tags");
  Map<String,Objects> map = tags.get(0);

  String name2 = String.valueOf(map.get("name")); ///check THAT WHY THAT??
     Assert.assertEquals("Bowie",name2,"failed to validate name");

   String status = parsedResponse.get("status");
     System.out.println(status);


 }




 @Test(description = "TC03")
    public void getPetWithTypeRef(){

     //parsing the response with TypeRef
     RestAssured.baseURI="https://petstore.swagger.io";
     RestAssured.basePath="v2/pet";

     Response response = HttpsRequests.GET("/32");
     System.out.println(response.prettyPrint());
  test.log(Status.INFO,"printed the body");

   Map<String,Object> parsedResponse = response.as(new TypeRef<Map<String, Object>>() {
   });

     Assert.assertEquals(parsedResponse.get("name"),"Buddy","failed to validate the name");



         Map<String, Object> category = new HashMap<>();
      category= (Map<String, Object>) parsedResponse.get("category");
     String categoryName = (String) category.get("name");
     System.out.println(categoryName);

 }


























}
