import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;



public class getListResource {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://reqres.in";
        given().log().all()
                .header("Content-Type","application/json")
                .when().get("/api/unknown")
                .then().log().all().assertThat().statusCode(200);

    }
}
