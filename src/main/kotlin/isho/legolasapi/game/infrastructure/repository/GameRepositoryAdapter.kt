package isho.legolasapi.game.infrastructure.repository

import isho.legolasapi.game.domain.Game
import isho.legolasapi.game.domain.GameId
import isho.legolasapi.game.domain.GameRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component

/**
 * Adapter that implements the domain GameRepository using Spring Data JPA, wrapped into Reactor Mono.
 */
@Component
class GameRepositoryAdapter(
    private val jpa: GameJpaRepository,
) : GameRepository {
    override fun save(game: Game): Game = jpa.save(GameEntity.fromDomain(game)).toDomain()

    override fun findById(id: GameId): Game? = jpa.findByIdOrNull(id.value)?.toDomain()
}
