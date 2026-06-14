package adapters;

import models.TestCaseRq;
import models.TestCaseRs;

import static io.restassured.RestAssured.given;

public class TestCaseAdapter extends BaseAdapter {

    public static TestCaseRs createTestCase(String projectCode, TestCaseRq rq) {

        return given()
                .spec(spec)
                .pathParam("code", projectCode)
                .body(gson.toJson(rq))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .log().all()
                .spec(ok200)
                .extract()
                .as(TestCaseRs.class);
    }

    public static void deleteTestCase(String projectCode,
                                      int caseId) {
        given()
                .spec(spec)
                .pathParam("code", projectCode)
                .pathParam("id", caseId)
                .log().all()
                .when()
                .delete("/case/{code}/{id}")
                .then()
                .log().all()
                .spec(ok200);
    }
}
