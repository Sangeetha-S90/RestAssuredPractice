import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class AddPlace {

public static void main (String[] args){

    // validate if Add Place API is working as expected:
    // given - all input details
    // when - Submit the API1
    // then - validate the

    // Add place - Update Place with New Address --> Get Place to validate if New Address is present in response

    RestAssured.baseURI="https://rahulshettyacademy.com";
    String response = given().log().all().queryParam("key","qaclick123")
            .header("content-type","application/json")
            .body(payload.AddPlace()).when().post("/maps/api/place/add/json")
            .then().log().all().assertThat().statusCode(200)
            .body("scope",equalTo("APP"))
            .header("Server","Apache/2.4.52 (Ubuntu)")
            .extract().response().asString();

    System.out.println(response);

    // Parsing the JSON response
    JsonPath js = new JsonPath(response);

    String place_id=js.getString("place_id");
    System.out.println(place_id);

    // Update Place
    String newAddress = "summer_india";
            given().log().all().queryParam("key", "qaclick123")
            .headers("Content-Type", "application/json")
            .body(payload.UpdatePlace(place_id,newAddress))
            .when().put("/maps/api/place/update/json")
            .then().assertThat().log().all().statusCode(200)
            .body("msg", equalTo("Address successfully updated"));

    // Get Place
    String getPlaceResponse = given().log().all().queryParam("key","qaclick123")
            .queryParam("place_id",place_id)
            .when().get("/maps/api/place/get/json")
            .then().assertThat().statusCode(200).extract().response().asString();
        JsonPath js1 = new JsonPath(getPlaceResponse);
        String actualAddress = js1.getString("address");
        System.out.println(actualAddress);






                }
}
