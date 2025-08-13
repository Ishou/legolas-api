package isho.legolasapi.game.interfaces

import isho.legolasapi.game.application.GameService
import isho.legolasapi.game.domain.Game
import isho.legolasapi.game.domain.GameId
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import reactor.core.publisher.Mono
import reactor.core.scheduler.Schedulers
import java.util.UUID

@RestController
@RequestMapping("/games")
class GameController(
    private val gameService: GameService,
) {
    @GetMapping("/{id}")
    fun get(
        @PathVariable id: UUID,
    ): Mono<Game> =
        Mono
            .fromCallable { gameService.getGame(GameId(id)) }
            .subscribeOn(Schedulers.boundedElastic())
            .flatMap { Mono.justOrEmpty(it) }
            .switchIfEmpty(Mono.error(ResponseStatusException(HttpStatus.NOT_FOUND)))
}
