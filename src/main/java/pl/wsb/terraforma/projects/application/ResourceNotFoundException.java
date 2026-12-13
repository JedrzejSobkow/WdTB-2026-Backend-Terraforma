package pl.wsb.terraforma.projects.application;

/** Wyjątek domenowy: element o podanym id nie istnieje. Warstwa web zamienia go na odpowiedź 404 (patrz ApiErrors). */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resource, Object id) {
        super(resource + " " + id + " nie istnieje");
    }
}
