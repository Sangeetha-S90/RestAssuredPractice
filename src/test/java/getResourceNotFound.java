import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class getResourceNotFound {
    public static void main(String[] args)
    {
        RestAssured.baseURI="https://reqres.in";
        given().log().all()
                .header("Content-Type","application/json")
                .when().get("/api/users/24")
                .then().log().all()
                .assertThat().statusCode(404)
                .body(equalTo("{}"));
    }
}
