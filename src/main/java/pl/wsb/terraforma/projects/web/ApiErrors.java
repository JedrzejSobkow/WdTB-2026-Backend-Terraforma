package pl.wsb.terraforma.projects.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.terraforma.projects.application.ProjectRuleViolationException;
import pl.wsb.terraforma.projects.application.ResourceNotFoundException;

/** Wyjątki domenowe → odpowiedzi HTTP w formacie ProblemDetail (RFC 9457): status, tytuł, opis. */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail notFound(ResourceNotFoundException e) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono", e);
    }

    @ExceptionHandler(ProjectRuleViolationException.class)
    public ProblemDetail ruleViolation(ProjectRuleViolationException e) {
        return problem(HttpStatus.CONFLICT, "Naruszona reguła biznesowa", e);
    }

    private static ProblemDetail problem(HttpStatus status, String title, RuntimeException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        problem.setTitle(title);
        return problem;
    }
}
