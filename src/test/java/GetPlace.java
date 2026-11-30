import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class GetPlace {

    public static void main(String[]args){

        RestAssured.baseURI="https://rahulshettyacademy.com";
        given().log().all().queryParam("key", "qaclick123")
                .queryParam( "place_id", "3a0ab17643ff8e4089dcaf4e54e82b2c")
                .header("content-type","application/json")
                .when().get("maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200);

}}
