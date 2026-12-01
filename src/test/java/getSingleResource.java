import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;



public class getSingleResource {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://reqres.in";
        given().log().all()
                .when().get("/api/unknown/7")
                .then().log().all().assertThat().statusCode(200);

    }
}
