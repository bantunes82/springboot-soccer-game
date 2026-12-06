package springboot.soccer.game.team.config;

import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.TypeReference;

import java.util.stream.Stream;

public class RestTeamRuntimeHints implements RuntimeHintsRegistrar {

    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        // Register resources
        hints.resources().registerPattern("messages*");

        // springdoc (springdoc.show-actuator=true) reflects over the actuator web handler mappings
        String mapping = "org.springframework.boot.webmvc.actuate.endpoint.web.AbstractWebMvcEndpointHandlerMapping$";
        Stream.of(mapping + "OperationHandler", mapping + "ServletWebOperation", mapping + "LinksHandler",
                        mapping + "CatchAllHandler", "org.springframework.boot.webmvc.actuate.endpoint.web.WebMvcEndpointHandlerMapping$WebMvcLinksHandler")
                .forEach(type -> hints.reflection().registerType(TypeReference.of(type), MemberCategory.values()));
    }
}
