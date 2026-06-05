import com.codeborne.selenide.CollectionCondition;
import io.qameta.allure.Description;
import io.qameta.allure.Story;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class ProjectTest extends BaseTest {

    private final String SIGN_IN = "Sign in";
    private final String EMAIL = "shdmitry57@gmail.com";
    private final String PASSWORD = "QaTMTM2026!!";

    @Test
    public void checkCreateProject() {
        open("/login");
        $("[name=email]").setValue(EMAIL);
        $("[name=password]").setValue(PASSWORD);
        $(byText(SIGN_IN)).click();
        $(byText("Create new project")).click();
        sleep(2000);
        $("#project-name").setValue("Test5");
        $("#project-code").setValue("Test5");
        $(byText("Create project")).click();
        sleep(2000);
        $(byText("Test5")).shouldBe(visible);
    }

    @Test
    public void checkDeleteProject() {
        open("/login");
        $("[name=email]").setValue(EMAIL);
        $("[name=password]").setValue(PASSWORD);
        $(byText(SIGN_IN)).click();
        $(byText("Projects")).click();
        deleteProject("Test57");
        sleep(2000);
        $(byText("Test57")).shouldNot(exist);
    }

    public void deleteProject(String projectName) {
        $(byText(projectName))
                .closest("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid='remove']").click();
        sleep(2000);
        $x("//span[text()='Delete project']").click();
        sleep(1000);
    }

    @Test
    @Description("Тест проверяет наличие текста ITM26 на странице проектов")
    @Story("Проверка текста на странице")
    public void failedTest() {
        open("/login");
        $("[name=email]").setValue(EMAIL);
        $("[name=password]").setValue(PASSWORD);
        $(byText(SIGN_IN)).click();
        $(byText("Projects")).shouldHave(text("ITM26"));
    }
}
