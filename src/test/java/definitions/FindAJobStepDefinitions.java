package definitions;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Steps;
import steps.JobSearchSteps;

import java.util.List;

public class FindAJobStepDefinitions  {

    @Steps
    JobSearchSteps jobSearchSteps;

    @Given("que estoy en la página de búsqueda de trabajos")
    public void abrirPagina() {
        jobSearchSteps.searchForJobs(""); // abrir sin keyword
    }

    @When("busco trabajos con la palabra clave {string}")
    public void buscarTrabajos(String keyword) {
        jobSearchSteps.searchForJobs(keyword);
    }

    @Then("debería ver pestañas de resultados")
    public void verificarResultados() {
        List<String> tabs = jobSearchSteps.getTabs();
        assert !tabs.isEmpty();
    }
}