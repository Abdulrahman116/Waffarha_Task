package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseAPITest {

    @BeforeClass
    public void setupAPI() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.requestSpecification = RestAssured
                .given()
                .header("x-api-key", "reqres-free-v1");
    }
}
