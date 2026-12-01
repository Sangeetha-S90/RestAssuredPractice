import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class getDelayedResponse {
    public static void main (String [] args)
    {
        RestAssured.baseURI="https://reqres.in";
        given().log().all()
                .queryParam("delay", 2)
                .when().get("/api/users")
                .then().log().all()
                .assertThat().statusCode(200)
                .time(greaterThan(1500L));
    }

}
