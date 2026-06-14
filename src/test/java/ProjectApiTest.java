import adapters.ProjectAdapter;
import com.google.gson.Gson;
import io.restassured.http.ContentType;
import models.ProjectRq;
import models.ProjectRs;
import org.testng.Assert;
import org.testng.annotations.Test;

import static adapters.ProjectAdapter.createProject;
import static io.restassured.RestAssured.given;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class ProjectApiTest {

    Gson gson = new Gson();

    ProjectRq rq = ProjectRq.builder()
            .title("ATAT")
            .code("ATAT")
            .description("Test")
            .group("Test")
            .access("all")
            .build();

    @Test
    public void checkCreateProject() {
        ProjectRs rs = createProject(rq);
        assertTrue(rs.status);
        assertEquals(rs.result.code, "ATAT");
        ProjectAdapter.deleteProject("ATAT");
    }
}