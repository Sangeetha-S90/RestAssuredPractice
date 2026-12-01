import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class get_UserNotFound {

    public static void main(String[] args)
    {
        RestAssured.baseURI="https://reqres.in";
        given().log().all()
                .header("Content-Type","application/json")
                .when().get("/api/users/13")
                .then().log().all().assertThat().statusCode(404);
    }
}
