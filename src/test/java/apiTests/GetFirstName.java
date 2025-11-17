package apiTests;

import base.BaseAPITest;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetFirstName extends BaseAPITest {

    @Test
    public void verifyFirstNameIsJanet() {

        given()
                .when()
                    .get("/api/users/2")
                .then()
                    .statusCode(200)
                    .body("data.first_name", equalTo("Janet"));
    }
}
