import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetUserList {

    public static void main(String[] args)
    {
        RestAssured.baseURI="https://reqres.in";
        given().log().all().queryParam("per_page",12)
                .header("Content-Type","application/json")
                .when().get("/api/users")
                        .then().log().all().assertThat().statusCode(200);
    }
}
