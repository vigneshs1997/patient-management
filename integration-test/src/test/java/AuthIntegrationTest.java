import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class AuthIntegrationTest {

    @BeforeAll//Runs once before all tests
    static void setUp(){
        RestAssured.baseURI = "http://localhost:8087";
    }

    @Test//Marks a method as a test
    public void shouldReturnOkWithValidToken(){
        //1.Arrange => Prepare data
        //2.Act => Call API
        //3.Assert => Verify result

        String loginPayload = """
                {
                "email": "testuser@test.com",
                "password": "password123"
                }
                """;
        Response response = given() //RestAssured.given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract()
                .response();
        System.out.println("Generated Token: " + response.jsonPath().getString("token"));
    }
    @Test//Marks a method as a test
    public void shouldReturnUnauthorizedOnInValidToken(){
        //1.Arrange => Prepare data
        //2.Act => Call API
        //3.Assert => Verify result

        String loginPayload = """
                {
                "email": "test_user@test.com",
                "password": "worngpassword123"
                }
                """;
        given() //RestAssured.given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(401);//Asserting the statusCode as 401
    }
}
