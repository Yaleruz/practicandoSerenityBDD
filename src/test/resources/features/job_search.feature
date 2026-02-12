Feature: Buscar trabajos
  Scenario: Buscar trabajos por palabra clave
    Given que estoy en la página de búsqueda de trabajos
    When busco trabajos con la palabra clave "QA Engineer"
    Then debería ver pestañas de resultados