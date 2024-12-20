package tacos.web.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.*;
import reactor.core.publisher.Mono;
import tacos.Taco;
import tacos.data.reactive.TacoRepository;

import javax.servlet.ServletException;
import java.io.IOException;
import java.net.URI;

@Configuration
public class RouterFunctionConfig {
    @Autowired
    private TacoRepository tacoRepo;

    @Bean
    public RouterFunction<?> routerFunction() {
        return RouterFunctions.route(RequestPredicates.GET("/design/taco"), this::recents)
                .andRoute(RequestPredicates.POST("/design"), this::postTaco);
    }

    public ServerResponse recents(ServerRequest request) {
        return ServerResponse.ok()
                .body(tacoRepo.findAll().take(12));
    }

    public ServerResponse postTaco(ServerRequest request) {
        try {
            Taco taco = request.body(Taco.class);
            Mono<Taco> savedTaco = tacoRepo.save(taco);
            return ServerResponse.created(URI.create("http://localhost:8080/design/taco" +
                            savedTaco.block().getId())) // The block() method is highly discouraged in reactive applications
                    .body(savedTaco);
        } catch (ServletException | IOException exception) {
            exception.printStackTrace();
            return null;    // I don't know if this is a good way of quitting the method.
        }
    }
}
