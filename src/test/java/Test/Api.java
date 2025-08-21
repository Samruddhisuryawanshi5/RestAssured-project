package Test;

import File.payload;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import javax.sound.sampled.Line;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.core.IsEqual.equalTo;

public class Api {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String responce=given().log().all().queryParam("key", "qaclick123")
                .contentType(ContentType.JSON)
                .body(payload.addPlace()).when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP")).header("Server","Apache/2.4.52 (Ubuntu)").extract().response().asString();
        System.out.println(responce);

        JsonPath js=new JsonPath(responce);
       String placeId= js.getString("place_id");
        System.out.println(placeId);
        //upadte place
        given().log().all().queryParam("key", "qaclick123").contentType(ContentType.JSON).body(payload.addPlaceBody(placeId)).when().put("/maps/api/place/update/json")
                .then().assertThat().statusCode(200);
    }

}


