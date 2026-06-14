import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PetStoreTest {

    @Test
    public void checkEmptyBody() {
        given()
                .contentType(ContentType.JSON)
                .body("")
                .log().all()
                .when()
                .post("https://petstore.swagger.io/v2/pet")
                .then()
                .log().all()
                .statusCode(403);
    }
    @Test
    public void checkCRUD() {
      long id = given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .body("{\n" +
                        "  \"category\": {\n" +
                        "    \"id\": 0,\n" +
                        "    \"name\": \"Hanna\"\n" +
                        "  },\n" +
                        "  \"name\": \"doggie\",\n" +
                        "  \"photoUrls\": [\n" +
                        "    \"www.avito.ru\"\n" +
                        "  ],\n" +
                        "  \"tags\": [\n" +
                        "    {\n" +
                        "      \"id\": 0,\n" +
                        "      \"name\": \"street\"\n" +
                        "    }\n" +
                        "  ],\n" +
                        "  \"status\": \"available\"\n" +
                        "}")
                .log().all()
                .when()
                .post("/pet")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .path("id");
    //READ
        given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .pathParam("id", id)
                .log().all()
                .when()
                .get("/pet/{id}")
                .then()
                .log().all()
                .statusCode(200);
        //DELETE
        given()
                .contentType(ContentType.JSON)
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .pathParam("id", id)
                .log().all()
                .when()
                .delete("/pet/{id}")
                .then()
                .log().all()
                .statusCode(200);
    }
}
