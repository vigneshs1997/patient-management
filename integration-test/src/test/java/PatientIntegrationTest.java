import io.restassured.RestAssured;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

public class PatientIntegrationTest {
    @BeforeAll
    static void setup(){
        RestAssured.baseURI = "http://localhost:8087";
    }
    @Test
    public void shouldReturnPatientsWithValidToken () {
        String loginPayload = """
                {
                "email": "testuser@test.com",
                "password": "password123"
                }
                """;
                     /*Inorder to get JWT Token*/
        String token = given() //RestAssured.given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()//Extracting the response
                .jsonPath()
                .get("token");
                    /*Inorder to check patient-api with token authorization*/
        given()
                .header("Authorization","Bearer " + token)
                .when()
                .get("/api/patients")
                .then()
                .statusCode(200)
                .body("patients", notNullValue());
    }
}
