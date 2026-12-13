package pl.wsb.terraforma.projects.application;

/** Wyjątek domenowy: operacja łamie regułę biznesową projektu. Warstwa web zamienia go na odpowiedź 409 (patrz ApiErrors). */
public class ProjectRuleViolationException extends RuntimeException {

    public ProjectRuleViolationException(String message) {
        super(message);
    }
}
