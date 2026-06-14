import adapters.ProjectAdapter;
import adapters.TestCaseAdapter;
import models.ProjectRq;
import models.ProjectRs;
import models.TestCaseRq;
import models.TestCaseRs;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class TestCaseApiTest {

    @Test
    public void CreateTestCase() {

        ProjectRq projectRq = ProjectRq.builder()
                .title("AUTO_PROJECT")
                .code("AUTPRJ")
                .access("all")
                .build();

        ProjectRs project = ProjectAdapter.createProject(projectRq);
        TestCaseRq caseRq = TestCaseRq.builder()
                .title("Login test")
                .status(1)
                .severity(3)
                .priority(2)
                .build();

        TestCaseRs caseRs = TestCaseAdapter.createTestCase(project.result.code, caseRq);
        assertTrue(caseRs.status);
        assertTrue("Test case ID should be > 0", caseRs.result.id > 0);
        TestCaseAdapter.deleteTestCase(project.result.code, caseRs.result.id);
        ProjectAdapter.deleteProject(project.result.code);
    }
}