package steps;
import net.serenitybdd.annotations.Step;
import pages.FindAJobPage;

import java.util.List;

public class JobSearchSteps {

    FindAJobPage page;

    @Step("Buscar trabajos con la palabra clave {0}")
    public void searchForJobs(String keyword) {
        page.open();
        page.look_for_jobs_with_keywords(keyword);
    }

    @Step("Obtener pestañas de resultados")
    public List<String> getTabs() {
        return page.getJobTabs();
    }
}